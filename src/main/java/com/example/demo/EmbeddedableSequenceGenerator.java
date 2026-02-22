package com.example.demo;

import org.hibernate.engine.spi.SharedSessionContractImplementor;
import org.hibernate.generator.EventType;
import org.hibernate.generator.GeneratorCreationContext;
import org.hibernate.id.IdentifierGenerator;
import org.hibernate.id.enhanced.SequenceStyleGenerator;
import org.hibernate.boot.model.relational.Database;
import org.hibernate.boot.model.relational.SqlStringGenerationContext;

import java.lang.reflect.Member;
import java.util.EnumSet;
import java.util.Properties;

public class EmbeddedableSequenceGenerator implements IdentifierGenerator {

    private final SequenceStyleGenerator delegate;

    public EmbeddedableSequenceGenerator(EmbeddedableSequence config,
                                         Member idMember,
                                         GeneratorCreationContext context) {

        Properties props = new Properties();
        props.setProperty(SequenceStyleGenerator.SEQUENCE_PARAM, config.sequenceName());
        props.setProperty(SequenceStyleGenerator.INCREMENT_PARAM, String.valueOf(config.allocationSize()));
        props.setProperty(SequenceStyleGenerator.INITIAL_PARAM, String.valueOf(config.initialValue()));
        props.setProperty(SequenceStyleGenerator.OPT_PARAM, "pooled");

        delegate = new SequenceStyleGenerator();
        delegate.configure(context, props);
    }

    @Override
    public void registerExportables(Database database) {
        // Step 1: register sequence DDL so Hibernate can create the sequence
        delegate.registerExportables(database);
    }

    @Override
    public void initialize(SqlStringGenerationContext context) {
        // Step 2: pre-generate SQL — this is what was missing before!
        delegate.initialize(context);
    }

    @Override
    public Object generate(SharedSessionContractImplementor session, Object owner) {
        // Uses pooled optimizer — hits DB only every allocationSize inserts
        return delegate.generate(session, owner);
    }

    @Override
    public EnumSet<EventType> getEventTypes() {
        return EnumSet.of(EventType.INSERT);
    }
}

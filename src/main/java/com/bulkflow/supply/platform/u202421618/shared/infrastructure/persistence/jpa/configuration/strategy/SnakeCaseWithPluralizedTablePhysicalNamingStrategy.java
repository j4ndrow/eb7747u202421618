package com.bulkflow.supply.platform.u202421618.shared.infrastructure.persistence.jpa.configuration.strategy;

import org.hibernate.boot.model.naming.Identifier;
import org.hibernate.boot.model.naming.PhysicalNamingStrategyStandardImpl;
import org.hibernate.engine.jdbc.env.spi.JdbcEnvironment;
import java.util.Locale;
public class SnakeCaseWithPluralizedTablePhysicalNamingStrategy extends PhysicalNamingStrategyStandardImpl {
    private Identifier snake(Identifier name) {
        if (name == null) return null;
        return Identifier.toIdentifier(name.getText().replaceAll("([a-z0-9])([A-Z])", "$1_$2").toLowerCase(Locale.ROOT), name.isQuoted());
    }
    @Override public Identifier toPhysicalColumnName(Identifier name, JdbcEnvironment env) { return snake(name); }
    @Override public Identifier toPhysicalTableName(Identifier name, JdbcEnvironment env) {
        Identifier value=snake(name);
        if (value == null || value.getText().endsWith("s")) return value;
        return Identifier.toIdentifier(value.getText()+"s", value.isQuoted());
    }
}

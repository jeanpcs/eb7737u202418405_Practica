package com.southerncoppercorp.platform.u202418405.shared.infrastructure.persistence.jpa.configuration.strategy;

import org.atteo.evo.inflector.English;
import org.hibernate.boot.model.naming.Identifier;
import org.hibernate.boot.model.naming.PhysicalNamingStrategy;
import org.hibernate.engine.jdbc.env.spi.JdbcEnvironment;

/**
 * Physical naming strategy: snake_case for all objects and plural names for tables.
 *
 * @author Jean Pierre Condor Sandoval
 */
public class SnakeCaseWithPluralizedTablePhysicalNamingStrategy implements PhysicalNamingStrategy {

    @Override
    public Identifier toPhysicalCatalogName(Identifier identifier, JdbcEnvironment env) {
        return identifier;
    }

    @Override
    public Identifier toPhysicalSchemaName(Identifier identifier, JdbcEnvironment env) {
        return identifier;
    }

    @Override
    public Identifier toPhysicalTableName(Identifier identifier, JdbcEnvironment env) {
        if (identifier == null) return null;
        String snake = toSnakeCase(identifier.getText());
        String plural = English.plural(snake);
        // "equipment" is uncountable in the inflector library, so force the plural form
        if (plural.equals(snake) && !snake.endsWith("s")) plural = snake + "s";
        return Identifier.toIdentifier(plural);
    }

    @Override
    public Identifier toPhysicalSequenceName(Identifier identifier, JdbcEnvironment env) {
        return identifier == null ? null : Identifier.toIdentifier(toSnakeCase(identifier.getText()));
    }

    @Override
    public Identifier toPhysicalColumnName(Identifier identifier, JdbcEnvironment env) {
        return identifier == null ? null : Identifier.toIdentifier(toSnakeCase(identifier.getText()));
    }

    private String toSnakeCase(String text) {
        return text.replaceAll("([a-z])([A-Z])", "$1_$2").toLowerCase();
    }
}
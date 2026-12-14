// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils;

import com.fasterxml.jackson.annotation.JsonAnyGetter;
import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/**
 * A migration file of the product's repository (<code>
 * migrations/&lt;YYYYMMDDHHMMSS&gt;_&lt;what&gt;.sql</code>), as the app applies it: by name order.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class MigrationFile {
    @JsonProperty("name")
    private String name;

    @JsonProperty("path")
    private String path;

    @JsonProperty("sql")
    private String sql;

    @JsonProperty("tables")
    private List<String> tables;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private MigrationFile() {}

    private MigrationFile(Builder builder) {
        this.name = builder.name;
        this.path = builder.path;
        this.sql = builder.sql;
        this.tables = Utils.copyList(builder.tables);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code MigrationFile}.
     *
     * @return a new builder
     */
    public static Builder builder() {
        return new Builder();
    }

    /**
     * A builder starting from this value.
     *
     * @return a new builder
     */
    public Builder toBuilder() {
        Builder builder = new Builder();
        builder.name = name;
        builder.path = path;
        builder.sql = sql;
        builder.tables = Utils.mutableList(tables);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The file name, what the app records in <code>schema_migrations</code>.
     *
     * @return the value, never null
     */
    public String name() {
        return Utils.required(name, "name");
    }

    /**
     * From the repository root.
     *
     * @return the value, never null
     */
    public String path() {
        return Utils.required(path, "path");
    }

    /**
     * The {@code sql} property.
     *
     * @return the value, never null
     */
    public String sql() {
        return Utils.required(sql, "sql");
    }

    /**
     * The tables it creates, alters or drops, each once, in order.
     *
     * @return the value, never null
     */
    public List<String> tables() {
        return Utils.required(tables, "tables");
    }

    /**
     * Properties this version of the SDK does not know, kept as received and sent back.
     *
     * @return the properties by name, unmodifiable
     */
    public Map<String, JsonNode> additionalProperties() {
        return Collections.unmodifiableMap(additionalProperties);
    }

    @JsonAnyGetter
    private Map<String, JsonNode> anyProperties() {
        return additionalProperties;
    }

    @JsonAnySetter
    private void putAnyProperty(String name, JsonNode value) {
        additionalProperties.put(name, value);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        MigrationFile that = (MigrationFile) o;
        return Objects.equals(name, that.name)
                && Objects.equals(path, that.path)
                && Objects.equals(sql, that.sql)
                && Objects.equals(tables, that.tables)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, path, sql, tables, additionalProperties);
    }

    @Override
    public String toString() {
        return "MigrationFile{"
                + "name="
                + name
                + ", path="
                + path
                + ", sql="
                + sql
                + ", tables="
                + tables
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link MigrationFile}. */
    public static final class Builder {
        private String name;
        private String path;
        private String sql;
        private List<String> tables;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The file name, what the app records in <code>schema_migrations</code>.
         *
         * @param name the value
         * @return this builder
         */
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        /**
         * From the repository root.
         *
         * @param path the value
         * @return this builder
         */
        public Builder path(String path) {
            this.path = path;
            return this;
        }

        /**
         * The {@code sql} property.
         *
         * @param sql the value
         * @return this builder
         */
        public Builder sql(String sql) {
            this.sql = sql;
            return this;
        }

        /**
         * The tables it creates, alters or drops, each once, in order.
         *
         * @param tables the value
         * @return this builder
         */
        public Builder tables(List<String> tables) {
            this.tables = Utils.mutableList(tables);
            return this;
        }

        /**
         * Adds an item to {@code tables}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addTablesItem(String item) {
            if (this.tables == null) {
                this.tables = new ArrayList<>();
            }
            this.tables.add(item);
            return this;
        }

        /**
         * A property the SDK does not know, sent along.
         *
         * @param name the property name
         * @param value the JSON value
         * @return this builder
         */
        public Builder putAdditionalProperty(String name, JsonNode value) {
            additionalProperties.put(name, value);
            return this;
        }

        /**
         * Properties the SDK does not know, sent along.
         *
         * @param additionalProperties the properties by name
         * @return this builder
         */
        public Builder putAllAdditionalProperties(Map<String, JsonNode> additionalProperties) {
            this.additionalProperties.putAll(additionalProperties);
            return this;
        }

        /**
         * Leaves out a property the SDK does not know.
         *
         * @param name the property name
         * @return this builder
         */
        public Builder removeAdditionalProperty(String name) {
            additionalProperties.remove(name);
            return this;
        }

        /**
         * The {@code MigrationFile}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public MigrationFile build() {
            Utils.checkRequired(name, "name");
            Utils.checkRequired(path, "path");
            Utils.checkRequired(sql, "sql");
            Utils.checkRequired(tables, "tables");
            return new MigrationFile(this);
        }
    }

    /**
     * Parse {@code json} as {@code MigrationFile}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static MigrationFile fromJson(String json) {
        return Utils.parse(json, MigrationFile.class);
    }

    /**
     * This value as JSON.
     *
     * @return the JSON text
     */
    public String toJson() {
        return Utils.json(this);
    }
}

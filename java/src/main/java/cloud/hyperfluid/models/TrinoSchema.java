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

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class TrinoSchema {
    @JsonProperty("schema_name")
    private String schemaName;

    @JsonProperty("tables")
    private List<HfTable> tables;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private TrinoSchema() {}

    private TrinoSchema(Builder builder) {
        this.schemaName = builder.schemaName;
        this.tables = Utils.copyList(builder.tables);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code TrinoSchema}.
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
        builder.schemaName = schemaName;
        builder.tables = Utils.mutableList(tables);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code schema_name} property.
     *
     * @return the value, never null
     */
    public String schemaName() {
        return Utils.required(schemaName, "schema_name");
    }

    /**
     * The {@code tables} property.
     *
     * @return the value, never null
     */
    public List<HfTable> tables() {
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
        TrinoSchema that = (TrinoSchema) o;
        return Objects.equals(schemaName, that.schemaName)
                && Objects.equals(tables, that.tables)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(schemaName, tables, additionalProperties);
    }

    @Override
    public String toString() {
        return "TrinoSchema{"
                + "schemaName="
                + schemaName
                + ", tables="
                + tables
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link TrinoSchema}. */
    public static final class Builder {
        private String schemaName;
        private List<HfTable> tables;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code schema_name} property.
         *
         * @param schemaName the value
         * @return this builder
         */
        public Builder schemaName(String schemaName) {
            this.schemaName = schemaName;
            return this;
        }

        /**
         * The {@code tables} property.
         *
         * @param tables the value
         * @return this builder
         */
        public Builder tables(List<HfTable> tables) {
            this.tables = Utils.mutableList(tables);
            return this;
        }

        /**
         * Adds an item to {@code tables}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addTablesItem(HfTable item) {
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
         * The {@code TrinoSchema}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public TrinoSchema build() {
            Utils.checkRequired(schemaName, "schema_name");
            Utils.checkRequired(tables, "tables");
            return new TrinoSchema(this);
        }
    }

    /**
     * Parse {@code json} as {@code TrinoSchema}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static TrinoSchema fromJson(String json) {
        return Utils.parse(json, TrinoSchema.class);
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

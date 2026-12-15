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
 * A table of the database as the migrations leave it.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class DbTable {
    @JsonProperty("columns")
    private List<DbColumn> columns;

    @JsonProperty("created_in")
    private String createdIn;

    @JsonProperty("name")
    private String name;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private DbTable() {}

    private DbTable(Builder builder) {
        this.columns = Utils.copyList(builder.columns);
        this.createdIn = builder.createdIn;
        this.name = builder.name;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code DbTable}.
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
        builder.columns = Utils.mutableList(columns);
        builder.createdIn = createdIn;
        builder.name = name;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code columns} property.
     *
     * @return the value, never null
     */
    public List<DbColumn> columns() {
        return Utils.required(columns, "columns");
    }

    /**
     * The migration file that created it.
     *
     * @return the value, never null
     */
    public String createdIn() {
        return Utils.required(createdIn, "created_in");
    }

    /**
     * The {@code name} property.
     *
     * @return the value, never null
     */
    public String name() {
        return Utils.required(name, "name");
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
        DbTable that = (DbTable) o;
        return Objects.equals(columns, that.columns)
                && Objects.equals(createdIn, that.createdIn)
                && Objects.equals(name, that.name)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(columns, createdIn, name, additionalProperties);
    }

    @Override
    public String toString() {
        return "DbTable{"
                + "columns="
                + columns
                + ", createdIn="
                + createdIn
                + ", name="
                + name
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link DbTable}. */
    public static final class Builder {
        private List<DbColumn> columns;
        private String createdIn;
        private String name;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code columns} property.
         *
         * @param columns the value
         * @return this builder
         */
        public Builder columns(List<DbColumn> columns) {
            this.columns = Utils.mutableList(columns);
            return this;
        }

        /**
         * Adds an item to {@code columns}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addColumnsItem(DbColumn item) {
            if (this.columns == null) {
                this.columns = new ArrayList<>();
            }
            this.columns.add(item);
            return this;
        }

        /**
         * The migration file that created it.
         *
         * @param createdIn the value
         * @return this builder
         */
        public Builder createdIn(String createdIn) {
            this.createdIn = createdIn;
            return this;
        }

        /**
         * The {@code name} property.
         *
         * @param name the value
         * @return this builder
         */
        public Builder name(String name) {
            this.name = name;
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
         * The {@code DbTable}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public DbTable build() {
            Utils.checkRequired(columns, "columns");
            Utils.checkRequired(createdIn, "created_in");
            Utils.checkRequired(name, "name");
            return new DbTable(this);
        }
    }

    /**
     * Parse {@code json} as {@code DbTable}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static DbTable fromJson(String json) {
        return Utils.parse(json, DbTable.class);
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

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
import java.util.UUID;

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class EffectiveDataAccessResponse {
    @JsonProperty("catalog")
    private String catalog;

    @JsonProperty("data_dock_id")
    private UUID dataDockId;

    @JsonProperty("schema")
    private String schema;

    @JsonProperty("table")
    private String table;

    @JsonProperty("verbs")
    private List<DataVerbDecision> verbs;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private EffectiveDataAccessResponse() {}

    private EffectiveDataAccessResponse(Builder builder) {
        this.catalog = builder.catalog;
        this.dataDockId = builder.dataDockId;
        this.schema = builder.schema;
        this.table = builder.table;
        this.verbs = Utils.copyList(builder.verbs);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code EffectiveDataAccessResponse}.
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
        builder.catalog = catalog;
        builder.dataDockId = dataDockId;
        builder.schema = schema;
        builder.table = table;
        builder.verbs = Utils.mutableList(verbs);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code catalog} property.
     *
     * @return the value, never null
     */
    public String catalog() {
        return Utils.required(catalog, "catalog");
    }

    /**
     * The {@code data_dock_id} property.
     *
     * @return the value, never null
     */
    public UUID dataDockId() {
        return Utils.required(dataDockId, "data_dock_id");
    }

    /**
     * The {@code schema} property.
     *
     * @return the value, never null
     */
    public String schema() {
        return Utils.required(schema, "schema");
    }

    /**
     * The {@code table} property.
     *
     * @return the value, never null
     */
    public String table() {
        return Utils.required(table, "table");
    }

    /**
     * One decision per verb, in the order describe, select, insert, update, delete, annotate,
     * alter, create, drop.
     *
     * @return the value, never null
     */
    public List<DataVerbDecision> verbs() {
        return Utils.required(verbs, "verbs");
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
        EffectiveDataAccessResponse that = (EffectiveDataAccessResponse) o;
        return Objects.equals(catalog, that.catalog)
                && Objects.equals(dataDockId, that.dataDockId)
                && Objects.equals(schema, that.schema)
                && Objects.equals(table, that.table)
                && Objects.equals(verbs, that.verbs)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(catalog, dataDockId, schema, table, verbs, additionalProperties);
    }

    @Override
    public String toString() {
        return "EffectiveDataAccessResponse{"
                + "catalog="
                + catalog
                + ", dataDockId="
                + dataDockId
                + ", schema="
                + schema
                + ", table="
                + table
                + ", verbs="
                + verbs
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link EffectiveDataAccessResponse}. */
    public static final class Builder {
        private String catalog;
        private UUID dataDockId;
        private String schema;
        private String table;
        private List<DataVerbDecision> verbs;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code catalog} property.
         *
         * @param catalog the value
         * @return this builder
         */
        public Builder catalog(String catalog) {
            this.catalog = catalog;
            return this;
        }

        /**
         * The {@code data_dock_id} property.
         *
         * @param dataDockId the value
         * @return this builder
         */
        public Builder dataDockId(UUID dataDockId) {
            this.dataDockId = dataDockId;
            return this;
        }

        /**
         * The {@code schema} property.
         *
         * @param schema the value
         * @return this builder
         */
        public Builder schema(String schema) {
            this.schema = schema;
            return this;
        }

        /**
         * The {@code table} property.
         *
         * @param table the value
         * @return this builder
         */
        public Builder table(String table) {
            this.table = table;
            return this;
        }

        /**
         * One decision per verb, in the order describe, select, insert, update, delete, annotate,
         * alter, create, drop.
         *
         * @param verbs the value
         * @return this builder
         */
        public Builder verbs(List<DataVerbDecision> verbs) {
            this.verbs = Utils.mutableList(verbs);
            return this;
        }

        /**
         * Adds an item to {@code verbs}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addVerbsItem(DataVerbDecision item) {
            if (this.verbs == null) {
                this.verbs = new ArrayList<>();
            }
            this.verbs.add(item);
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
         * The {@code EffectiveDataAccessResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public EffectiveDataAccessResponse build() {
            Utils.checkRequired(catalog, "catalog");
            Utils.checkRequired(dataDockId, "data_dock_id");
            Utils.checkRequired(schema, "schema");
            Utils.checkRequired(table, "table");
            Utils.checkRequired(verbs, "verbs");
            return new EffectiveDataAccessResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code EffectiveDataAccessResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static EffectiveDataAccessResponse fromJson(String json) {
        return Utils.parse(json, EffectiveDataAccessResponse.class);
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

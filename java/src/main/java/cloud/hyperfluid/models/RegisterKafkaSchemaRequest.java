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
import java.util.Optional;

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class RegisterKafkaSchemaRequest {
    @JsonProperty("references")
    private List<KafkaSchemaReference> references;

    @JsonProperty("schema")
    private String schema;

    @JsonProperty("schema_type")
    private KafkaSchemaType schemaType;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private RegisterKafkaSchemaRequest() {}

    private RegisterKafkaSchemaRequest(Builder builder) {
        this.references = Utils.copyList(builder.references);
        this.schema = builder.schema;
        this.schemaType = builder.schemaType;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code RegisterKafkaSchemaRequest}.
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
        builder.references = Utils.mutableList(references);
        builder.schema = schema;
        builder.schemaType = schemaType;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code references} property.
     *
     * @return the value, empty when unset
     */
    public Optional<List<KafkaSchemaReference>> references() {
        return Optional.ofNullable(references);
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
     * The {@code schema_type} property.
     *
     * @return the value, never null
     */
    public KafkaSchemaType schemaType() {
        return Utils.required(schemaType, "schema_type");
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
        RegisterKafkaSchemaRequest that = (RegisterKafkaSchemaRequest) o;
        return Objects.equals(references, that.references)
                && Objects.equals(schema, that.schema)
                && Objects.equals(schemaType, that.schemaType)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(references, schema, schemaType, additionalProperties);
    }

    @Override
    public String toString() {
        return "RegisterKafkaSchemaRequest{"
                + "references="
                + references
                + ", schema="
                + schema
                + ", schemaType="
                + schemaType
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link RegisterKafkaSchemaRequest}. */
    public static final class Builder {
        private List<KafkaSchemaReference> references;
        private String schema;
        private KafkaSchemaType schemaType;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code references} property.
         *
         * @param references the value
         * @return this builder
         */
        public Builder references(List<KafkaSchemaReference> references) {
            this.references = Utils.mutableList(references);
            return this;
        }

        /**
         * Adds an item to {@code references}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addReferencesItem(KafkaSchemaReference item) {
            if (this.references == null) {
                this.references = new ArrayList<>();
            }
            this.references.add(item);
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
         * The {@code schema_type} property.
         *
         * @param schemaType the value
         * @return this builder
         */
        public Builder schemaType(KafkaSchemaType schemaType) {
            this.schemaType = schemaType;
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
         * The {@code RegisterKafkaSchemaRequest}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public RegisterKafkaSchemaRequest build() {
            Utils.checkRequired(schema, "schema");
            Utils.checkRequired(schemaType, "schema_type");
            return new RegisterKafkaSchemaRequest(this);
        }
    }

    /**
     * Parse {@code json} as {@code RegisterKafkaSchemaRequest}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static RegisterKafkaSchemaRequest fromJson(String json) {
        return Utils.parse(json, RegisterKafkaSchemaRequest.class);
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

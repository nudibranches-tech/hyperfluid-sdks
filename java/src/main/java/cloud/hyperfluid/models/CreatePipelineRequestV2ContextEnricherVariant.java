// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Unions;
import cloud.hyperfluid.internal.Utils;

import com.fasterxml.jackson.annotation.JsonAnyGetter;
import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;

/**
 * ContextEnricher: enrich Iceberg table rows with L0 abstracts and L1 overviews via LLM
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class CreatePipelineRequestV2ContextEnricherVariant {
    @JsonProperty("type")
    private String type = "context_enricher";

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CreatePipelineRequestV2ContextEnricherVariant() {}

    private CreatePipelineRequestV2ContextEnricherVariant(Builder builder) {
        this.type = builder.type;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CreatePipelineRequestV2ContextEnricherVariant}.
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
        builder.type = type;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The properties of {@link CreateContextEnricherPipelineRequest}, which this schema extends.
     *
     * @return the properties of this part
     */
    public CreateContextEnricherPipelineRequest createContextEnricherPipelineRequest() {
        return Unions.convert(additionalProperties, CreateContextEnricherPipelineRequest.class);
    }

    /**
     * The {@code type} property.
     *
     * @return the value, never null
     */
    public String type() {
        return Utils.required(type, "type");
    }

    /**
     * Properties this version of the SDK does not know, kept as received and sent back.
     *
     * @return the properties by name, unmodifiable
     */
    public Map<String, JsonNode> additionalProperties() {
        Map<String, JsonNode> unknown = new LinkedHashMap<>(additionalProperties);
        unknown.keySet()
                .retainAll(createContextEnricherPipelineRequest().additionalProperties().keySet());
        return Collections.unmodifiableMap(unknown);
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
        CreatePipelineRequestV2ContextEnricherVariant that =
                (CreatePipelineRequestV2ContextEnricherVariant) o;
        return Objects.equals(type, that.type)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(type, additionalProperties);
    }

    @Override
    public String toString() {
        return "CreatePipelineRequestV2ContextEnricherVariant{"
                + "type="
                + type
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link CreatePipelineRequestV2ContextEnricherVariant}. */
    public static final class Builder {
        private String type = "context_enricher";
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Sets the properties of {@link CreateContextEnricherPipelineRequest}, which this schema
         * extends.
         *
         * @param createContextEnricherPipelineRequest the properties
         * @return this builder
         */
        public Builder createContextEnricherPipelineRequest(
                CreateContextEnricherPipelineRequest createContextEnricherPipelineRequest) {
            additionalProperties.putAll(Utils.properties(createContextEnricherPipelineRequest));
            return this;
        }

        /**
         * The {@code type} property.
         *
         * @param type the value
         * @return this builder
         */
        public Builder type(String type) {
            this.type = type;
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
         * The {@code CreatePipelineRequestV2ContextEnricherVariant}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CreatePipelineRequestV2ContextEnricherVariant build() {
            Utils.checkRequired(type, "type");
            return new CreatePipelineRequestV2ContextEnricherVariant(this);
        }
    }

    /**
     * Parse {@code json} as {@code CreatePipelineRequestV2ContextEnricherVariant}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static CreatePipelineRequestV2ContextEnricherVariant fromJson(String json) {
        return Utils.parse(json, CreatePipelineRequestV2ContextEnricherVariant.class);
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

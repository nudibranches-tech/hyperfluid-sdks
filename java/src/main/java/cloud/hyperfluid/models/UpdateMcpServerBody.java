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

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class UpdateMcpServerBody {
    @JsonProperty("choices")
    private McpServerChoices choices;

    @JsonProperty("generation")
    private Long generation;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private UpdateMcpServerBody() {}

    private UpdateMcpServerBody(Builder builder) {
        this.choices = builder.choices;
        this.generation = builder.generation;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code UpdateMcpServerBody}.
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
        builder.choices = choices;
        builder.generation = generation;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code choices} property.
     *
     * @return the value, never null
     */
    public McpServerChoices choices() {
        return Utils.required(choices, "choices");
    }

    /**
     * <code>generation</code> of the server as it was read. Another one is a 409.
     *
     * @return the value, never null
     */
    public Long generation() {
        return Utils.required(generation, "generation");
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
        UpdateMcpServerBody that = (UpdateMcpServerBody) o;
        return Objects.equals(choices, that.choices)
                && Objects.equals(generation, that.generation)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(choices, generation, additionalProperties);
    }

    @Override
    public String toString() {
        return "UpdateMcpServerBody{"
                + "choices="
                + choices
                + ", generation="
                + generation
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link UpdateMcpServerBody}. */
    public static final class Builder {
        private McpServerChoices choices;
        private Long generation;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code choices} property.
         *
         * @param choices the value
         * @return this builder
         */
        public Builder choices(McpServerChoices choices) {
            this.choices = choices;
            return this;
        }

        /**
         * <code>generation</code> of the server as it was read. Another one is a 409.
         *
         * @param generation the value
         * @return this builder
         */
        public Builder generation(Long generation) {
            this.generation = generation;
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
         * The {@code UpdateMcpServerBody}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public UpdateMcpServerBody build() {
            Utils.checkRequired(choices, "choices");
            Utils.checkRequired(generation, "generation");
            return new UpdateMcpServerBody(this);
        }
    }

    /**
     * Parse {@code json} as {@code UpdateMcpServerBody}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static UpdateMcpServerBody fromJson(String json) {
        return Utils.parse(json, UpdateMcpServerBody.class);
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

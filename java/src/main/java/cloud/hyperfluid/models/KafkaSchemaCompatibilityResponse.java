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
public final class KafkaSchemaCompatibilityResponse {
    @JsonProperty("level")
    private KafkaSchemaCompatibilityLevel level;

    @JsonProperty("subject")
    private String subject;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private KafkaSchemaCompatibilityResponse() {}

    private KafkaSchemaCompatibilityResponse(Builder builder) {
        this.level = builder.level;
        this.subject = builder.subject;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code KafkaSchemaCompatibilityResponse}.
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
        builder.level = level;
        builder.subject = subject;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code level} property.
     *
     * @return the value, never null
     */
    public KafkaSchemaCompatibilityLevel level() {
        return Utils.required(level, "level");
    }

    /**
     * The {@code subject} property.
     *
     * @return the value, never null
     */
    public String subject() {
        return Utils.required(subject, "subject");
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
        KafkaSchemaCompatibilityResponse that = (KafkaSchemaCompatibilityResponse) o;
        return Objects.equals(level, that.level)
                && Objects.equals(subject, that.subject)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(level, subject, additionalProperties);
    }

    @Override
    public String toString() {
        return "KafkaSchemaCompatibilityResponse{"
                + "level="
                + level
                + ", subject="
                + subject
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link KafkaSchemaCompatibilityResponse}. */
    public static final class Builder {
        private KafkaSchemaCompatibilityLevel level;
        private String subject;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code level} property.
         *
         * @param level the value
         * @return this builder
         */
        public Builder level(KafkaSchemaCompatibilityLevel level) {
            this.level = level;
            return this;
        }

        /**
         * The {@code subject} property.
         *
         * @param subject the value
         * @return this builder
         */
        public Builder subject(String subject) {
            this.subject = subject;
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
         * The {@code KafkaSchemaCompatibilityResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public KafkaSchemaCompatibilityResponse build() {
            Utils.checkRequired(level, "level");
            Utils.checkRequired(subject, "subject");
            return new KafkaSchemaCompatibilityResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code KafkaSchemaCompatibilityResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static KafkaSchemaCompatibilityResponse fromJson(String json) {
        return Utils.parse(json, KafkaSchemaCompatibilityResponse.class);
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

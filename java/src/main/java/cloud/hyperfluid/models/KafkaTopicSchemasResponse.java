// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.JsonField;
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
import java.util.Optional;

/**
 * The subjects TopicNameStrategy gives a topic: <code>&lt;topic&gt;-key</code> and <code>
 * &lt;topic&gt;-value</code>, each present only when the registry holds it.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class KafkaTopicSchemasResponse {
    @JsonProperty("key_subject")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<KafkaSchemaSubjectRef> keySubject = JsonField.missing();

    @JsonProperty("value_subject")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<KafkaSchemaSubjectRef> valueSubject = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private KafkaTopicSchemasResponse() {}

    private KafkaTopicSchemasResponse(Builder builder) {
        this.keySubject = builder.keySubject;
        this.valueSubject = builder.valueSubject;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code KafkaTopicSchemasResponse}.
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
        builder.keySubject = keySubject;
        builder.valueSubject = valueSubject;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code key_subject} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<KafkaSchemaSubjectRef> keySubject() {
        return keySubject.asOptional();
    }

    /**
     * The {@code value_subject} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<KafkaSchemaSubjectRef> valueSubject() {
        return valueSubject.asOptional();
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
        KafkaTopicSchemasResponse that = (KafkaTopicSchemasResponse) o;
        return Objects.equals(keySubject, that.keySubject)
                && Objects.equals(valueSubject, that.valueSubject)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(keySubject, valueSubject, additionalProperties);
    }

    @Override
    public String toString() {
        return "KafkaTopicSchemasResponse{"
                + "keySubject="
                + keySubject
                + ", valueSubject="
                + valueSubject
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link KafkaTopicSchemasResponse}. */
    public static final class Builder {
        private JsonField<KafkaSchemaSubjectRef> keySubject = JsonField.missing();
        private JsonField<KafkaSchemaSubjectRef> valueSubject = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code key_subject} property.
         *
         * @param keySubject the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder keySubject(KafkaSchemaSubjectRef keySubject) {
            this.keySubject = JsonField.ofNullable(keySubject);
            return this;
        }

        /**
         * The {@code value_subject} property.
         *
         * @param valueSubject the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder valueSubject(KafkaSchemaSubjectRef valueSubject) {
            this.valueSubject = JsonField.ofNullable(valueSubject);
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
         * The {@code KafkaTopicSchemasResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public KafkaTopicSchemasResponse build() {
            return new KafkaTopicSchemasResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code KafkaTopicSchemasResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static KafkaTopicSchemasResponse fromJson(String json) {
        return Utils.parse(json, KafkaTopicSchemasResponse.class);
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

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
public final class KafkaSchemaSubjectsResponse {
    @JsonProperty("subjects")
    private List<KafkaSchemaSubjectRef> subjects;

    @JsonProperty("truncated")
    private Boolean truncated;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private KafkaSchemaSubjectsResponse() {}

    private KafkaSchemaSubjectsResponse(Builder builder) {
        this.subjects = Utils.copyList(builder.subjects);
        this.truncated = builder.truncated;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code KafkaSchemaSubjectsResponse}.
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
        builder.subjects = Utils.mutableList(subjects);
        builder.truncated = truncated;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code subjects} property.
     *
     * @return the value, never null
     */
    public List<KafkaSchemaSubjectRef> subjects() {
        return Utils.required(subjects, "subjects");
    }

    /**
     * The registry holds more subjects than one list answers: these are the first ones in name
     * order.
     *
     * @return the value, empty when unset
     */
    public Optional<Boolean> truncated() {
        return Optional.ofNullable(truncated);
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
        KafkaSchemaSubjectsResponse that = (KafkaSchemaSubjectsResponse) o;
        return Objects.equals(subjects, that.subjects)
                && Objects.equals(truncated, that.truncated)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(subjects, truncated, additionalProperties);
    }

    @Override
    public String toString() {
        return "KafkaSchemaSubjectsResponse{"
                + "subjects="
                + subjects
                + ", truncated="
                + truncated
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link KafkaSchemaSubjectsResponse}. */
    public static final class Builder {
        private List<KafkaSchemaSubjectRef> subjects;
        private Boolean truncated;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code subjects} property.
         *
         * @param subjects the value
         * @return this builder
         */
        public Builder subjects(List<KafkaSchemaSubjectRef> subjects) {
            this.subjects = Utils.mutableList(subjects);
            return this;
        }

        /**
         * Adds an item to {@code subjects}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addSubjectsItem(KafkaSchemaSubjectRef item) {
            if (this.subjects == null) {
                this.subjects = new ArrayList<>();
            }
            this.subjects.add(item);
            return this;
        }

        /**
         * The registry holds more subjects than one list answers: these are the first ones in name
         * order.
         *
         * @param truncated the value
         * @return this builder
         */
        public Builder truncated(Boolean truncated) {
            this.truncated = truncated;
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
         * The {@code KafkaSchemaSubjectsResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public KafkaSchemaSubjectsResponse build() {
            Utils.checkRequired(subjects, "subjects");
            return new KafkaSchemaSubjectsResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code KafkaSchemaSubjectsResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static KafkaSchemaSubjectsResponse fromJson(String json) {
        return Utils.parse(json, KafkaSchemaSubjectsResponse.class);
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

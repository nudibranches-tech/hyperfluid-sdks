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
public final class SystemOneAnswerChoiceVariant {
    @JsonProperty("choice")
    private String choice;

    @JsonProperty("confidence")
    private Double confidence;

    @JsonProperty("probabilities")
    private Map<String, Double> probabilities;

    @JsonProperty("type")
    private String type = "choice";

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private SystemOneAnswerChoiceVariant() {}

    private SystemOneAnswerChoiceVariant(Builder builder) {
        this.choice = builder.choice;
        this.confidence = builder.confidence;
        this.probabilities = Utils.copyMap(builder.probabilities);
        this.type = builder.type;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code SystemOneAnswerChoiceVariant}.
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
        builder.choice = choice;
        builder.confidence = confidence;
        builder.probabilities = Utils.mutableMap(probabilities);
        builder.type = type;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The most probable choice name (the first one on a tie).
     *
     * @return the value, never null
     */
    public String choice() {
        return Utils.required(choice, "choice");
    }

    /**
     * The {@code confidence} property.
     *
     * @return the value, never null
     */
    public Double confidence() {
        return Utils.required(confidence, "confidence");
    }

    /**
     * Every choice of the question, keyed by name, summing to 1.
     *
     * @return the value, never null
     */
    public Map<String, Double> probabilities() {
        return Utils.required(probabilities, "probabilities");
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
        SystemOneAnswerChoiceVariant that = (SystemOneAnswerChoiceVariant) o;
        return Objects.equals(choice, that.choice)
                && Objects.equals(confidence, that.confidence)
                && Objects.equals(probabilities, that.probabilities)
                && Objects.equals(type, that.type)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(choice, confidence, probabilities, type, additionalProperties);
    }

    @Override
    public String toString() {
        return "SystemOneAnswerChoiceVariant{"
                + "choice="
                + choice
                + ", confidence="
                + confidence
                + ", probabilities="
                + probabilities
                + ", type="
                + type
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link SystemOneAnswerChoiceVariant}. */
    public static final class Builder {
        private String choice;
        private Double confidence;
        private Map<String, Double> probabilities;
        private String type = "choice";
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The most probable choice name (the first one on a tie).
         *
         * @param choice the value
         * @return this builder
         */
        public Builder choice(String choice) {
            this.choice = choice;
            return this;
        }

        /**
         * The {@code confidence} property.
         *
         * @param confidence the value
         * @return this builder
         */
        public Builder confidence(Double confidence) {
            this.confidence = confidence;
            return this;
        }

        /**
         * Every choice of the question, keyed by name, summing to 1.
         *
         * @param probabilities the value
         * @return this builder
         */
        public Builder probabilities(Map<String, Double> probabilities) {
            this.probabilities = Utils.mutableMap(probabilities);
            return this;
        }

        /**
         * Puts an entry in {@code probabilities}.
         *
         * @param key the key
         * @param item the item
         * @return this builder
         */
        public Builder putProbabilitiesItem(String key, Double item) {
            if (this.probabilities == null) {
                this.probabilities = new LinkedHashMap<>();
            }
            this.probabilities.put(key, item);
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
         * The {@code SystemOneAnswerChoiceVariant}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public SystemOneAnswerChoiceVariant build() {
            Utils.checkRequired(choice, "choice");
            Utils.checkRequired(confidence, "confidence");
            Utils.checkRequired(probabilities, "probabilities");
            Utils.checkRequired(type, "type");
            return new SystemOneAnswerChoiceVariant(this);
        }
    }

    /**
     * Parse {@code json} as {@code SystemOneAnswerChoiceVariant}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static SystemOneAnswerChoiceVariant fromJson(String json) {
        return Utils.parse(json, SystemOneAnswerChoiceVariant.class);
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

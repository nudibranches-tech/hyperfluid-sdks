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
public final class SystemOneAnswerScoreVariant {
    @JsonProperty("confidence")
    private Double confidence;

    @JsonProperty("legend")
    private Map<String, Object> legend;

    @JsonProperty("probabilities")
    private Map<String, Double> probabilities;

    @JsonProperty("score")
    private Double score;

    @JsonProperty("type")
    private String type = "score";

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private SystemOneAnswerScoreVariant() {}

    private SystemOneAnswerScoreVariant(Builder builder) {
        this.confidence = builder.confidence;
        this.legend = Utils.copyMap(builder.legend);
        this.probabilities = Utils.copyMap(builder.probabilities);
        this.score = builder.score;
        this.type = builder.type;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code SystemOneAnswerScoreVariant}.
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
        builder.confidence = confidence;
        builder.legend = Utils.mutableMap(legend);
        builder.probabilities = Utils.mutableMap(probabilities);
        builder.score = score;
        builder.type = type;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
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
     * Level index (<code>"0"</code>, <code>"1"</code>, …) → the requested level.
     *
     * @return the value, never null
     */
    public Map<String, Object> legend() {
        return Utils.required(legend, "legend");
    }

    /**
     * Level index → probability, summing to 1.
     *
     * @return the value, never null
     */
    public Map<String, Double> probabilities() {
        return Utils.required(probabilities, "probabilities");
    }

    /**
     * Expected level: the probability-weighted average of the level indexes.
     *
     * @return the value, never null
     */
    public Double score() {
        return Utils.required(score, "score");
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
        SystemOneAnswerScoreVariant that = (SystemOneAnswerScoreVariant) o;
        return Objects.equals(confidence, that.confidence)
                && Objects.equals(legend, that.legend)
                && Objects.equals(probabilities, that.probabilities)
                && Objects.equals(score, that.score)
                && Objects.equals(type, that.type)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(confidence, legend, probabilities, score, type, additionalProperties);
    }

    @Override
    public String toString() {
        return "SystemOneAnswerScoreVariant{"
                + "confidence="
                + confidence
                + ", legend="
                + legend
                + ", probabilities="
                + probabilities
                + ", score="
                + score
                + ", type="
                + type
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link SystemOneAnswerScoreVariant}. */
    public static final class Builder {
        private Double confidence;
        private Map<String, Object> legend;
        private Map<String, Double> probabilities;
        private Double score;
        private String type = "score";
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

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
         * Level index (<code>"0"</code>, <code>"1"</code>, …) → the requested level.
         *
         * @param legend the value
         * @return this builder
         */
        public Builder legend(Map<String, Object> legend) {
            this.legend = Utils.mutableMap(legend);
            return this;
        }

        /**
         * Puts an entry in {@code legend}.
         *
         * @param key the key
         * @param item the item
         * @return this builder
         */
        public Builder putLegendItem(String key, Object item) {
            if (this.legend == null) {
                this.legend = new LinkedHashMap<>();
            }
            this.legend.put(key, item);
            return this;
        }

        /**
         * Level index → probability, summing to 1.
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
         * Expected level: the probability-weighted average of the level indexes.
         *
         * @param score the value
         * @return this builder
         */
        public Builder score(Double score) {
            this.score = score;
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
         * The {@code SystemOneAnswerScoreVariant}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public SystemOneAnswerScoreVariant build() {
            Utils.checkRequired(confidence, "confidence");
            Utils.checkRequired(legend, "legend");
            Utils.checkRequired(probabilities, "probabilities");
            Utils.checkRequired(score, "score");
            Utils.checkRequired(type, "type");
            return new SystemOneAnswerScoreVariant(this);
        }
    }

    /**
     * Parse {@code json} as {@code SystemOneAnswerScoreVariant}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static SystemOneAnswerScoreVariant fromJson(String json) {
        return Utils.parse(json, SystemOneAnswerScoreVariant.class);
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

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

/**
 * Token totals grouped by model.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class ModelUsage {
    @JsonProperty("audio_seconds")
    private Long audioSeconds;

    @JsonProperty("decisions")
    private Long decisions;

    @JsonProperty("input_tokens")
    private Long inputTokens;

    @JsonProperty("model")
    private String model;

    @JsonProperty("output_tokens")
    private Long outputTokens;

    @JsonProperty("request_count")
    private Long requestCount;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ModelUsage() {}

    private ModelUsage(Builder builder) {
        this.audioSeconds = builder.audioSeconds;
        this.decisions = builder.decisions;
        this.inputTokens = builder.inputTokens;
        this.model = builder.model;
        this.outputTokens = builder.outputTokens;
        this.requestCount = builder.requestCount;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ModelUsage}.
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
        builder.audioSeconds = audioSeconds;
        builder.decisions = decisions;
        builder.inputTokens = inputTokens;
        builder.model = model;
        builder.outputTokens = outputTokens;
        builder.requestCount = requestCount;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Seconds of audio this model transcribed in the window.
     *
     * @return the value, never null
     */
    public Long audioSeconds() {
        return Utils.required(audioSeconds, "audio_seconds");
    }

    /**
     * Decisions this model answered in the window.
     *
     * @return the value, never null
     */
    public Long decisions() {
        return Utils.required(decisions, "decisions");
    }

    /**
     * The {@code input_tokens} property.
     *
     * @return the value, never null
     */
    public Long inputTokens() {
        return Utils.required(inputTokens, "input_tokens");
    }

    /**
     * The {@code model} property.
     *
     * @return the value, never null
     */
    public String model() {
        return Utils.required(model, "model");
    }

    /**
     * The {@code output_tokens} property.
     *
     * @return the value, never null
     */
    public Long outputTokens() {
        return Utils.required(outputTokens, "output_tokens");
    }

    /**
     * The {@code request_count} property.
     *
     * @return the value, never null
     */
    public Long requestCount() {
        return Utils.required(requestCount, "request_count");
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
        ModelUsage that = (ModelUsage) o;
        return Objects.equals(audioSeconds, that.audioSeconds)
                && Objects.equals(decisions, that.decisions)
                && Objects.equals(inputTokens, that.inputTokens)
                && Objects.equals(model, that.model)
                && Objects.equals(outputTokens, that.outputTokens)
                && Objects.equals(requestCount, that.requestCount)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                audioSeconds,
                decisions,
                inputTokens,
                model,
                outputTokens,
                requestCount,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "ModelUsage{"
                + "audioSeconds="
                + audioSeconds
                + ", decisions="
                + decisions
                + ", inputTokens="
                + inputTokens
                + ", model="
                + model
                + ", outputTokens="
                + outputTokens
                + ", requestCount="
                + requestCount
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ModelUsage}. */
    public static final class Builder {
        private Long audioSeconds;
        private Long decisions;
        private Long inputTokens;
        private String model;
        private Long outputTokens;
        private Long requestCount;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Seconds of audio this model transcribed in the window.
         *
         * @param audioSeconds the value
         * @return this builder
         */
        public Builder audioSeconds(Long audioSeconds) {
            this.audioSeconds = audioSeconds;
            return this;
        }

        /**
         * Decisions this model answered in the window.
         *
         * @param decisions the value
         * @return this builder
         */
        public Builder decisions(Long decisions) {
            this.decisions = decisions;
            return this;
        }

        /**
         * The {@code input_tokens} property.
         *
         * @param inputTokens the value
         * @return this builder
         */
        public Builder inputTokens(Long inputTokens) {
            this.inputTokens = inputTokens;
            return this;
        }

        /**
         * The {@code model} property.
         *
         * @param model the value
         * @return this builder
         */
        public Builder model(String model) {
            this.model = model;
            return this;
        }

        /**
         * The {@code output_tokens} property.
         *
         * @param outputTokens the value
         * @return this builder
         */
        public Builder outputTokens(Long outputTokens) {
            this.outputTokens = outputTokens;
            return this;
        }

        /**
         * The {@code request_count} property.
         *
         * @param requestCount the value
         * @return this builder
         */
        public Builder requestCount(Long requestCount) {
            this.requestCount = requestCount;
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
         * The {@code ModelUsage}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ModelUsage build() {
            Utils.checkRequired(audioSeconds, "audio_seconds");
            Utils.checkRequired(decisions, "decisions");
            Utils.checkRequired(inputTokens, "input_tokens");
            Utils.checkRequired(model, "model");
            Utils.checkRequired(outputTokens, "output_tokens");
            Utils.checkRequired(requestCount, "request_count");
            return new ModelUsage(this);
        }
    }

    /**
     * Parse {@code json} as {@code ModelUsage}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ModelUsage fromJson(String json) {
        return Utils.parse(json, ModelUsage.class);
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

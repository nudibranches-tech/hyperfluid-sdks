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
 * One point of the consumption-over-time series, for a single model. <code>ts</code> is the bucket
 * timestamp (unix secs): the bucket start for History, the step end for Realtime. The bucket width
 * is in the <code>x-usage-step-seconds</code> response header. A bucket carries one point per model
 * that saw traffic, so the chart can draw a series per model; a model with no usage in a bucket is
 * simply absent from it.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class ModelUsageTimePoint {
    @JsonProperty("input_tokens")
    private Long inputTokens;

    @JsonProperty("model")
    private String model;

    @JsonProperty("output_tokens")
    private Long outputTokens;

    @JsonProperty("ts")
    private Long ts;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ModelUsageTimePoint() {}

    private ModelUsageTimePoint(Builder builder) {
        this.inputTokens = builder.inputTokens;
        this.model = builder.model;
        this.outputTokens = builder.outputTokens;
        this.ts = builder.ts;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ModelUsageTimePoint}.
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
        builder.inputTokens = inputTokens;
        builder.model = model;
        builder.outputTokens = outputTokens;
        builder.ts = ts;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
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
     * The {@code ts} property.
     *
     * @return the value, never null
     */
    public Long ts() {
        return Utils.required(ts, "ts");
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
        ModelUsageTimePoint that = (ModelUsageTimePoint) o;
        return Objects.equals(inputTokens, that.inputTokens)
                && Objects.equals(model, that.model)
                && Objects.equals(outputTokens, that.outputTokens)
                && Objects.equals(ts, that.ts)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(inputTokens, model, outputTokens, ts, additionalProperties);
    }

    @Override
    public String toString() {
        return "ModelUsageTimePoint{"
                + "inputTokens="
                + inputTokens
                + ", model="
                + model
                + ", outputTokens="
                + outputTokens
                + ", ts="
                + ts
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ModelUsageTimePoint}. */
    public static final class Builder {
        private Long inputTokens;
        private String model;
        private Long outputTokens;
        private Long ts;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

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
         * The {@code ts} property.
         *
         * @param ts the value
         * @return this builder
         */
        public Builder ts(Long ts) {
            this.ts = ts;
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
         * The {@code ModelUsageTimePoint}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ModelUsageTimePoint build() {
            Utils.checkRequired(inputTokens, "input_tokens");
            Utils.checkRequired(model, "model");
            Utils.checkRequired(outputTokens, "output_tokens");
            Utils.checkRequired(ts, "ts");
            return new ModelUsageTimePoint(this);
        }
    }

    /**
     * Parse {@code json} as {@code ModelUsageTimePoint}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ModelUsageTimePoint fromJson(String json) {
        return Utils.parse(json, ModelUsageTimePoint.class);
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

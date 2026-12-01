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

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class AiUsageTimeseriesResponse {
    @JsonProperty("series")
    private List<AiUsageSeries> series;

    @JsonProperty("source")
    private UsageSource source;

    @JsonProperty("step_seconds")
    private Long stepSeconds;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private AiUsageTimeseriesResponse() {}

    private AiUsageTimeseriesResponse(Builder builder) {
        this.series = Utils.copyList(builder.series);
        this.source = builder.source;
        this.stepSeconds = builder.stepSeconds;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code AiUsageTimeseriesResponse}.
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
        builder.series = Utils.mutableList(series);
        builder.source = source;
        builder.stepSeconds = stepSeconds;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code series} property.
     *
     * @return the value, never null
     */
    public List<AiUsageSeries> series() {
        return Utils.required(series, "series");
    }

    /**
     * The {@code source} property.
     *
     * @return the value, never null
     */
    public UsageSource source() {
        return Utils.required(source, "source");
    }

    /**
     * The {@code step_seconds} property.
     *
     * @return the value, never null
     */
    public Long stepSeconds() {
        return Utils.required(stepSeconds, "step_seconds");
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
        AiUsageTimeseriesResponse that = (AiUsageTimeseriesResponse) o;
        return Objects.equals(series, that.series)
                && Objects.equals(source, that.source)
                && Objects.equals(stepSeconds, that.stepSeconds)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(series, source, stepSeconds, additionalProperties);
    }

    @Override
    public String toString() {
        return "AiUsageTimeseriesResponse{"
                + "series="
                + series
                + ", source="
                + source
                + ", stepSeconds="
                + stepSeconds
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link AiUsageTimeseriesResponse}. */
    public static final class Builder {
        private List<AiUsageSeries> series;
        private UsageSource source;
        private Long stepSeconds;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code series} property.
         *
         * @param series the value
         * @return this builder
         */
        public Builder series(List<AiUsageSeries> series) {
            this.series = Utils.mutableList(series);
            return this;
        }

        /**
         * Adds an item to {@code series}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addSeriesItem(AiUsageSeries item) {
            if (this.series == null) {
                this.series = new ArrayList<>();
            }
            this.series.add(item);
            return this;
        }

        /**
         * The {@code source} property.
         *
         * @param source the value
         * @return this builder
         */
        public Builder source(UsageSource source) {
            this.source = source;
            return this;
        }

        /**
         * The {@code step_seconds} property.
         *
         * @param stepSeconds the value
         * @return this builder
         */
        public Builder stepSeconds(Long stepSeconds) {
            this.stepSeconds = stepSeconds;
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
         * The {@code AiUsageTimeseriesResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public AiUsageTimeseriesResponse build() {
            Utils.checkRequired(series, "series");
            Utils.checkRequired(source, "source");
            Utils.checkRequired(stepSeconds, "step_seconds");
            return new AiUsageTimeseriesResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code AiUsageTimeseriesResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static AiUsageTimeseriesResponse fromJson(String json) {
        return Utils.parse(json, AiUsageTimeseriesResponse.class);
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

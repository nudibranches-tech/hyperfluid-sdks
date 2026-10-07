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
public final class CustomMetricsQueryResponse {
    @JsonProperty("end")
    private Long end;

    @JsonProperty("range")
    private String range;

    @JsonProperty("resource_id")
    private String resourceId;

    @JsonProperty("series")
    private List<CustomMetricSeriesDto> series;

    @JsonProperty("start")
    private Long start;

    @JsonProperty("step_seconds")
    private Long stepSeconds;

    @JsonProperty("truncated")
    private Boolean truncated;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CustomMetricsQueryResponse() {}

    private CustomMetricsQueryResponse(Builder builder) {
        this.end = builder.end;
        this.range = builder.range;
        this.resourceId = builder.resourceId;
        this.series = Utils.copyList(builder.series);
        this.start = builder.start;
        this.stepSeconds = builder.stepSeconds;
        this.truncated = builder.truncated;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CustomMetricsQueryResponse}.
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
        builder.end = end;
        builder.range = range;
        builder.resourceId = resourceId;
        builder.series = Utils.mutableList(series);
        builder.start = start;
        builder.stepSeconds = stepSeconds;
        builder.truncated = truncated;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code end} property.
     *
     * @return the value, never null
     */
    public Long end() {
        return Utils.required(end, "end");
    }

    /**
     * The {@code range} property.
     *
     * @return the value, never null
     */
    public String range() {
        return Utils.required(range, "range");
    }

    /**
     * The {@code resource_id} property.
     *
     * @return the value, never null
     */
    public String resourceId() {
        return Utils.required(resourceId, "resource_id");
    }

    /**
     * The {@code series} property.
     *
     * @return the value, never null
     */
    public List<CustomMetricSeriesDto> series() {
        return Utils.required(series, "series");
    }

    /**
     * The {@code start} property.
     *
     * @return the value, never null
     */
    public Long start() {
        return Utils.required(start, "start");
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
     * <code>true</code> when more series matched than the cap and the rest were dropped: aggregate
     * (<code>sum by (…)</code>) to see them all.
     *
     * @return the value, never null
     */
    public Boolean truncated() {
        return Utils.required(truncated, "truncated");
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
        CustomMetricsQueryResponse that = (CustomMetricsQueryResponse) o;
        return Objects.equals(end, that.end)
                && Objects.equals(range, that.range)
                && Objects.equals(resourceId, that.resourceId)
                && Objects.equals(series, that.series)
                && Objects.equals(start, that.start)
                && Objects.equals(stepSeconds, that.stepSeconds)
                && Objects.equals(truncated, that.truncated)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                end,
                range,
                resourceId,
                series,
                start,
                stepSeconds,
                truncated,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "CustomMetricsQueryResponse{"
                + "end="
                + end
                + ", range="
                + range
                + ", resourceId="
                + resourceId
                + ", series="
                + series
                + ", start="
                + start
                + ", stepSeconds="
                + stepSeconds
                + ", truncated="
                + truncated
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link CustomMetricsQueryResponse}. */
    public static final class Builder {
        private Long end;
        private String range;
        private String resourceId;
        private List<CustomMetricSeriesDto> series;
        private Long start;
        private Long stepSeconds;
        private Boolean truncated;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code end} property.
         *
         * @param end the value
         * @return this builder
         */
        public Builder end(Long end) {
            this.end = end;
            return this;
        }

        /**
         * The {@code range} property.
         *
         * @param range the value
         * @return this builder
         */
        public Builder range(String range) {
            this.range = range;
            return this;
        }

        /**
         * The {@code resource_id} property.
         *
         * @param resourceId the value
         * @return this builder
         */
        public Builder resourceId(String resourceId) {
            this.resourceId = resourceId;
            return this;
        }

        /**
         * The {@code series} property.
         *
         * @param series the value
         * @return this builder
         */
        public Builder series(List<CustomMetricSeriesDto> series) {
            this.series = Utils.mutableList(series);
            return this;
        }

        /**
         * Adds an item to {@code series}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addSeriesItem(CustomMetricSeriesDto item) {
            if (this.series == null) {
                this.series = new ArrayList<>();
            }
            this.series.add(item);
            return this;
        }

        /**
         * The {@code start} property.
         *
         * @param start the value
         * @return this builder
         */
        public Builder start(Long start) {
            this.start = start;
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
         * <code>true</code> when more series matched than the cap and the rest were dropped:
         * aggregate (<code>sum by (…)</code>) to see them all.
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
         * The {@code CustomMetricsQueryResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CustomMetricsQueryResponse build() {
            Utils.checkRequired(end, "end");
            Utils.checkRequired(range, "range");
            Utils.checkRequired(resourceId, "resource_id");
            Utils.checkRequired(series, "series");
            Utils.checkRequired(start, "start");
            Utils.checkRequired(stepSeconds, "step_seconds");
            Utils.checkRequired(truncated, "truncated");
            return new CustomMetricsQueryResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code CustomMetricsQueryResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static CustomMetricsQueryResponse fromJson(String json) {
        return Utils.parse(json, CustomMetricsQueryResponse.class);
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

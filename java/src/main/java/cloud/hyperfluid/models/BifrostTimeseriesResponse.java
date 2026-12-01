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
public final class BifrostTimeseriesResponse {
    @JsonProperty("bucket_seconds")
    private Long bucketSeconds;

    @JsonProperty("end")
    private Long end;

    @JsonProperty("metric")
    private TimeseriesMetric metric;

    @JsonProperty("points")
    private List<BifrostTimeseriesPointDto> points;

    @JsonProperty("range")
    private String range;

    @JsonProperty("start")
    private Long start;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private BifrostTimeseriesResponse() {}

    private BifrostTimeseriesResponse(Builder builder) {
        this.bucketSeconds = builder.bucketSeconds;
        this.end = builder.end;
        this.metric = builder.metric;
        this.points = Utils.copyList(builder.points);
        this.range = builder.range;
        this.start = builder.start;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code BifrostTimeseriesResponse}.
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
        builder.bucketSeconds = bucketSeconds;
        builder.end = end;
        builder.metric = metric;
        builder.points = Utils.mutableList(points);
        builder.range = range;
        builder.start = start;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Seconds one point covers: each <code>ts</code> is the start of a bucket this long.
     *
     * @return the value, never null
     */
    public Long bucketSeconds() {
        return Utils.required(bucketSeconds, "bucket_seconds");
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
     * The {@code metric} property.
     *
     * @return the value, never null
     */
    public TimeseriesMetric metric() {
        return Utils.required(metric, "metric");
    }

    /**
     * The {@code points} property.
     *
     * @return the value, never null
     */
    public List<BifrostTimeseriesPointDto> points() {
        return Utils.required(points, "points");
    }

    /**
     * The preset read (<code>1h</code>…), or <code>custom</code> for an explicit <code>from</code>/
     * <code>to</code>.
     *
     * @return the value, never null
     */
    public String range() {
        return Utils.required(range, "range");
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
        BifrostTimeseriesResponse that = (BifrostTimeseriesResponse) o;
        return Objects.equals(bucketSeconds, that.bucketSeconds)
                && Objects.equals(end, that.end)
                && Objects.equals(metric, that.metric)
                && Objects.equals(points, that.points)
                && Objects.equals(range, that.range)
                && Objects.equals(start, that.start)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(bucketSeconds, end, metric, points, range, start, additionalProperties);
    }

    @Override
    public String toString() {
        return "BifrostTimeseriesResponse{"
                + "bucketSeconds="
                + bucketSeconds
                + ", end="
                + end
                + ", metric="
                + metric
                + ", points="
                + points
                + ", range="
                + range
                + ", start="
                + start
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link BifrostTimeseriesResponse}. */
    public static final class Builder {
        private Long bucketSeconds;
        private Long end;
        private TimeseriesMetric metric;
        private List<BifrostTimeseriesPointDto> points;
        private String range;
        private Long start;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Seconds one point covers: each <code>ts</code> is the start of a bucket this long.
         *
         * @param bucketSeconds the value
         * @return this builder
         */
        public Builder bucketSeconds(Long bucketSeconds) {
            this.bucketSeconds = bucketSeconds;
            return this;
        }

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
         * The {@code metric} property.
         *
         * @param metric the value
         * @return this builder
         */
        public Builder metric(TimeseriesMetric metric) {
            this.metric = metric;
            return this;
        }

        /**
         * The {@code points} property.
         *
         * @param points the value
         * @return this builder
         */
        public Builder points(List<BifrostTimeseriesPointDto> points) {
            this.points = Utils.mutableList(points);
            return this;
        }

        /**
         * Adds an item to {@code points}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addPointsItem(BifrostTimeseriesPointDto item) {
            if (this.points == null) {
                this.points = new ArrayList<>();
            }
            this.points.add(item);
            return this;
        }

        /**
         * The preset read (<code>1h</code>…), or <code>custom</code> for an explicit <code>from
         * </code>/<code>to</code>.
         *
         * @param range the value
         * @return this builder
         */
        public Builder range(String range) {
            this.range = range;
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
         * The {@code BifrostTimeseriesResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public BifrostTimeseriesResponse build() {
            Utils.checkRequired(bucketSeconds, "bucket_seconds");
            Utils.checkRequired(end, "end");
            Utils.checkRequired(metric, "metric");
            Utils.checkRequired(points, "points");
            Utils.checkRequired(range, "range");
            Utils.checkRequired(start, "start");
            return new BifrostTimeseriesResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code BifrostTimeseriesResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static BifrostTimeseriesResponse fromJson(String json) {
        return Utils.parse(json, BifrostTimeseriesResponse.class);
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

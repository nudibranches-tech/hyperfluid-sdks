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

import java.time.OffsetDateTime;
import java.util.Collections;
import java.util.LinkedHashMap;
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
public final class AnalyticsTrendPoint {
    @JsonProperty("avg_execution_time_ms")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Double> avgExecutionTimeMs = JsonField.missing();

    @JsonProperty("bucket")
    private OffsetDateTime bucket;

    @JsonProperty("failed_count")
    private Long failedCount;

    @JsonProperty("query_count")
    private Long queryCount;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private AnalyticsTrendPoint() {}

    private AnalyticsTrendPoint(Builder builder) {
        this.avgExecutionTimeMs = builder.avgExecutionTimeMs;
        this.bucket = builder.bucket;
        this.failedCount = builder.failedCount;
        this.queryCount = builder.queryCount;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code AnalyticsTrendPoint}.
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
        builder.avgExecutionTimeMs = avgExecutionTimeMs;
        builder.bucket = bucket;
        builder.failedCount = failedCount;
        builder.queryCount = queryCount;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code avg_execution_time_ms} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Double> avgExecutionTimeMs() {
        return avgExecutionTimeMs.asOptional();
    }

    /**
     * The {@code bucket} property.
     *
     * @return the value, never null
     */
    public OffsetDateTime bucket() {
        return Utils.required(bucket, "bucket");
    }

    /**
     * The {@code failed_count} property.
     *
     * @return the value, never null
     */
    public Long failedCount() {
        return Utils.required(failedCount, "failed_count");
    }

    /**
     * The {@code query_count} property.
     *
     * @return the value, never null
     */
    public Long queryCount() {
        return Utils.required(queryCount, "query_count");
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
        AnalyticsTrendPoint that = (AnalyticsTrendPoint) o;
        return Objects.equals(avgExecutionTimeMs, that.avgExecutionTimeMs)
                && Objects.equals(bucket, that.bucket)
                && Objects.equals(failedCount, that.failedCount)
                && Objects.equals(queryCount, that.queryCount)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                avgExecutionTimeMs, bucket, failedCount, queryCount, additionalProperties);
    }

    @Override
    public String toString() {
        return "AnalyticsTrendPoint{"
                + "avgExecutionTimeMs="
                + avgExecutionTimeMs
                + ", bucket="
                + bucket
                + ", failedCount="
                + failedCount
                + ", queryCount="
                + queryCount
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link AnalyticsTrendPoint}. */
    public static final class Builder {
        private JsonField<Double> avgExecutionTimeMs = JsonField.missing();
        private OffsetDateTime bucket;
        private Long failedCount;
        private Long queryCount;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code avg_execution_time_ms} property.
         *
         * @param avgExecutionTimeMs the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder avgExecutionTimeMs(Double avgExecutionTimeMs) {
            this.avgExecutionTimeMs = JsonField.ofNullable(avgExecutionTimeMs);
            return this;
        }

        /**
         * The {@code bucket} property.
         *
         * @param bucket the value
         * @return this builder
         */
        public Builder bucket(OffsetDateTime bucket) {
            this.bucket = bucket;
            return this;
        }

        /**
         * The {@code failed_count} property.
         *
         * @param failedCount the value
         * @return this builder
         */
        public Builder failedCount(Long failedCount) {
            this.failedCount = failedCount;
            return this;
        }

        /**
         * The {@code query_count} property.
         *
         * @param queryCount the value
         * @return this builder
         */
        public Builder queryCount(Long queryCount) {
            this.queryCount = queryCount;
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
         * The {@code AnalyticsTrendPoint}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public AnalyticsTrendPoint build() {
            Utils.checkRequired(bucket, "bucket");
            Utils.checkRequired(failedCount, "failed_count");
            Utils.checkRequired(queryCount, "query_count");
            return new AnalyticsTrendPoint(this);
        }
    }

    /**
     * Parse {@code json} as {@code AnalyticsTrendPoint}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static AnalyticsTrendPoint fromJson(String json) {
        return Utils.parse(json, AnalyticsTrendPoint.class);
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

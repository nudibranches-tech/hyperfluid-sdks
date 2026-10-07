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

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class AnalyticsSummary {
    @JsonProperty("avg_execution_time_ms")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Double> avgExecutionTimeMs = JsonField.missing();

    @JsonProperty("avg_peak_memory_bytes")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Double> avgPeakMemoryBytes = JsonField.missing();

    @JsonProperty("failed_queries")
    private Long failedQueries;

    @JsonProperty("p95_execution_time_ms")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Double> p95ExecutionTimeMs = JsonField.missing();

    @JsonProperty("success_rate")
    private Double successRate;

    @JsonProperty("successful_queries")
    private Long successfulQueries;

    @JsonProperty("total_bytes_scanned")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> totalBytesScanned = JsonField.missing();

    @JsonProperty("total_queries")
    private Long totalQueries;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private AnalyticsSummary() {}

    private AnalyticsSummary(Builder builder) {
        this.avgExecutionTimeMs = builder.avgExecutionTimeMs;
        this.avgPeakMemoryBytes = builder.avgPeakMemoryBytes;
        this.failedQueries = builder.failedQueries;
        this.p95ExecutionTimeMs = builder.p95ExecutionTimeMs;
        this.successRate = builder.successRate;
        this.successfulQueries = builder.successfulQueries;
        this.totalBytesScanned = builder.totalBytesScanned;
        this.totalQueries = builder.totalQueries;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code AnalyticsSummary}.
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
        builder.avgPeakMemoryBytes = avgPeakMemoryBytes;
        builder.failedQueries = failedQueries;
        builder.p95ExecutionTimeMs = p95ExecutionTimeMs;
        builder.successRate = successRate;
        builder.successfulQueries = successfulQueries;
        builder.totalBytesScanned = totalBytesScanned;
        builder.totalQueries = totalQueries;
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
     * The {@code avg_peak_memory_bytes} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Double> avgPeakMemoryBytes() {
        return avgPeakMemoryBytes.asOptional();
    }

    /**
     * The {@code failed_queries} property.
     *
     * @return the value, never null
     */
    public Long failedQueries() {
        return Utils.required(failedQueries, "failed_queries");
    }

    /**
     * The {@code p95_execution_time_ms} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Double> p95ExecutionTimeMs() {
        return p95ExecutionTimeMs.asOptional();
    }

    /**
     * The {@code success_rate} property.
     *
     * @return the value, never null
     */
    public Double successRate() {
        return Utils.required(successRate, "success_rate");
    }

    /**
     * The {@code successful_queries} property.
     *
     * @return the value, never null
     */
    public Long successfulQueries() {
        return Utils.required(successfulQueries, "successful_queries");
    }

    /**
     * The {@code total_bytes_scanned} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Long> totalBytesScanned() {
        return totalBytesScanned.asOptional();
    }

    /**
     * The {@code total_queries} property.
     *
     * @return the value, never null
     */
    public Long totalQueries() {
        return Utils.required(totalQueries, "total_queries");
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
        AnalyticsSummary that = (AnalyticsSummary) o;
        return Objects.equals(avgExecutionTimeMs, that.avgExecutionTimeMs)
                && Objects.equals(avgPeakMemoryBytes, that.avgPeakMemoryBytes)
                && Objects.equals(failedQueries, that.failedQueries)
                && Objects.equals(p95ExecutionTimeMs, that.p95ExecutionTimeMs)
                && Objects.equals(successRate, that.successRate)
                && Objects.equals(successfulQueries, that.successfulQueries)
                && Objects.equals(totalBytesScanned, that.totalBytesScanned)
                && Objects.equals(totalQueries, that.totalQueries)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                avgExecutionTimeMs,
                avgPeakMemoryBytes,
                failedQueries,
                p95ExecutionTimeMs,
                successRate,
                successfulQueries,
                totalBytesScanned,
                totalQueries,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "AnalyticsSummary{"
                + "avgExecutionTimeMs="
                + avgExecutionTimeMs
                + ", avgPeakMemoryBytes="
                + avgPeakMemoryBytes
                + ", failedQueries="
                + failedQueries
                + ", p95ExecutionTimeMs="
                + p95ExecutionTimeMs
                + ", successRate="
                + successRate
                + ", successfulQueries="
                + successfulQueries
                + ", totalBytesScanned="
                + totalBytesScanned
                + ", totalQueries="
                + totalQueries
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link AnalyticsSummary}. */
    public static final class Builder {
        private JsonField<Double> avgExecutionTimeMs = JsonField.missing();
        private JsonField<Double> avgPeakMemoryBytes = JsonField.missing();
        private Long failedQueries;
        private JsonField<Double> p95ExecutionTimeMs = JsonField.missing();
        private Double successRate;
        private Long successfulQueries;
        private JsonField<Long> totalBytesScanned = JsonField.missing();
        private Long totalQueries;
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
         * The {@code avg_peak_memory_bytes} property.
         *
         * @param avgPeakMemoryBytes the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder avgPeakMemoryBytes(Double avgPeakMemoryBytes) {
            this.avgPeakMemoryBytes = JsonField.ofNullable(avgPeakMemoryBytes);
            return this;
        }

        /**
         * The {@code failed_queries} property.
         *
         * @param failedQueries the value
         * @return this builder
         */
        public Builder failedQueries(Long failedQueries) {
            this.failedQueries = failedQueries;
            return this;
        }

        /**
         * The {@code p95_execution_time_ms} property.
         *
         * @param p95ExecutionTimeMs the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder p95ExecutionTimeMs(Double p95ExecutionTimeMs) {
            this.p95ExecutionTimeMs = JsonField.ofNullable(p95ExecutionTimeMs);
            return this;
        }

        /**
         * The {@code success_rate} property.
         *
         * @param successRate the value
         * @return this builder
         */
        public Builder successRate(Double successRate) {
            this.successRate = successRate;
            return this;
        }

        /**
         * The {@code successful_queries} property.
         *
         * @param successfulQueries the value
         * @return this builder
         */
        public Builder successfulQueries(Long successfulQueries) {
            this.successfulQueries = successfulQueries;
            return this;
        }

        /**
         * The {@code total_bytes_scanned} property.
         *
         * @param totalBytesScanned the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder totalBytesScanned(Long totalBytesScanned) {
            this.totalBytesScanned = JsonField.ofNullable(totalBytesScanned);
            return this;
        }

        /**
         * The {@code total_queries} property.
         *
         * @param totalQueries the value
         * @return this builder
         */
        public Builder totalQueries(Long totalQueries) {
            this.totalQueries = totalQueries;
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
         * The {@code AnalyticsSummary}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public AnalyticsSummary build() {
            Utils.checkRequired(failedQueries, "failed_queries");
            Utils.checkRequired(successRate, "success_rate");
            Utils.checkRequired(successfulQueries, "successful_queries");
            Utils.checkRequired(totalQueries, "total_queries");
            return new AnalyticsSummary(this);
        }
    }

    /**
     * Parse {@code json} as {@code AnalyticsSummary}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static AnalyticsSummary fromJson(String json) {
        return Utils.parse(json, AnalyticsSummary.class);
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

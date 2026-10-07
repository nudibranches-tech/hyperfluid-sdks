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

/**
 * Aggregated statistics for a pipeline, derived from its run history.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class PipelineStats {
    @JsonProperty("completed_runs")
    private Long completedRuns;

    @JsonProperty("failed_runs")
    private Long failedRuns;

    @JsonProperty("last_run_at")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> lastRunAt = JsonField.missing();

    @JsonProperty("total_failures")
    private Long totalFailures;

    @JsonProperty("total_runs")
    private Long totalRuns;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private PipelineStats() {}

    private PipelineStats(Builder builder) {
        this.completedRuns = builder.completedRuns;
        this.failedRuns = builder.failedRuns;
        this.lastRunAt = builder.lastRunAt;
        this.totalFailures = builder.totalFailures;
        this.totalRuns = builder.totalRuns;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code PipelineStats}.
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
        builder.completedRuns = completedRuns;
        builder.failedRuns = failedRuns;
        builder.lastRunAt = lastRunAt;
        builder.totalFailures = totalFailures;
        builder.totalRuns = totalRuns;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code completed_runs} property.
     *
     * @return the value, never null
     */
    public Long completedRuns() {
        return Utils.required(completedRuns, "completed_runs");
    }

    /**
     * The {@code failed_runs} property.
     *
     * @return the value, never null
     */
    public Long failedRuns() {
        return Utils.required(failedRuns, "failed_runs");
    }

    /**
     * The {@code last_run_at} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> lastRunAt() {
        return lastRunAt.asOptional();
    }

    /**
     * The {@code total_failures} property.
     *
     * @return the value, never null
     */
    public Long totalFailures() {
        return Utils.required(totalFailures, "total_failures");
    }

    /**
     * The {@code total_runs} property.
     *
     * @return the value, never null
     */
    public Long totalRuns() {
        return Utils.required(totalRuns, "total_runs");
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
        PipelineStats that = (PipelineStats) o;
        return Objects.equals(completedRuns, that.completedRuns)
                && Objects.equals(failedRuns, that.failedRuns)
                && Objects.equals(lastRunAt, that.lastRunAt)
                && Objects.equals(totalFailures, that.totalFailures)
                && Objects.equals(totalRuns, that.totalRuns)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                completedRuns,
                failedRuns,
                lastRunAt,
                totalFailures,
                totalRuns,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "PipelineStats{"
                + "completedRuns="
                + completedRuns
                + ", failedRuns="
                + failedRuns
                + ", lastRunAt="
                + lastRunAt
                + ", totalFailures="
                + totalFailures
                + ", totalRuns="
                + totalRuns
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link PipelineStats}. */
    public static final class Builder {
        private Long completedRuns;
        private Long failedRuns;
        private JsonField<String> lastRunAt = JsonField.missing();
        private Long totalFailures;
        private Long totalRuns;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code completed_runs} property.
         *
         * @param completedRuns the value
         * @return this builder
         */
        public Builder completedRuns(Long completedRuns) {
            this.completedRuns = completedRuns;
            return this;
        }

        /**
         * The {@code failed_runs} property.
         *
         * @param failedRuns the value
         * @return this builder
         */
        public Builder failedRuns(Long failedRuns) {
            this.failedRuns = failedRuns;
            return this;
        }

        /**
         * The {@code last_run_at} property.
         *
         * @param lastRunAt the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder lastRunAt(String lastRunAt) {
            this.lastRunAt = JsonField.ofNullable(lastRunAt);
            return this;
        }

        /**
         * The {@code total_failures} property.
         *
         * @param totalFailures the value
         * @return this builder
         */
        public Builder totalFailures(Long totalFailures) {
            this.totalFailures = totalFailures;
            return this;
        }

        /**
         * The {@code total_runs} property.
         *
         * @param totalRuns the value
         * @return this builder
         */
        public Builder totalRuns(Long totalRuns) {
            this.totalRuns = totalRuns;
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
         * The {@code PipelineStats}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public PipelineStats build() {
            Utils.checkRequired(completedRuns, "completed_runs");
            Utils.checkRequired(failedRuns, "failed_runs");
            Utils.checkRequired(totalFailures, "total_failures");
            Utils.checkRequired(totalRuns, "total_runs");
            return new PipelineStats(this);
        }
    }

    /**
     * Parse {@code json} as {@code PipelineStats}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static PipelineStats fromJson(String json) {
        return Utils.parse(json, PipelineStats.class);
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

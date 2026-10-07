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

/**
 * Rolling outcome of a catalog's maintenance, over the summary window.
 *
 * <p>Everything here is derived from runs the console recorded, not from the metrics store: the
 * runner is a batch pod that is gone by the time anyone looks, so its outcome numbers are reported
 * to us and kept, rather than scraped.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class IcebergOptimizeSummary {
    @JsonProperty("avg_duration_ms")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> avgDurationMs = JsonField.missing();

    @JsonProperty("bytes_reclaimed")
    private Long bytesReclaimed;

    @JsonProperty("files_removed")
    private Long filesRemoved;

    @JsonProperty("last_run_at")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> lastRunAt = JsonField.missing();

    @JsonProperty("last_run_status")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> lastRunStatus = JsonField.missing();

    @JsonProperty("last_success_at")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> lastSuccessAt = JsonField.missing();

    @JsonProperty("runs_failed")
    private Long runsFailed;

    @JsonProperty("runs_running")
    private Long runsRunning;

    @JsonProperty("runs_succeeded")
    private Long runsSucceeded;

    @JsonProperty("runs_total")
    private Long runsTotal;

    @JsonProperty("snapshots_expired")
    private Long snapshotsExpired;

    @JsonProperty("tables_last_run")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> tablesLastRun = JsonField.missing();

    @JsonProperty("window_days")
    private Integer windowDays;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private IcebergOptimizeSummary() {}

    private IcebergOptimizeSummary(Builder builder) {
        this.avgDurationMs = builder.avgDurationMs;
        this.bytesReclaimed = builder.bytesReclaimed;
        this.filesRemoved = builder.filesRemoved;
        this.lastRunAt = builder.lastRunAt;
        this.lastRunStatus = builder.lastRunStatus;
        this.lastSuccessAt = builder.lastSuccessAt;
        this.runsFailed = builder.runsFailed;
        this.runsRunning = builder.runsRunning;
        this.runsSucceeded = builder.runsSucceeded;
        this.runsTotal = builder.runsTotal;
        this.snapshotsExpired = builder.snapshotsExpired;
        this.tablesLastRun = builder.tablesLastRun;
        this.windowDays = builder.windowDays;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code IcebergOptimizeSummary}.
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
        builder.avgDurationMs = avgDurationMs;
        builder.bytesReclaimed = bytesReclaimed;
        builder.filesRemoved = filesRemoved;
        builder.lastRunAt = lastRunAt;
        builder.lastRunStatus = lastRunStatus;
        builder.lastSuccessAt = lastSuccessAt;
        builder.runsFailed = runsFailed;
        builder.runsRunning = runsRunning;
        builder.runsSucceeded = runsSucceeded;
        builder.runsTotal = runsTotal;
        builder.snapshotsExpired = snapshotsExpired;
        builder.tablesLastRun = tablesLastRun;
        builder.windowDays = windowDays;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Median-free on purpose: the average is what a capacity conversation uses, and a single run's
     * outlier is visible in the history right below.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Long> avgDurationMs() {
        return avgDurationMs.asOptional();
    }

    /**
     * Storage the window's runs handed back, i.e. sum of <code>bytes_before -
     * bytes_after</code> over runs where both were measured. Can be negative: compaction rewrites
     * files and a run can legitimately end up larger.
     *
     * @return the value, never null
     */
    public Long bytesReclaimed() {
        return Utils.required(bytesReclaimed, "bytes_reclaimed");
    }

    /**
     * Files merged away, same basis as <code>bytes_reclaimed</code>.
     *
     * @return the value, never null
     */
    public Long filesRemoved() {
        return Utils.required(filesRemoved, "files_removed");
    }

    /**
     * The {@code last_run_at} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<OffsetDateTime> lastRunAt() {
        return lastRunAt.asOptional();
    }

    /**
     * The {@code last_run_status} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> lastRunStatus() {
        return lastRunStatus.asOptional();
    }

    /**
     * The {@code last_success_at} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<OffsetDateTime> lastSuccessAt() {
        return lastSuccessAt.asOptional();
    }

    /**
     * The {@code runs_failed} property.
     *
     * @return the value, never null
     */
    public Long runsFailed() {
        return Utils.required(runsFailed, "runs_failed");
    }

    /**
     * Runs still in flight (or never terminated) at read time.
     *
     * @return the value, never null
     */
    public Long runsRunning() {
        return Utils.required(runsRunning, "runs_running");
    }

    /**
     * The {@code runs_succeeded} property.
     *
     * @return the value, never null
     */
    public Long runsSucceeded() {
        return Utils.required(runsSucceeded, "runs_succeeded");
    }

    /**
     * The {@code runs_total} property.
     *
     * @return the value, never null
     */
    public Long runsTotal() {
        return Utils.required(runsTotal, "runs_total");
    }

    /**
     * The {@code snapshots_expired} property.
     *
     * @return the value, never null
     */
    public Long snapshotsExpired() {
        return Utils.required(snapshotsExpired, "snapshots_expired");
    }

    /**
     * The {@code tables_last_run} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> tablesLastRun() {
        return tablesLastRun.asOptional();
    }

    /**
     * Length of the window these totals cover.
     *
     * @return the value, never null
     */
    public Integer windowDays() {
        return Utils.required(windowDays, "window_days");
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
        IcebergOptimizeSummary that = (IcebergOptimizeSummary) o;
        return Objects.equals(avgDurationMs, that.avgDurationMs)
                && Objects.equals(bytesReclaimed, that.bytesReclaimed)
                && Objects.equals(filesRemoved, that.filesRemoved)
                && Objects.equals(lastRunAt, that.lastRunAt)
                && Objects.equals(lastRunStatus, that.lastRunStatus)
                && Objects.equals(lastSuccessAt, that.lastSuccessAt)
                && Objects.equals(runsFailed, that.runsFailed)
                && Objects.equals(runsRunning, that.runsRunning)
                && Objects.equals(runsSucceeded, that.runsSucceeded)
                && Objects.equals(runsTotal, that.runsTotal)
                && Objects.equals(snapshotsExpired, that.snapshotsExpired)
                && Objects.equals(tablesLastRun, that.tablesLastRun)
                && Objects.equals(windowDays, that.windowDays)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                avgDurationMs,
                bytesReclaimed,
                filesRemoved,
                lastRunAt,
                lastRunStatus,
                lastSuccessAt,
                runsFailed,
                runsRunning,
                runsSucceeded,
                runsTotal,
                snapshotsExpired,
                tablesLastRun,
                windowDays,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "IcebergOptimizeSummary{"
                + "avgDurationMs="
                + avgDurationMs
                + ", bytesReclaimed="
                + bytesReclaimed
                + ", filesRemoved="
                + filesRemoved
                + ", lastRunAt="
                + lastRunAt
                + ", lastRunStatus="
                + lastRunStatus
                + ", lastSuccessAt="
                + lastSuccessAt
                + ", runsFailed="
                + runsFailed
                + ", runsRunning="
                + runsRunning
                + ", runsSucceeded="
                + runsSucceeded
                + ", runsTotal="
                + runsTotal
                + ", snapshotsExpired="
                + snapshotsExpired
                + ", tablesLastRun="
                + tablesLastRun
                + ", windowDays="
                + windowDays
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link IcebergOptimizeSummary}. */
    public static final class Builder {
        private JsonField<Long> avgDurationMs = JsonField.missing();
        private Long bytesReclaimed;
        private Long filesRemoved;
        private JsonField<OffsetDateTime> lastRunAt = JsonField.missing();
        private JsonField<String> lastRunStatus = JsonField.missing();
        private JsonField<OffsetDateTime> lastSuccessAt = JsonField.missing();
        private Long runsFailed;
        private Long runsRunning;
        private Long runsSucceeded;
        private Long runsTotal;
        private Long snapshotsExpired;
        private JsonField<Integer> tablesLastRun = JsonField.missing();
        private Integer windowDays;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Median-free on purpose: the average is what a capacity conversation uses, and a single
         * run's outlier is visible in the history right below.
         *
         * @param avgDurationMs the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder avgDurationMs(Long avgDurationMs) {
            this.avgDurationMs = JsonField.ofNullable(avgDurationMs);
            return this;
        }

        /**
         * Storage the window's runs handed back, i.e. sum of <code>bytes_before -
         * bytes_after</code> over runs where both were measured. Can be negative: compaction
         * rewrites files and a run can legitimately end up larger.
         *
         * @param bytesReclaimed the value
         * @return this builder
         */
        public Builder bytesReclaimed(Long bytesReclaimed) {
            this.bytesReclaimed = bytesReclaimed;
            return this;
        }

        /**
         * Files merged away, same basis as <code>bytes_reclaimed</code>.
         *
         * @param filesRemoved the value
         * @return this builder
         */
        public Builder filesRemoved(Long filesRemoved) {
            this.filesRemoved = filesRemoved;
            return this;
        }

        /**
         * The {@code last_run_at} property.
         *
         * @param lastRunAt the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder lastRunAt(OffsetDateTime lastRunAt) {
            this.lastRunAt = JsonField.ofNullable(lastRunAt);
            return this;
        }

        /**
         * The {@code last_run_status} property.
         *
         * @param lastRunStatus the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder lastRunStatus(String lastRunStatus) {
            this.lastRunStatus = JsonField.ofNullable(lastRunStatus);
            return this;
        }

        /**
         * The {@code last_success_at} property.
         *
         * @param lastSuccessAt the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder lastSuccessAt(OffsetDateTime lastSuccessAt) {
            this.lastSuccessAt = JsonField.ofNullable(lastSuccessAt);
            return this;
        }

        /**
         * The {@code runs_failed} property.
         *
         * @param runsFailed the value
         * @return this builder
         */
        public Builder runsFailed(Long runsFailed) {
            this.runsFailed = runsFailed;
            return this;
        }

        /**
         * Runs still in flight (or never terminated) at read time.
         *
         * @param runsRunning the value
         * @return this builder
         */
        public Builder runsRunning(Long runsRunning) {
            this.runsRunning = runsRunning;
            return this;
        }

        /**
         * The {@code runs_succeeded} property.
         *
         * @param runsSucceeded the value
         * @return this builder
         */
        public Builder runsSucceeded(Long runsSucceeded) {
            this.runsSucceeded = runsSucceeded;
            return this;
        }

        /**
         * The {@code runs_total} property.
         *
         * @param runsTotal the value
         * @return this builder
         */
        public Builder runsTotal(Long runsTotal) {
            this.runsTotal = runsTotal;
            return this;
        }

        /**
         * The {@code snapshots_expired} property.
         *
         * @param snapshotsExpired the value
         * @return this builder
         */
        public Builder snapshotsExpired(Long snapshotsExpired) {
            this.snapshotsExpired = snapshotsExpired;
            return this;
        }

        /**
         * The {@code tables_last_run} property.
         *
         * @param tablesLastRun the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder tablesLastRun(Integer tablesLastRun) {
            this.tablesLastRun = JsonField.ofNullable(tablesLastRun);
            return this;
        }

        /**
         * Length of the window these totals cover.
         *
         * @param windowDays the value
         * @return this builder
         */
        public Builder windowDays(Integer windowDays) {
            this.windowDays = windowDays;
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
         * The {@code IcebergOptimizeSummary}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public IcebergOptimizeSummary build() {
            Utils.checkRequired(bytesReclaimed, "bytes_reclaimed");
            Utils.checkRequired(filesRemoved, "files_removed");
            Utils.checkRequired(runsFailed, "runs_failed");
            Utils.checkRequired(runsRunning, "runs_running");
            Utils.checkRequired(runsSucceeded, "runs_succeeded");
            Utils.checkRequired(runsTotal, "runs_total");
            Utils.checkRequired(snapshotsExpired, "snapshots_expired");
            Utils.checkRequired(windowDays, "window_days");
            return new IcebergOptimizeSummary(this);
        }
    }

    /**
     * Parse {@code json} as {@code IcebergOptimizeSummary}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static IcebergOptimizeSummary fromJson(String json) {
        return Utils.parse(json, IcebergOptimizeSummary.class);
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

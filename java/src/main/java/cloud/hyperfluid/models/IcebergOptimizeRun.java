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
import java.util.UUID;

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class IcebergOptimizeRun {
    @JsonProperty("completed_at")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> completedAt = JsonField.missing();

    @JsonProperty("created_at")
    private OffsetDateTime createdAt;

    @JsonProperty("duration_ms")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> durationMs = JsonField.missing();

    @JsonProperty("error_details")
    private Object errorDetails;

    @JsonProperty("finished_reason")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> finishedReason = JsonField.missing();

    @JsonProperty("id")
    private UUID id;

    @JsonProperty("job_name")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> jobName = JsonField.missing();

    @JsonProperty("log_output")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> logOutput = JsonField.missing();

    @JsonProperty("metrics")
    private Object metrics;

    @JsonProperty("namespace")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> namespace = JsonField.missing();

    @JsonProperty("optimize_config_id")
    private UUID optimizeConfigId;

    @JsonProperty("pod_name")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> podName = JsonField.missing();

    @JsonProperty("started_at")
    private OffsetDateTime startedAt;

    @JsonProperty("status")
    private String status;

    @JsonProperty("table_results")
    private Object tableResults;

    @JsonProperty("tables_failed")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> tablesFailed = JsonField.missing();

    @JsonProperty("tables_processed")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> tablesProcessed = JsonField.missing();

    @JsonProperty("tables_succeeded")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> tablesSucceeded = JsonField.missing();

    @JsonProperty("trigger_source")
    private String triggerSource;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private IcebergOptimizeRun() {}

    private IcebergOptimizeRun(Builder builder) {
        this.completedAt = builder.completedAt;
        this.createdAt = builder.createdAt;
        this.durationMs = builder.durationMs;
        this.errorDetails = builder.errorDetails;
        this.finishedReason = builder.finishedReason;
        this.id = builder.id;
        this.jobName = builder.jobName;
        this.logOutput = builder.logOutput;
        this.metrics = builder.metrics;
        this.namespace = builder.namespace;
        this.optimizeConfigId = builder.optimizeConfigId;
        this.podName = builder.podName;
        this.startedAt = builder.startedAt;
        this.status = builder.status;
        this.tableResults = builder.tableResults;
        this.tablesFailed = builder.tablesFailed;
        this.tablesProcessed = builder.tablesProcessed;
        this.tablesSucceeded = builder.tablesSucceeded;
        this.triggerSource = builder.triggerSource;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code IcebergOptimizeRun}.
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
        builder.completedAt = completedAt;
        builder.createdAt = createdAt;
        builder.durationMs = durationMs;
        builder.errorDetails = errorDetails;
        builder.finishedReason = finishedReason;
        builder.id = id;
        builder.jobName = jobName;
        builder.logOutput = logOutput;
        builder.metrics = metrics;
        builder.namespace = namespace;
        builder.optimizeConfigId = optimizeConfigId;
        builder.podName = podName;
        builder.startedAt = startedAt;
        builder.status = status;
        builder.tableResults = tableResults;
        builder.tablesFailed = tablesFailed;
        builder.tablesProcessed = tablesProcessed;
        builder.tablesSucceeded = tablesSucceeded;
        builder.triggerSource = triggerSource;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code completed_at} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<OffsetDateTime> completedAt() {
        return completedAt.asOptional();
    }

    /**
     * The {@code created_at} property.
     *
     * @return the value, never null
     */
    public OffsetDateTime createdAt() {
        return Utils.required(createdAt, "created_at");
    }

    /**
     * Wall-clock duration measured by the runner.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Long> durationMs() {
        return durationMs.asOptional();
    }

    /**
     * Errors the runner reported. Always <code>null</code> in the history list; read the run itself
     * (<code>GET …/optimize/runs/{run_id}</code>) for it.
     *
     * @return the value, empty when unset
     */
    public Optional<Object> errorDetails() {
        return Optional.ofNullable(errorDetails);
    }

    /**
     * Set when the terminal status did not come from the runner itself (today: the stuck-run
     * reaper).
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> finishedReason() {
        return finishedReason.asOptional();
    }

    /**
     * The {@code id} property.
     *
     * @return the value, never null
     */
    public UUID id() {
        return Utils.required(id, "id");
    }

    /**
     * The {@code job_name} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> jobName() {
        return jobName.asOptional();
    }

    /**
     * Raw log lines the runner reported, newest last. The pod's full output lives in the log store
     * and is read through the run's <code>/logs</code> route; this is the summary the runner chose
     * to persist. Always <code>null</code> in the history list; read the run itself for it.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> logOutput() {
        return logOutput.asOptional();
    }

    /**
     * Run-level outcome totals — see [<code>OptimizeRunMetrics</code>].
     *
     * @return the value, empty when unset
     */
    public Optional<Object> metrics() {
        return Optional.ofNullable(metrics);
    }

    /**
     * The {@code namespace} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> namespace() {
        return namespace.asOptional();
    }

    /**
     * The {@code optimize_config_id} property.
     *
     * @return the value, never null
     */
    public UUID optimizeConfigId() {
        return Utils.required(optimizeConfigId, "optimize_config_id");
    }

    /**
     * Pod that executed the run, as it reported itself. Scopes the log query; <code>None</code>
     * means the run never got far enough to register.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> podName() {
        return podName.asOptional();
    }

    /**
     * The {@code started_at} property.
     *
     * @return the value, never null
     */
    public OffsetDateTime startedAt() {
        return Utils.required(startedAt, "started_at");
    }

    /**
     * The {@code status} property.
     *
     * @return the value, never null
     */
    public String status() {
        return Utils.required(status, "status");
    }

    /**
     * Per-table results — see [<code>OptimizeTableResult</code>]. Always <code>null</code> in the
     * history list; read the run itself for it.
     *
     * @return the value, empty when unset
     */
    public Optional<Object> tableResults() {
        return Optional.ofNullable(tableResults);
    }

    /**
     * The {@code tables_failed} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> tablesFailed() {
        return tablesFailed.asOptional();
    }

    /**
     * The {@code tables_processed} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> tablesProcessed() {
        return tablesProcessed.asOptional();
    }

    /**
     * The {@code tables_succeeded} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> tablesSucceeded() {
        return tablesSucceeded.asOptional();
    }

    /**
     * <code>scheduled</code> or <code>manual</code>.
     *
     * @return the value, never null
     */
    public String triggerSource() {
        return Utils.required(triggerSource, "trigger_source");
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
        IcebergOptimizeRun that = (IcebergOptimizeRun) o;
        return Objects.equals(completedAt, that.completedAt)
                && Objects.equals(createdAt, that.createdAt)
                && Objects.equals(durationMs, that.durationMs)
                && Objects.equals(errorDetails, that.errorDetails)
                && Objects.equals(finishedReason, that.finishedReason)
                && Objects.equals(id, that.id)
                && Objects.equals(jobName, that.jobName)
                && Objects.equals(logOutput, that.logOutput)
                && Objects.equals(metrics, that.metrics)
                && Objects.equals(namespace, that.namespace)
                && Objects.equals(optimizeConfigId, that.optimizeConfigId)
                && Objects.equals(podName, that.podName)
                && Objects.equals(startedAt, that.startedAt)
                && Objects.equals(status, that.status)
                && Objects.equals(tableResults, that.tableResults)
                && Objects.equals(tablesFailed, that.tablesFailed)
                && Objects.equals(tablesProcessed, that.tablesProcessed)
                && Objects.equals(tablesSucceeded, that.tablesSucceeded)
                && Objects.equals(triggerSource, that.triggerSource)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                completedAt,
                createdAt,
                durationMs,
                errorDetails,
                finishedReason,
                id,
                jobName,
                logOutput,
                metrics,
                namespace,
                optimizeConfigId,
                podName,
                startedAt,
                status,
                tableResults,
                tablesFailed,
                tablesProcessed,
                tablesSucceeded,
                triggerSource,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "IcebergOptimizeRun{"
                + "completedAt="
                + completedAt
                + ", createdAt="
                + createdAt
                + ", durationMs="
                + durationMs
                + ", errorDetails="
                + errorDetails
                + ", finishedReason="
                + finishedReason
                + ", id="
                + id
                + ", jobName="
                + jobName
                + ", logOutput="
                + logOutput
                + ", metrics="
                + metrics
                + ", namespace="
                + namespace
                + ", optimizeConfigId="
                + optimizeConfigId
                + ", podName="
                + podName
                + ", startedAt="
                + startedAt
                + ", status="
                + status
                + ", tableResults="
                + tableResults
                + ", tablesFailed="
                + tablesFailed
                + ", tablesProcessed="
                + tablesProcessed
                + ", tablesSucceeded="
                + tablesSucceeded
                + ", triggerSource="
                + triggerSource
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link IcebergOptimizeRun}. */
    public static final class Builder {
        private JsonField<OffsetDateTime> completedAt = JsonField.missing();
        private OffsetDateTime createdAt;
        private JsonField<Long> durationMs = JsonField.missing();
        private Object errorDetails;
        private JsonField<String> finishedReason = JsonField.missing();
        private UUID id;
        private JsonField<String> jobName = JsonField.missing();
        private JsonField<String> logOutput = JsonField.missing();
        private Object metrics;
        private JsonField<String> namespace = JsonField.missing();
        private UUID optimizeConfigId;
        private JsonField<String> podName = JsonField.missing();
        private OffsetDateTime startedAt;
        private String status;
        private Object tableResults;
        private JsonField<Integer> tablesFailed = JsonField.missing();
        private JsonField<Integer> tablesProcessed = JsonField.missing();
        private JsonField<Integer> tablesSucceeded = JsonField.missing();
        private String triggerSource;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code completed_at} property.
         *
         * @param completedAt the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder completedAt(OffsetDateTime completedAt) {
            this.completedAt = JsonField.ofNullable(completedAt);
            return this;
        }

        /**
         * The {@code created_at} property.
         *
         * @param createdAt the value
         * @return this builder
         */
        public Builder createdAt(OffsetDateTime createdAt) {
            this.createdAt = createdAt;
            return this;
        }

        /**
         * Wall-clock duration measured by the runner.
         *
         * @param durationMs the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder durationMs(Long durationMs) {
            this.durationMs = JsonField.ofNullable(durationMs);
            return this;
        }

        /**
         * Errors the runner reported. Always <code>null</code> in the history list; read the run
         * itself (<code>GET …/optimize/runs/{run_id}</code>) for it.
         *
         * @param errorDetails the value
         * @return this builder
         */
        public Builder errorDetails(Object errorDetails) {
            this.errorDetails = errorDetails;
            return this;
        }

        /**
         * Set when the terminal status did not come from the runner itself (today: the stuck-run
         * reaper).
         *
         * @param finishedReason the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder finishedReason(String finishedReason) {
            this.finishedReason = JsonField.ofNullable(finishedReason);
            return this;
        }

        /**
         * The {@code id} property.
         *
         * @param id the value
         * @return this builder
         */
        public Builder id(UUID id) {
            this.id = id;
            return this;
        }

        /**
         * The {@code job_name} property.
         *
         * @param jobName the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder jobName(String jobName) {
            this.jobName = JsonField.ofNullable(jobName);
            return this;
        }

        /**
         * Raw log lines the runner reported, newest last. The pod's full output lives in the log
         * store and is read through the run's <code>/logs</code> route; this is the summary the
         * runner chose to persist. Always <code>null</code> in the history list; read the run
         * itself for it.
         *
         * @param logOutput the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder logOutput(String logOutput) {
            this.logOutput = JsonField.ofNullable(logOutput);
            return this;
        }

        /**
         * Run-level outcome totals — see [<code>OptimizeRunMetrics</code>].
         *
         * @param metrics the value
         * @return this builder
         */
        public Builder metrics(Object metrics) {
            this.metrics = metrics;
            return this;
        }

        /**
         * The {@code namespace} property.
         *
         * @param namespace the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder namespace(String namespace) {
            this.namespace = JsonField.ofNullable(namespace);
            return this;
        }

        /**
         * The {@code optimize_config_id} property.
         *
         * @param optimizeConfigId the value
         * @return this builder
         */
        public Builder optimizeConfigId(UUID optimizeConfigId) {
            this.optimizeConfigId = optimizeConfigId;
            return this;
        }

        /**
         * Pod that executed the run, as it reported itself. Scopes the log query; <code>None</code>
         * means the run never got far enough to register.
         *
         * @param podName the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder podName(String podName) {
            this.podName = JsonField.ofNullable(podName);
            return this;
        }

        /**
         * The {@code started_at} property.
         *
         * @param startedAt the value
         * @return this builder
         */
        public Builder startedAt(OffsetDateTime startedAt) {
            this.startedAt = startedAt;
            return this;
        }

        /**
         * The {@code status} property.
         *
         * @param status the value
         * @return this builder
         */
        public Builder status(String status) {
            this.status = status;
            return this;
        }

        /**
         * Per-table results — see [<code>OptimizeTableResult</code>]. Always <code>null</code> in
         * the history list; read the run itself for it.
         *
         * @param tableResults the value
         * @return this builder
         */
        public Builder tableResults(Object tableResults) {
            this.tableResults = tableResults;
            return this;
        }

        /**
         * The {@code tables_failed} property.
         *
         * @param tablesFailed the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder tablesFailed(Integer tablesFailed) {
            this.tablesFailed = JsonField.ofNullable(tablesFailed);
            return this;
        }

        /**
         * The {@code tables_processed} property.
         *
         * @param tablesProcessed the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder tablesProcessed(Integer tablesProcessed) {
            this.tablesProcessed = JsonField.ofNullable(tablesProcessed);
            return this;
        }

        /**
         * The {@code tables_succeeded} property.
         *
         * @param tablesSucceeded the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder tablesSucceeded(Integer tablesSucceeded) {
            this.tablesSucceeded = JsonField.ofNullable(tablesSucceeded);
            return this;
        }

        /**
         * <code>scheduled</code> or <code>manual</code>.
         *
         * @param triggerSource the value
         * @return this builder
         */
        public Builder triggerSource(String triggerSource) {
            this.triggerSource = triggerSource;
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
         * The {@code IcebergOptimizeRun}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public IcebergOptimizeRun build() {
            Utils.checkRequired(createdAt, "created_at");
            Utils.checkRequired(id, "id");
            Utils.checkRequired(optimizeConfigId, "optimize_config_id");
            Utils.checkRequired(startedAt, "started_at");
            Utils.checkRequired(status, "status");
            Utils.checkRequired(triggerSource, "trigger_source");
            return new IcebergOptimizeRun(this);
        }
    }

    /**
     * Parse {@code json} as {@code IcebergOptimizeRun}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static IcebergOptimizeRun fromJson(String json) {
        return Utils.parse(json, IcebergOptimizeRun.class);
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

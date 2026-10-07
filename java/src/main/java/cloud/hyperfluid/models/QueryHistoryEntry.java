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
public final class QueryHistoryEntry {
    @JsonProperty("analysis_time_ms")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> analysisTimeMs = JsonField.missing();

    @JsonProperty("bytes_scanned")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> bytesScanned = JsonField.missing();

    @JsonProperty("cpu_time_ms")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> cpuTimeMs = JsonField.missing();

    @JsonProperty("created_at")
    private OffsetDateTime createdAt;

    @JsonProperty("data_dock_id")
    private UUID dataDockId;

    @JsonProperty("error_message")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> errorMessage = JsonField.missing();

    @JsonProperty("executed_as_service_account_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> executedAsServiceAccountId = JsonField.missing();

    @JsonProperty("execution_time_ms")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> executionTimeMs = JsonField.missing();

    @JsonProperty("id")
    private UUID id;

    @JsonProperty("organization_id")
    private UUID organizationId;

    @JsonProperty("output_bytes")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> outputBytes = JsonField.missing();

    @JsonProperty("output_rows")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> outputRows = JsonField.missing();

    @JsonProperty("peak_memory_bytes")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> peakMemoryBytes = JsonField.missing();

    @JsonProperty("physical_input_bytes")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> physicalInputBytes = JsonField.missing();

    @JsonProperty("physical_input_rows")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> physicalInputRows = JsonField.missing();

    @JsonProperty("planning_time_ms")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> planningTimeMs = JsonField.missing();

    @JsonProperty("queued_time_ms")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> queuedTimeMs = JsonField.missing();

    @JsonProperty("result_data")
    private Object resultData;

    @JsonProperty("rows_returned")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> rowsReturned = JsonField.missing();

    @JsonProperty("saved_query_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> savedQueryId = JsonField.missing();

    @JsonProperty("scheduled_query_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> scheduledQueryId = JsonField.missing();

    @JsonProperty("sql_text")
    private String sqlText;

    @JsonProperty("statement_type")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> statementType = JsonField.missing();

    @JsonProperty("status")
    private String status;

    @JsonProperty("trino_query_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> trinoQueryId = JsonField.missing();

    @JsonProperty("user_id")
    private UUID userId;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private QueryHistoryEntry() {}

    private QueryHistoryEntry(Builder builder) {
        this.analysisTimeMs = builder.analysisTimeMs;
        this.bytesScanned = builder.bytesScanned;
        this.cpuTimeMs = builder.cpuTimeMs;
        this.createdAt = builder.createdAt;
        this.dataDockId = builder.dataDockId;
        this.errorMessage = builder.errorMessage;
        this.executedAsServiceAccountId = builder.executedAsServiceAccountId;
        this.executionTimeMs = builder.executionTimeMs;
        this.id = builder.id;
        this.organizationId = builder.organizationId;
        this.outputBytes = builder.outputBytes;
        this.outputRows = builder.outputRows;
        this.peakMemoryBytes = builder.peakMemoryBytes;
        this.physicalInputBytes = builder.physicalInputBytes;
        this.physicalInputRows = builder.physicalInputRows;
        this.planningTimeMs = builder.planningTimeMs;
        this.queuedTimeMs = builder.queuedTimeMs;
        this.resultData = builder.resultData;
        this.rowsReturned = builder.rowsReturned;
        this.savedQueryId = builder.savedQueryId;
        this.scheduledQueryId = builder.scheduledQueryId;
        this.sqlText = builder.sqlText;
        this.statementType = builder.statementType;
        this.status = builder.status;
        this.trinoQueryId = builder.trinoQueryId;
        this.userId = builder.userId;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code QueryHistoryEntry}.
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
        builder.analysisTimeMs = analysisTimeMs;
        builder.bytesScanned = bytesScanned;
        builder.cpuTimeMs = cpuTimeMs;
        builder.createdAt = createdAt;
        builder.dataDockId = dataDockId;
        builder.errorMessage = errorMessage;
        builder.executedAsServiceAccountId = executedAsServiceAccountId;
        builder.executionTimeMs = executionTimeMs;
        builder.id = id;
        builder.organizationId = organizationId;
        builder.outputBytes = outputBytes;
        builder.outputRows = outputRows;
        builder.peakMemoryBytes = peakMemoryBytes;
        builder.physicalInputBytes = physicalInputBytes;
        builder.physicalInputRows = physicalInputRows;
        builder.planningTimeMs = planningTimeMs;
        builder.queuedTimeMs = queuedTimeMs;
        builder.resultData = resultData;
        builder.rowsReturned = rowsReturned;
        builder.savedQueryId = savedQueryId;
        builder.scheduledQueryId = scheduledQueryId;
        builder.sqlText = sqlText;
        builder.statementType = statementType;
        builder.status = status;
        builder.trinoQueryId = trinoQueryId;
        builder.userId = userId;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code analysis_time_ms} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Long> analysisTimeMs() {
        return analysisTimeMs.asOptional();
    }

    /**
     * The {@code bytes_scanned} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Long> bytesScanned() {
        return bytesScanned.asOptional();
    }

    /**
     * The {@code cpu_time_ms} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Long> cpuTimeMs() {
        return cpuTimeMs.asOptional();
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
     * The {@code data_dock_id} property.
     *
     * @return the value, never null
     */
    public UUID dataDockId() {
        return Utils.required(dataDockId, "data_dock_id");
    }

    /**
     * The {@code error_message} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> errorMessage() {
        return errorMessage.asOptional();
    }

    /**
     * The service account whose token actually executed this run, and which Trino/OPA therefore
     * authorized it as.
     *
     * <p>Distinct from <code>user_id</code>, which is who the run is attributed to. For an
     * interactive run they are the same person and this is <code>None</code>. For a scheduled run
     * they differ by design (see ADR-0041): the query belongs to its author, but it reads the data
     * as the account assigned to it. Recorded per run rather than derived from the schedule,
     * because a schedule's account can be reassigned and the audit question is about the identity
     * that held the token at run time.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> executedAsServiceAccountId() {
        return executedAsServiceAccountId.asOptional();
    }

    /**
     * The {@code execution_time_ms} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Long> executionTimeMs() {
        return executionTimeMs.asOptional();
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
     * The {@code organization_id} property.
     *
     * @return the value, never null
     */
    public UUID organizationId() {
        return Utils.required(organizationId, "organization_id");
    }

    /**
     * The {@code output_bytes} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Long> outputBytes() {
        return outputBytes.asOptional();
    }

    /**
     * The {@code output_rows} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Long> outputRows() {
        return outputRows.asOptional();
    }

    /**
     * The {@code peak_memory_bytes} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Long> peakMemoryBytes() {
        return peakMemoryBytes.asOptional();
    }

    /**
     * The {@code physical_input_bytes} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Long> physicalInputBytes() {
        return physicalInputBytes.asOptional();
    }

    /**
     * The {@code physical_input_rows} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Long> physicalInputRows() {
        return physicalInputRows.asOptional();
    }

    /**
     * The {@code planning_time_ms} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Long> planningTimeMs() {
        return planningTimeMs.asOptional();
    }

    /**
     * The {@code queued_time_ms} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Long> queuedTimeMs() {
        return queuedTimeMs.asOptional();
    }

    /**
     * The run's actual output — <code>{columns, rows, total_rows, truncated}</code> — populated
     * only for scheduled runs (<code>scheduled_query_id.is_some()</code>), capped to <code>
     * MAX_STORED_RESULT_ROWS</code>. <code>None</code> on every row returned by <code>list()</code>
     * (kept out of that query to stay light for the interactive History tab); only a single-entry
     * fetch selects it.
     *
     * @return the value, empty when unset
     */
    public Optional<Object> resultData() {
        return Optional.ofNullable(resultData);
    }

    /**
     * The {@code rows_returned} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Long> rowsReturned() {
        return rowsReturned.asOptional();
    }

    /**
     * The {@code saved_query_id} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> savedQueryId() {
        return savedQueryId.asOptional();
    }

    /**
     * Set when a scheduler triggered this run, to the id of the saved query whose <code>schedule
     * </code> came due — <code>saved_query_id</code> alone cannot tell a scheduled run from a user
     * clicking Run on the same saved query.
     *
     * <p>Reserved by the original SQL Runner design (PRD-001), which modelled a scheduled query as
     * its own entity. A schedule is a property of a saved query instead, so this now points at that
     * saved query rather than at a separate row. Populated whenever a run is schedule-triggered —
     * the cron poller or an on-demand <code>run_saved_query</code> call — and <code>None</code> for
     * ordinary interactive runs.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> scheduledQueryId() {
        return scheduledQueryId.asOptional();
    }

    /**
     * The {@code sql_text} property.
     *
     * @return the value, never null
     */
    public String sqlText() {
        return Utils.required(sqlText, "sql_text");
    }

    /**
     * The {@code statement_type} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> statementType() {
        return statementType.asOptional();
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
     * The {@code trino_query_id} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> trinoQueryId() {
        return trinoQueryId.asOptional();
    }

    /**
     * The {@code user_id} property.
     *
     * @return the value, never null
     */
    public UUID userId() {
        return Utils.required(userId, "user_id");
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
        QueryHistoryEntry that = (QueryHistoryEntry) o;
        return Objects.equals(analysisTimeMs, that.analysisTimeMs)
                && Objects.equals(bytesScanned, that.bytesScanned)
                && Objects.equals(cpuTimeMs, that.cpuTimeMs)
                && Objects.equals(createdAt, that.createdAt)
                && Objects.equals(dataDockId, that.dataDockId)
                && Objects.equals(errorMessage, that.errorMessage)
                && Objects.equals(executedAsServiceAccountId, that.executedAsServiceAccountId)
                && Objects.equals(executionTimeMs, that.executionTimeMs)
                && Objects.equals(id, that.id)
                && Objects.equals(organizationId, that.organizationId)
                && Objects.equals(outputBytes, that.outputBytes)
                && Objects.equals(outputRows, that.outputRows)
                && Objects.equals(peakMemoryBytes, that.peakMemoryBytes)
                && Objects.equals(physicalInputBytes, that.physicalInputBytes)
                && Objects.equals(physicalInputRows, that.physicalInputRows)
                && Objects.equals(planningTimeMs, that.planningTimeMs)
                && Objects.equals(queuedTimeMs, that.queuedTimeMs)
                && Objects.equals(resultData, that.resultData)
                && Objects.equals(rowsReturned, that.rowsReturned)
                && Objects.equals(savedQueryId, that.savedQueryId)
                && Objects.equals(scheduledQueryId, that.scheduledQueryId)
                && Objects.equals(sqlText, that.sqlText)
                && Objects.equals(statementType, that.statementType)
                && Objects.equals(status, that.status)
                && Objects.equals(trinoQueryId, that.trinoQueryId)
                && Objects.equals(userId, that.userId)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                analysisTimeMs,
                bytesScanned,
                cpuTimeMs,
                createdAt,
                dataDockId,
                errorMessage,
                executedAsServiceAccountId,
                executionTimeMs,
                id,
                organizationId,
                outputBytes,
                outputRows,
                peakMemoryBytes,
                physicalInputBytes,
                physicalInputRows,
                planningTimeMs,
                queuedTimeMs,
                resultData,
                rowsReturned,
                savedQueryId,
                scheduledQueryId,
                sqlText,
                statementType,
                status,
                trinoQueryId,
                userId,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "QueryHistoryEntry{"
                + "analysisTimeMs="
                + analysisTimeMs
                + ", bytesScanned="
                + bytesScanned
                + ", cpuTimeMs="
                + cpuTimeMs
                + ", createdAt="
                + createdAt
                + ", dataDockId="
                + dataDockId
                + ", errorMessage="
                + errorMessage
                + ", executedAsServiceAccountId="
                + executedAsServiceAccountId
                + ", executionTimeMs="
                + executionTimeMs
                + ", id="
                + id
                + ", organizationId="
                + organizationId
                + ", outputBytes="
                + outputBytes
                + ", outputRows="
                + outputRows
                + ", peakMemoryBytes="
                + peakMemoryBytes
                + ", physicalInputBytes="
                + physicalInputBytes
                + ", physicalInputRows="
                + physicalInputRows
                + ", planningTimeMs="
                + planningTimeMs
                + ", queuedTimeMs="
                + queuedTimeMs
                + ", resultData="
                + resultData
                + ", rowsReturned="
                + rowsReturned
                + ", savedQueryId="
                + savedQueryId
                + ", scheduledQueryId="
                + scheduledQueryId
                + ", sqlText="
                + sqlText
                + ", statementType="
                + statementType
                + ", status="
                + status
                + ", trinoQueryId="
                + trinoQueryId
                + ", userId="
                + userId
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link QueryHistoryEntry}. */
    public static final class Builder {
        private JsonField<Long> analysisTimeMs = JsonField.missing();
        private JsonField<Long> bytesScanned = JsonField.missing();
        private JsonField<Long> cpuTimeMs = JsonField.missing();
        private OffsetDateTime createdAt;
        private UUID dataDockId;
        private JsonField<String> errorMessage = JsonField.missing();
        private JsonField<UUID> executedAsServiceAccountId = JsonField.missing();
        private JsonField<Long> executionTimeMs = JsonField.missing();
        private UUID id;
        private UUID organizationId;
        private JsonField<Long> outputBytes = JsonField.missing();
        private JsonField<Long> outputRows = JsonField.missing();
        private JsonField<Long> peakMemoryBytes = JsonField.missing();
        private JsonField<Long> physicalInputBytes = JsonField.missing();
        private JsonField<Long> physicalInputRows = JsonField.missing();
        private JsonField<Long> planningTimeMs = JsonField.missing();
        private JsonField<Long> queuedTimeMs = JsonField.missing();
        private Object resultData;
        private JsonField<Long> rowsReturned = JsonField.missing();
        private JsonField<UUID> savedQueryId = JsonField.missing();
        private JsonField<UUID> scheduledQueryId = JsonField.missing();
        private String sqlText;
        private JsonField<String> statementType = JsonField.missing();
        private String status;
        private JsonField<String> trinoQueryId = JsonField.missing();
        private UUID userId;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code analysis_time_ms} property.
         *
         * @param analysisTimeMs the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder analysisTimeMs(Long analysisTimeMs) {
            this.analysisTimeMs = JsonField.ofNullable(analysisTimeMs);
            return this;
        }

        /**
         * The {@code bytes_scanned} property.
         *
         * @param bytesScanned the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder bytesScanned(Long bytesScanned) {
            this.bytesScanned = JsonField.ofNullable(bytesScanned);
            return this;
        }

        /**
         * The {@code cpu_time_ms} property.
         *
         * @param cpuTimeMs the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder cpuTimeMs(Long cpuTimeMs) {
            this.cpuTimeMs = JsonField.ofNullable(cpuTimeMs);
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
         * The {@code data_dock_id} property.
         *
         * @param dataDockId the value
         * @return this builder
         */
        public Builder dataDockId(UUID dataDockId) {
            this.dataDockId = dataDockId;
            return this;
        }

        /**
         * The {@code error_message} property.
         *
         * @param errorMessage the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder errorMessage(String errorMessage) {
            this.errorMessage = JsonField.ofNullable(errorMessage);
            return this;
        }

        /**
         * The service account whose token actually executed this run, and which Trino/OPA therefore
         * authorized it as.
         *
         * <p>Distinct from <code>user_id</code>, which is who the run is attributed to. For an
         * interactive run they are the same person and this is <code>None</code>. For a scheduled
         * run they differ by design (see ADR-0041): the query belongs to its author, but it reads
         * the data as the account assigned to it. Recorded per run rather than derived from the
         * schedule, because a schedule's account can be reassigned and the audit question is about
         * the identity that held the token at run time.
         *
         * @param executedAsServiceAccountId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder executedAsServiceAccountId(UUID executedAsServiceAccountId) {
            this.executedAsServiceAccountId = JsonField.ofNullable(executedAsServiceAccountId);
            return this;
        }

        /**
         * The {@code execution_time_ms} property.
         *
         * @param executionTimeMs the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder executionTimeMs(Long executionTimeMs) {
            this.executionTimeMs = JsonField.ofNullable(executionTimeMs);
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
         * The {@code organization_id} property.
         *
         * @param organizationId the value
         * @return this builder
         */
        public Builder organizationId(UUID organizationId) {
            this.organizationId = organizationId;
            return this;
        }

        /**
         * The {@code output_bytes} property.
         *
         * @param outputBytes the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder outputBytes(Long outputBytes) {
            this.outputBytes = JsonField.ofNullable(outputBytes);
            return this;
        }

        /**
         * The {@code output_rows} property.
         *
         * @param outputRows the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder outputRows(Long outputRows) {
            this.outputRows = JsonField.ofNullable(outputRows);
            return this;
        }

        /**
         * The {@code peak_memory_bytes} property.
         *
         * @param peakMemoryBytes the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder peakMemoryBytes(Long peakMemoryBytes) {
            this.peakMemoryBytes = JsonField.ofNullable(peakMemoryBytes);
            return this;
        }

        /**
         * The {@code physical_input_bytes} property.
         *
         * @param physicalInputBytes the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder physicalInputBytes(Long physicalInputBytes) {
            this.physicalInputBytes = JsonField.ofNullable(physicalInputBytes);
            return this;
        }

        /**
         * The {@code physical_input_rows} property.
         *
         * @param physicalInputRows the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder physicalInputRows(Long physicalInputRows) {
            this.physicalInputRows = JsonField.ofNullable(physicalInputRows);
            return this;
        }

        /**
         * The {@code planning_time_ms} property.
         *
         * @param planningTimeMs the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder planningTimeMs(Long planningTimeMs) {
            this.planningTimeMs = JsonField.ofNullable(planningTimeMs);
            return this;
        }

        /**
         * The {@code queued_time_ms} property.
         *
         * @param queuedTimeMs the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder queuedTimeMs(Long queuedTimeMs) {
            this.queuedTimeMs = JsonField.ofNullable(queuedTimeMs);
            return this;
        }

        /**
         * The run's actual output — <code>{columns, rows, total_rows, truncated}</code> — populated
         * only for scheduled runs (<code>scheduled_query_id.is_some()</code>), capped to <code>
         * MAX_STORED_RESULT_ROWS</code>. <code>None</code> on every row returned by <code>list()
         * </code> (kept out of that query to stay light for the interactive History tab); only a
         * single-entry fetch selects it.
         *
         * @param resultData the value
         * @return this builder
         */
        public Builder resultData(Object resultData) {
            this.resultData = resultData;
            return this;
        }

        /**
         * The {@code rows_returned} property.
         *
         * @param rowsReturned the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder rowsReturned(Long rowsReturned) {
            this.rowsReturned = JsonField.ofNullable(rowsReturned);
            return this;
        }

        /**
         * The {@code saved_query_id} property.
         *
         * @param savedQueryId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder savedQueryId(UUID savedQueryId) {
            this.savedQueryId = JsonField.ofNullable(savedQueryId);
            return this;
        }

        /**
         * Set when a scheduler triggered this run, to the id of the saved query whose <code>
         * schedule</code> came due — <code>saved_query_id</code> alone cannot tell a scheduled run
         * from a user clicking Run on the same saved query.
         *
         * <p>Reserved by the original SQL Runner design (PRD-001), which modelled a scheduled query
         * as its own entity. A schedule is a property of a saved query instead, so this now points
         * at that saved query rather than at a separate row. Populated whenever a run is
         * schedule-triggered — the cron poller or an on-demand <code>run_saved_query</code> call —
         * and <code>None</code> for ordinary interactive runs.
         *
         * @param scheduledQueryId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder scheduledQueryId(UUID scheduledQueryId) {
            this.scheduledQueryId = JsonField.ofNullable(scheduledQueryId);
            return this;
        }

        /**
         * The {@code sql_text} property.
         *
         * @param sqlText the value
         * @return this builder
         */
        public Builder sqlText(String sqlText) {
            this.sqlText = sqlText;
            return this;
        }

        /**
         * The {@code statement_type} property.
         *
         * @param statementType the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder statementType(String statementType) {
            this.statementType = JsonField.ofNullable(statementType);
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
         * The {@code trino_query_id} property.
         *
         * @param trinoQueryId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder trinoQueryId(String trinoQueryId) {
            this.trinoQueryId = JsonField.ofNullable(trinoQueryId);
            return this;
        }

        /**
         * The {@code user_id} property.
         *
         * @param userId the value
         * @return this builder
         */
        public Builder userId(UUID userId) {
            this.userId = userId;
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
         * The {@code QueryHistoryEntry}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public QueryHistoryEntry build() {
            Utils.checkRequired(createdAt, "created_at");
            Utils.checkRequired(dataDockId, "data_dock_id");
            Utils.checkRequired(id, "id");
            Utils.checkRequired(organizationId, "organization_id");
            Utils.checkRequired(sqlText, "sql_text");
            Utils.checkRequired(status, "status");
            Utils.checkRequired(userId, "user_id");
            return new QueryHistoryEntry(this);
        }
    }

    /**
     * Parse {@code json} as {@code QueryHistoryEntry}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static QueryHistoryEntry fromJson(String json) {
        return Utils.parse(json, QueryHistoryEntry.class);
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

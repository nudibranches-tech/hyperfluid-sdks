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
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

/**
 * A query-completion event, distilled from Trino's <code>QueryCompletedEvent</code>.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class TrinoQueryCompletedLog {
    @JsonProperty("client_source")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> clientSource = JsonField.missing();

    @JsonProperty("client_trace_tag")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> clientTraceTag = JsonField.missing();

    @JsonProperty("columns_accessed")
    private List<String> columnsAccessed;

    @JsonProperty("completed_at")
    private OffsetDateTime completedAt;

    @JsonProperty("cpu_time_ms")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> cpuTimeMs = JsonField.missing();

    @JsonProperty("created_at")
    private OffsetDateTime createdAt;

    @JsonProperty("data_dock_id")
    private UUID dataDockId;

    @JsonProperty("error_code")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> errorCode = JsonField.missing();

    @JsonProperty("event")
    private Map<String, Object> event;

    @JsonProperty("failure_message")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> failureMessage = JsonField.missing();

    @JsonProperty("input_bytes")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> inputBytes = JsonField.missing();

    @JsonProperty("input_rows")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> inputRows = JsonField.missing();

    @JsonProperty("output_bytes")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> outputBytes = JsonField.missing();

    @JsonProperty("output_rows")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> outputRows = JsonField.missing();

    @JsonProperty("peak_memory_bytes")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> peakMemoryBytes = JsonField.missing();

    @JsonProperty("query_id")
    private String queryId;

    @JsonProperty("query_state")
    private String queryState;

    @JsonProperty("query_type")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> queryType = JsonField.missing();

    @JsonProperty("queued_time_ms")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> queuedTimeMs = JsonField.missing();

    @JsonProperty("sql")
    private String sql;

    @JsonProperty("sql_fingerprint")
    private String sqlFingerprint;

    @JsonProperty("sql_truncated")
    private Boolean sqlTruncated;

    @JsonProperty("tables_touched")
    private List<String> tablesTouched;

    @JsonProperty("update_type")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> updateType = JsonField.missing();

    @JsonProperty("wall_time_ms")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> wallTimeMs = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private TrinoQueryCompletedLog() {}

    private TrinoQueryCompletedLog(Builder builder) {
        this.clientSource = builder.clientSource;
        this.clientTraceTag = builder.clientTraceTag;
        this.columnsAccessed = Utils.copyList(builder.columnsAccessed);
        this.completedAt = builder.completedAt;
        this.cpuTimeMs = builder.cpuTimeMs;
        this.createdAt = builder.createdAt;
        this.dataDockId = builder.dataDockId;
        this.errorCode = builder.errorCode;
        this.event = Utils.copyMap(builder.event);
        this.failureMessage = builder.failureMessage;
        this.inputBytes = builder.inputBytes;
        this.inputRows = builder.inputRows;
        this.outputBytes = builder.outputBytes;
        this.outputRows = builder.outputRows;
        this.peakMemoryBytes = builder.peakMemoryBytes;
        this.queryId = builder.queryId;
        this.queryState = builder.queryState;
        this.queryType = builder.queryType;
        this.queuedTimeMs = builder.queuedTimeMs;
        this.sql = builder.sql;
        this.sqlFingerprint = builder.sqlFingerprint;
        this.sqlTruncated = builder.sqlTruncated;
        this.tablesTouched = Utils.copyList(builder.tablesTouched);
        this.updateType = builder.updateType;
        this.wallTimeMs = builder.wallTimeMs;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code TrinoQueryCompletedLog}.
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
        builder.clientSource = clientSource;
        builder.clientTraceTag = clientTraceTag;
        builder.columnsAccessed = Utils.mutableList(columnsAccessed);
        builder.completedAt = completedAt;
        builder.cpuTimeMs = cpuTimeMs;
        builder.createdAt = createdAt;
        builder.dataDockId = dataDockId;
        builder.errorCode = errorCode;
        builder.event = Utils.mutableMap(event);
        builder.failureMessage = failureMessage;
        builder.inputBytes = inputBytes;
        builder.inputRows = inputRows;
        builder.outputBytes = outputBytes;
        builder.outputRows = outputRows;
        builder.peakMemoryBytes = peakMemoryBytes;
        builder.queryId = queryId;
        builder.queryState = queryState;
        builder.queryType = queryType;
        builder.queuedTimeMs = queuedTimeMs;
        builder.sql = sql;
        builder.sqlFingerprint = sqlFingerprint;
        builder.sqlTruncated = sqlTruncated;
        builder.tablesTouched = Utils.mutableList(tablesTouched);
        builder.updateType = updateType;
        builder.wallTimeMs = wallTimeMs;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code client_source} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> clientSource() {
        return clientSource.asOptional();
    }

    /**
     * The <code>hf_trace:</code> tag the submitting Hyperfluid client put in the statement —
     * tinyQuery's history entry id, or Bifrost's access-event <code>query_id</code> — so the audit
     * trace joins back to that client's own record. Absent for any other client (<code>trino-cli
     * </code>, a JDBC driver, …).
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> clientTraceTag() {
        return clientTraceTag.asOptional();
    }

    /**
     * <code>catalog.schema.table.column</code>, from <code>metadata.tables[].columns[]</code>.
     *
     * @return the value, never null
     */
    public List<String> columnsAccessed() {
        return Utils.required(columnsAccessed, "columns_accessed");
    }

    /**
     * The {@code completed_at} property.
     *
     * @return the value, never null
     */
    public OffsetDateTime completedAt() {
        return Utils.required(completedAt, "completed_at");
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
     * The console DB data-dock id — resolved from the URL path by the handler, NEVER trusted from
     * the body (Trino has no notion of it).
     *
     * @return the value, never null
     */
    public UUID dataDockId() {
        return Utils.required(dataDockId, "data_dock_id");
    }

    /**
     * The {@code error_code} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> errorCode() {
        return errorCode.asOptional();
    }

    /**
     * The Trino event, hygiene-stripped (huge plan/operator-summary/GC-stats fields removed,
     * warnings collapsed to <code>{code, message}</code>) but otherwise verbatim.
     *
     * @return the value, never null
     */
    public Map<String, Object> event() {
        return Utils.required(event, "event");
    }

    /**
     * The {@code failure_message} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> failureMessage() {
        return failureMessage.asOptional();
    }

    /**
     * The {@code input_bytes} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Long> inputBytes() {
        return inputBytes.asOptional();
    }

    /**
     * The {@code input_rows} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Long> inputRows() {
        return inputRows.asOptional();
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
     * The {@code query_id} property.
     *
     * @return the value, never null
     */
    public String queryId() {
        return Utils.required(queryId, "query_id");
    }

    /**
     * <code>FINISHED</code> / <code>FAILED</code> (Trino's <code>QueryState</code> enum, passed
     * through verbatim).
     *
     * @return the value, never null
     */
    public String queryState() {
        return Utils.required(queryState, "query_state");
    }

    /**
     * Trino's <code>QueryType</code> (<code>SELECT</code>, <code>INSERT</code>, <code>
     * DATA_DEFINITION</code>, …) from <code>context.queryType</code>; absent on rows ingested
     * before it was distilled.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> queryType() {
        return queryType.asOptional();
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
     * Always present: <code>metadata.query</code> is mandatory (see [<code>
     * build_trino_query_completed_log</code>]), just possibly capped. The <code>
     * /* hf_trace:… *&#47;</code> comment Hyperfluid's own clients attach is peeled off into [
     * <code>Self::client_trace_tag</code>] first, so this is the statement as the caller wrote it.
     *
     * @return the value, never null
     */
    public String sql() {
        return Utils.required(sql, "sql");
    }

    /**
     * [<code>hf_lib_query_engine::sql_fingerprint::sql_fingerprint_hash</code>] of the tag-stripped
     * statement: literals and whitespace collapsed, then hashed, so re-runs of one dashboard query
     * share a value to group on.
     *
     * @return the value, never null
     */
    public String sqlFingerprint() {
        return Utils.required(sqlFingerprint, "sql_fingerprint");
    }

    /**
     * The {@code sql_truncated} property.
     *
     * @return the value, never null
     */
    public Boolean sqlTruncated() {
        return Utils.required(sqlTruncated, "sql_truncated");
    }

    /**
     * The {@code tables_touched} property.
     *
     * @return the value, never null
     */
    public List<String> tablesTouched() {
        return Utils.required(tablesTouched, "tables_touched");
    }

    /**
     * The {@code update_type} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> updateType() {
        return updateType.asOptional();
    }

    /**
     * The {@code wall_time_ms} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Long> wallTimeMs() {
        return wallTimeMs.asOptional();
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
        TrinoQueryCompletedLog that = (TrinoQueryCompletedLog) o;
        return Objects.equals(clientSource, that.clientSource)
                && Objects.equals(clientTraceTag, that.clientTraceTag)
                && Objects.equals(columnsAccessed, that.columnsAccessed)
                && Objects.equals(completedAt, that.completedAt)
                && Objects.equals(cpuTimeMs, that.cpuTimeMs)
                && Objects.equals(createdAt, that.createdAt)
                && Objects.equals(dataDockId, that.dataDockId)
                && Objects.equals(errorCode, that.errorCode)
                && Objects.equals(event, that.event)
                && Objects.equals(failureMessage, that.failureMessage)
                && Objects.equals(inputBytes, that.inputBytes)
                && Objects.equals(inputRows, that.inputRows)
                && Objects.equals(outputBytes, that.outputBytes)
                && Objects.equals(outputRows, that.outputRows)
                && Objects.equals(peakMemoryBytes, that.peakMemoryBytes)
                && Objects.equals(queryId, that.queryId)
                && Objects.equals(queryState, that.queryState)
                && Objects.equals(queryType, that.queryType)
                && Objects.equals(queuedTimeMs, that.queuedTimeMs)
                && Objects.equals(sql, that.sql)
                && Objects.equals(sqlFingerprint, that.sqlFingerprint)
                && Objects.equals(sqlTruncated, that.sqlTruncated)
                && Objects.equals(tablesTouched, that.tablesTouched)
                && Objects.equals(updateType, that.updateType)
                && Objects.equals(wallTimeMs, that.wallTimeMs)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                clientSource,
                clientTraceTag,
                columnsAccessed,
                completedAt,
                cpuTimeMs,
                createdAt,
                dataDockId,
                errorCode,
                event,
                failureMessage,
                inputBytes,
                inputRows,
                outputBytes,
                outputRows,
                peakMemoryBytes,
                queryId,
                queryState,
                queryType,
                queuedTimeMs,
                sql,
                sqlFingerprint,
                sqlTruncated,
                tablesTouched,
                updateType,
                wallTimeMs,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "TrinoQueryCompletedLog{"
                + "clientSource="
                + clientSource
                + ", clientTraceTag="
                + clientTraceTag
                + ", columnsAccessed="
                + columnsAccessed
                + ", completedAt="
                + completedAt
                + ", cpuTimeMs="
                + cpuTimeMs
                + ", createdAt="
                + createdAt
                + ", dataDockId="
                + dataDockId
                + ", errorCode="
                + errorCode
                + ", event="
                + event
                + ", failureMessage="
                + failureMessage
                + ", inputBytes="
                + inputBytes
                + ", inputRows="
                + inputRows
                + ", outputBytes="
                + outputBytes
                + ", outputRows="
                + outputRows
                + ", peakMemoryBytes="
                + peakMemoryBytes
                + ", queryId="
                + queryId
                + ", queryState="
                + queryState
                + ", queryType="
                + queryType
                + ", queuedTimeMs="
                + queuedTimeMs
                + ", sql="
                + sql
                + ", sqlFingerprint="
                + sqlFingerprint
                + ", sqlTruncated="
                + sqlTruncated
                + ", tablesTouched="
                + tablesTouched
                + ", updateType="
                + updateType
                + ", wallTimeMs="
                + wallTimeMs
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link TrinoQueryCompletedLog}. */
    public static final class Builder {
        private JsonField<String> clientSource = JsonField.missing();
        private JsonField<String> clientTraceTag = JsonField.missing();
        private List<String> columnsAccessed;
        private OffsetDateTime completedAt;
        private JsonField<Long> cpuTimeMs = JsonField.missing();
        private OffsetDateTime createdAt;
        private UUID dataDockId;
        private JsonField<String> errorCode = JsonField.missing();
        private Map<String, Object> event;
        private JsonField<String> failureMessage = JsonField.missing();
        private JsonField<Long> inputBytes = JsonField.missing();
        private JsonField<Long> inputRows = JsonField.missing();
        private JsonField<Long> outputBytes = JsonField.missing();
        private JsonField<Long> outputRows = JsonField.missing();
        private JsonField<Long> peakMemoryBytes = JsonField.missing();
        private String queryId;
        private String queryState;
        private JsonField<String> queryType = JsonField.missing();
        private JsonField<Long> queuedTimeMs = JsonField.missing();
        private String sql;
        private String sqlFingerprint;
        private Boolean sqlTruncated;
        private List<String> tablesTouched;
        private JsonField<String> updateType = JsonField.missing();
        private JsonField<Long> wallTimeMs = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code client_source} property.
         *
         * @param clientSource the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder clientSource(String clientSource) {
            this.clientSource = JsonField.ofNullable(clientSource);
            return this;
        }

        /**
         * The <code>hf_trace:</code> tag the submitting Hyperfluid client put in the statement —
         * tinyQuery's history entry id, or Bifrost's access-event <code>query_id</code> — so the
         * audit trace joins back to that client's own record. Absent for any other client (<code>
         * trino-cli</code>, a JDBC driver, …).
         *
         * @param clientTraceTag the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder clientTraceTag(String clientTraceTag) {
            this.clientTraceTag = JsonField.ofNullable(clientTraceTag);
            return this;
        }

        /**
         * <code>catalog.schema.table.column</code>, from <code>metadata.tables[].columns[]</code>.
         *
         * @param columnsAccessed the value
         * @return this builder
         */
        public Builder columnsAccessed(List<String> columnsAccessed) {
            this.columnsAccessed = Utils.mutableList(columnsAccessed);
            return this;
        }

        /**
         * Adds an item to {@code columns_accessed}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addColumnsAccessedItem(String item) {
            if (this.columnsAccessed == null) {
                this.columnsAccessed = new ArrayList<>();
            }
            this.columnsAccessed.add(item);
            return this;
        }

        /**
         * The {@code completed_at} property.
         *
         * @param completedAt the value
         * @return this builder
         */
        public Builder completedAt(OffsetDateTime completedAt) {
            this.completedAt = completedAt;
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
         * The console DB data-dock id — resolved from the URL path by the handler, NEVER trusted
         * from the body (Trino has no notion of it).
         *
         * @param dataDockId the value
         * @return this builder
         */
        public Builder dataDockId(UUID dataDockId) {
            this.dataDockId = dataDockId;
            return this;
        }

        /**
         * The {@code error_code} property.
         *
         * @param errorCode the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder errorCode(String errorCode) {
            this.errorCode = JsonField.ofNullable(errorCode);
            return this;
        }

        /**
         * The Trino event, hygiene-stripped (huge plan/operator-summary/GC-stats fields removed,
         * warnings collapsed to <code>{code, message}</code>) but otherwise verbatim.
         *
         * @param event the value
         * @return this builder
         */
        public Builder event(Map<String, Object> event) {
            this.event = Utils.mutableMap(event);
            return this;
        }

        /**
         * Puts an entry in {@code event}.
         *
         * @param key the key
         * @param item the item
         * @return this builder
         */
        public Builder putEventItem(String key, Object item) {
            if (this.event == null) {
                this.event = new LinkedHashMap<>();
            }
            this.event.put(key, item);
            return this;
        }

        /**
         * The {@code failure_message} property.
         *
         * @param failureMessage the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder failureMessage(String failureMessage) {
            this.failureMessage = JsonField.ofNullable(failureMessage);
            return this;
        }

        /**
         * The {@code input_bytes} property.
         *
         * @param inputBytes the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder inputBytes(Long inputBytes) {
            this.inputBytes = JsonField.ofNullable(inputBytes);
            return this;
        }

        /**
         * The {@code input_rows} property.
         *
         * @param inputRows the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder inputRows(Long inputRows) {
            this.inputRows = JsonField.ofNullable(inputRows);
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
         * The {@code query_id} property.
         *
         * @param queryId the value
         * @return this builder
         */
        public Builder queryId(String queryId) {
            this.queryId = queryId;
            return this;
        }

        /**
         * <code>FINISHED</code> / <code>FAILED</code> (Trino's <code>QueryState</code> enum, passed
         * through verbatim).
         *
         * @param queryState the value
         * @return this builder
         */
        public Builder queryState(String queryState) {
            this.queryState = queryState;
            return this;
        }

        /**
         * Trino's <code>QueryType</code> (<code>SELECT</code>, <code>INSERT</code>, <code>
         * DATA_DEFINITION</code>, …) from <code>context.queryType</code>; absent on rows ingested
         * before it was distilled.
         *
         * @param queryType the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder queryType(String queryType) {
            this.queryType = JsonField.ofNullable(queryType);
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
         * Always present: <code>metadata.query</code> is mandatory (see [<code>
         * build_trino_query_completed_log</code>]), just possibly capped. The <code>
         * /* hf_trace:… *&#47;</code> comment Hyperfluid's own clients attach is peeled off into [
         * <code>Self::client_trace_tag</code>] first, so this is the statement as the caller wrote
         * it.
         *
         * @param sql the value
         * @return this builder
         */
        public Builder sql(String sql) {
            this.sql = sql;
            return this;
        }

        /**
         * [<code>hf_lib_query_engine::sql_fingerprint::sql_fingerprint_hash</code>] of the
         * tag-stripped statement: literals and whitespace collapsed, then hashed, so re-runs of one
         * dashboard query share a value to group on.
         *
         * @param sqlFingerprint the value
         * @return this builder
         */
        public Builder sqlFingerprint(String sqlFingerprint) {
            this.sqlFingerprint = sqlFingerprint;
            return this;
        }

        /**
         * The {@code sql_truncated} property.
         *
         * @param sqlTruncated the value
         * @return this builder
         */
        public Builder sqlTruncated(Boolean sqlTruncated) {
            this.sqlTruncated = sqlTruncated;
            return this;
        }

        /**
         * The {@code tables_touched} property.
         *
         * @param tablesTouched the value
         * @return this builder
         */
        public Builder tablesTouched(List<String> tablesTouched) {
            this.tablesTouched = Utils.mutableList(tablesTouched);
            return this;
        }

        /**
         * Adds an item to {@code tables_touched}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addTablesTouchedItem(String item) {
            if (this.tablesTouched == null) {
                this.tablesTouched = new ArrayList<>();
            }
            this.tablesTouched.add(item);
            return this;
        }

        /**
         * The {@code update_type} property.
         *
         * @param updateType the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder updateType(String updateType) {
            this.updateType = JsonField.ofNullable(updateType);
            return this;
        }

        /**
         * The {@code wall_time_ms} property.
         *
         * @param wallTimeMs the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder wallTimeMs(Long wallTimeMs) {
            this.wallTimeMs = JsonField.ofNullable(wallTimeMs);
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
         * The {@code TrinoQueryCompletedLog}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public TrinoQueryCompletedLog build() {
            Utils.checkRequired(columnsAccessed, "columns_accessed");
            Utils.checkRequired(completedAt, "completed_at");
            Utils.checkRequired(createdAt, "created_at");
            Utils.checkRequired(dataDockId, "data_dock_id");
            Utils.checkRequired(event, "event");
            Utils.checkRequired(queryId, "query_id");
            Utils.checkRequired(queryState, "query_state");
            Utils.checkRequired(sql, "sql");
            Utils.checkRequired(sqlFingerprint, "sql_fingerprint");
            Utils.checkRequired(sqlTruncated, "sql_truncated");
            Utils.checkRequired(tablesTouched, "tables_touched");
            return new TrinoQueryCompletedLog(this);
        }
    }

    /**
     * Parse {@code json} as {@code TrinoQueryCompletedLog}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static TrinoQueryCompletedLog fromJson(String json) {
        return Utils.parse(json, TrinoQueryCompletedLog.class);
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

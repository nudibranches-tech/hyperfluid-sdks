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
 * One row in the unified audit log; a query and an event share the same columns.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class AuditLogPageAuditEntryDataItem {
    @JsonProperty("action")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> action = JsonField.missing();

    @JsonProperty("actor_kind")
    private AuditActorKind actorKind;

    @JsonProperty("allow")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Boolean> allow = JsonField.missing();

    @JsonProperty("client_source")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> clientSource = JsonField.missing();

    @JsonProperty("client_trace_tag")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> clientTraceTag = JsonField.missing();

    @JsonProperty("columns_accessed")
    private List<String> columnsAccessed;

    @JsonProperty("completed_at")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> completedAt = JsonField.missing();

    @JsonProperty("cpu_time_ms")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> cpuTimeMs = JsonField.missing();

    @JsonProperty("data_dock_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> dataDockId = JsonField.missing();

    @JsonProperty("decision_count")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> decisionCount = JsonField.missing();

    @JsonProperty("error_code")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> errorCode = JsonField.missing();

    @JsonProperty("event")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<AuditLogEvent> event = JsonField.missing();

    @JsonProperty("event_type")
    private String eventType;

    @JsonProperty("failure_message")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> failureMessage = JsonField.missing();

    @JsonProperty("id")
    private String id;

    @JsonProperty("ingested_at")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> ingestedAt = JsonField.missing();

    @JsonProperty("input_bytes")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> inputBytes = JsonField.missing();

    @JsonProperty("input_rows")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> inputRows = JsonField.missing();

    @JsonProperty("kind")
    private AuditEntryKind kind;

    @JsonProperty("oauth_id")
    private String oauthId;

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

    @JsonProperty("platform_client_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> platformClientId = JsonField.missing();

    @JsonProperty("query_state")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> queryState = JsonField.missing();

    @JsonProperty("queued_time_ms")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> queuedTimeMs = JsonField.missing();

    @JsonProperty("resources")
    private List<String> resources;

    @JsonProperty("restricted")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Boolean> restricted = JsonField.missing();

    @JsonProperty("service_account_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> serviceAccountId = JsonField.missing();

    @JsonProperty("service_account_name")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> serviceAccountName = JsonField.missing();

    @JsonProperty("source")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> source = JsonField.missing();

    @JsonProperty("sql")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> sql = JsonField.missing();

    @JsonProperty("sql_truncated")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Boolean> sqlTruncated = JsonField.missing();

    @JsonProperty("timestamp")
    private OffsetDateTime timestamp;

    @JsonProperty("update_type")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> updateType = JsonField.missing();

    @JsonProperty("user_email")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> userEmail = JsonField.missing();

    @JsonProperty("user_name")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> userName = JsonField.missing();

    @JsonProperty("wall_time_ms")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> wallTimeMs = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private AuditLogPageAuditEntryDataItem() {}

    private AuditLogPageAuditEntryDataItem(Builder builder) {
        this.action = builder.action;
        this.actorKind = builder.actorKind;
        this.allow = builder.allow;
        this.clientSource = builder.clientSource;
        this.clientTraceTag = builder.clientTraceTag;
        this.columnsAccessed = Utils.copyList(builder.columnsAccessed);
        this.completedAt = builder.completedAt;
        this.cpuTimeMs = builder.cpuTimeMs;
        this.dataDockId = builder.dataDockId;
        this.decisionCount = builder.decisionCount;
        this.errorCode = builder.errorCode;
        this.event = builder.event;
        this.eventType = builder.eventType;
        this.failureMessage = builder.failureMessage;
        this.id = builder.id;
        this.ingestedAt = builder.ingestedAt;
        this.inputBytes = builder.inputBytes;
        this.inputRows = builder.inputRows;
        this.kind = builder.kind;
        this.oauthId = builder.oauthId;
        this.organizationId = builder.organizationId;
        this.outputBytes = builder.outputBytes;
        this.outputRows = builder.outputRows;
        this.peakMemoryBytes = builder.peakMemoryBytes;
        this.platformClientId = builder.platformClientId;
        this.queryState = builder.queryState;
        this.queuedTimeMs = builder.queuedTimeMs;
        this.resources = Utils.copyList(builder.resources);
        this.restricted = builder.restricted;
        this.serviceAccountId = builder.serviceAccountId;
        this.serviceAccountName = builder.serviceAccountName;
        this.source = builder.source;
        this.sql = builder.sql;
        this.sqlTruncated = builder.sqlTruncated;
        this.timestamp = builder.timestamp;
        this.updateType = builder.updateType;
        this.userEmail = builder.userEmail;
        this.userName = builder.userName;
        this.wallTimeMs = builder.wallTimeMs;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code AuditLogPageAuditEntryDataItem}.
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
        builder.action = action;
        builder.actorKind = actorKind;
        builder.allow = allow;
        builder.clientSource = clientSource;
        builder.clientTraceTag = clientTraceTag;
        builder.columnsAccessed = Utils.mutableList(columnsAccessed);
        builder.completedAt = completedAt;
        builder.cpuTimeMs = cpuTimeMs;
        builder.dataDockId = dataDockId;
        builder.decisionCount = decisionCount;
        builder.errorCode = errorCode;
        builder.event = event;
        builder.eventType = eventType;
        builder.failureMessage = failureMessage;
        builder.id = id;
        builder.ingestedAt = ingestedAt;
        builder.inputBytes = inputBytes;
        builder.inputRows = inputRows;
        builder.kind = kind;
        builder.oauthId = oauthId;
        builder.organizationId = organizationId;
        builder.outputBytes = outputBytes;
        builder.outputRows = outputRows;
        builder.peakMemoryBytes = peakMemoryBytes;
        builder.platformClientId = platformClientId;
        builder.queryState = queryState;
        builder.queuedTimeMs = queuedTimeMs;
        builder.resources = Utils.mutableList(resources);
        builder.restricted = restricted;
        builder.serviceAccountId = serviceAccountId;
        builder.serviceAccountName = serviceAccountName;
        builder.source = source;
        builder.sql = sql;
        builder.sqlTruncated = sqlTruncated;
        builder.timestamp = timestamp;
        builder.updateType = updateType;
        builder.userEmail = userEmail;
        builder.userName = userName;
        builder.wallTimeMs = wallTimeMs;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The OPA operation for an event (<code>GetObject</code>, …); <code>None</code> for a query
     * row.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> action() {
        return action.asOptional();
    }

    /**
     * The {@code actor_kind} property.
     *
     * @return the value, never null
     */
    public AuditActorKind actorKind() {
        return Utils.required(actorKind, "actor_kind");
    }

    /**
     * Overall verdict; <code>None</code> when no boolean decision contributed one (filter-only).
     *
     * @return the value, empty when unset or null
     */
    public Optional<Boolean> allow() {
        return allow.asOptional();
    }

    /**
     * <code>context.source</code> — the client that submitted the query (<code>trino-cli</code>,
     * <code>bifrost</code>, …).
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> clientSource() {
        return clientSource.asOptional();
    }

    /**
     * The submitting Hyperfluid client's own id for the statement (tinyQuery history id, Bifrost
     * access-event <code>query_id</code>); <code>None</code> for other clients.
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
     * @return the value, empty when unset or null
     */
    public Optional<OffsetDateTime> completedAt() {
        return completedAt.asOptional();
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
     * The {@code data_dock_id} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> dataDockId() {
        return dataDockId.asOptional();
    }

    /**
     * Number of OPA decisions compacted into a query row; <code>None</code> for events.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Long> decisionCount() {
        return decisionCount.asOptional();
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
     * The {@code event} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<AuditLogEvent> event() {
        return event.asOptional();
    }

    /**
     * The bronze <code>event_type</code> (<code>data_dock_opa_evaluation</code>, <code>
     * console_authz_decision</code>, …).
     *
     * @return the value, never null
     */
    public String eventType() {
        return Utils.required(eventType, "event_type");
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
     * <code>query_id</code> for a query, <code>record_id</code> for an event — the drill-down key.
     *
     * @return the value, never null
     */
    public String id() {
        return Utils.required(id, "id");
    }

    /**
     * When the platform received the (last) decision behind this row — the arrival-time twin of
     * <code>timestamp</code>, so a reader can tell a late-arriving row from a late-happening one.
     *
     * @return the value, empty when unset or null
     */
    public Optional<OffsetDateTime> ingestedAt() {
        return ingestedAt.asOptional();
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
     * The {@code kind} property.
     *
     * @return the value, never null
     */
    public AuditEntryKind kind() {
        return Utils.required(kind, "kind");
    }

    /**
     * The {@code oauth_id} property.
     *
     * @return the value, never null
     */
    public String oauthId() {
        return Utils.required(oauthId, "oauth_id");
    }

    /**
     * Always the row's real org, projected on every branch of the union — including on the
     * cross-org internal read, where it is what lets the cockpit label/filter the merged stream
     * client-side (the cockpit maps ids to names itself via its own org list, never the reverse).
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
     * Set only when <code>actor_kind</code> is <code>platform</code> — the provisioned client's
     * Keycloak <code>client_id</code> (<code>&lt;dock&gt;-bifrost-sa</code>, <code>
     * &lt;org&gt;-storage-sa</code>, …).
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> platformClientId() {
        return platformClientId.asOptional();
    }

    /**
     * <code>FINISHED</code> / <code>FAILED</code> (Trino's own <code>QueryState</code>, passed
     * through verbatim).
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> queryState() {
        return queryState.asOptional();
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
     * Tables touched (query) or the single resource id (event), best-effort.
     *
     * @return the value, never null
     */
    public List<String> resources() {
        return Utils.required(resources, "resources");
    }

    /**
     * The query ran but a row filter or column mask shaped the result. Query rows only.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Boolean> restricted() {
        return restricted.asOptional();
    }

    /**
     * Set only when <code>actor_kind</code> is <code>service_account</code> — the console <code>
     * service_accounts.id</code>, so the UI can link to the account.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> serviceAccountId() {
        return serviceAccountId.asOptional();
    }

    /**
     * The {@code service_account_name} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> serviceAccountName() {
        return serviceAccountName.asOptional();
    }

    /**
     * <code>trino</code> / <code>s3-gateway</code> / <code>console</code> — origin of the action.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> source() {
        return source.asOptional();
    }

    /**
     * The rest of this block is populated only once the Trino query-completion listener's event has
     * landed for this query (ADR-0040 roadmap item 4) — <code>None</code>/empty on a query row
     * until then, and always <code>None</code>/empty on an event row (the <code>access_events
     * </code> branch of the union projects NULLs).
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> sql() {
        return sql.asOptional();
    }

    /**
     * The {@code sql_truncated} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Boolean> sqlTruncated() {
        return sqlTruncated.asOptional();
    }

    /**
     * When the action happened (a query's start, an event's original timestamp).
     *
     * @return the value, never null
     */
    public OffsetDateTime timestamp() {
        return Utils.required(timestamp, "timestamp");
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
     * The {@code user_email} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> userEmail() {
        return userEmail.asOptional();
    }

    /**
     * The {@code user_name} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> userName() {
        return userName.asOptional();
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
        AuditLogPageAuditEntryDataItem that = (AuditLogPageAuditEntryDataItem) o;
        return Objects.equals(action, that.action)
                && Objects.equals(actorKind, that.actorKind)
                && Objects.equals(allow, that.allow)
                && Objects.equals(clientSource, that.clientSource)
                && Objects.equals(clientTraceTag, that.clientTraceTag)
                && Objects.equals(columnsAccessed, that.columnsAccessed)
                && Objects.equals(completedAt, that.completedAt)
                && Objects.equals(cpuTimeMs, that.cpuTimeMs)
                && Objects.equals(dataDockId, that.dataDockId)
                && Objects.equals(decisionCount, that.decisionCount)
                && Objects.equals(errorCode, that.errorCode)
                && Objects.equals(event, that.event)
                && Objects.equals(eventType, that.eventType)
                && Objects.equals(failureMessage, that.failureMessage)
                && Objects.equals(id, that.id)
                && Objects.equals(ingestedAt, that.ingestedAt)
                && Objects.equals(inputBytes, that.inputBytes)
                && Objects.equals(inputRows, that.inputRows)
                && Objects.equals(kind, that.kind)
                && Objects.equals(oauthId, that.oauthId)
                && Objects.equals(organizationId, that.organizationId)
                && Objects.equals(outputBytes, that.outputBytes)
                && Objects.equals(outputRows, that.outputRows)
                && Objects.equals(peakMemoryBytes, that.peakMemoryBytes)
                && Objects.equals(platformClientId, that.platformClientId)
                && Objects.equals(queryState, that.queryState)
                && Objects.equals(queuedTimeMs, that.queuedTimeMs)
                && Objects.equals(resources, that.resources)
                && Objects.equals(restricted, that.restricted)
                && Objects.equals(serviceAccountId, that.serviceAccountId)
                && Objects.equals(serviceAccountName, that.serviceAccountName)
                && Objects.equals(source, that.source)
                && Objects.equals(sql, that.sql)
                && Objects.equals(sqlTruncated, that.sqlTruncated)
                && Objects.equals(timestamp, that.timestamp)
                && Objects.equals(updateType, that.updateType)
                && Objects.equals(userEmail, that.userEmail)
                && Objects.equals(userName, that.userName)
                && Objects.equals(wallTimeMs, that.wallTimeMs)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                action,
                actorKind,
                allow,
                clientSource,
                clientTraceTag,
                columnsAccessed,
                completedAt,
                cpuTimeMs,
                dataDockId,
                decisionCount,
                errorCode,
                event,
                eventType,
                failureMessage,
                id,
                ingestedAt,
                inputBytes,
                inputRows,
                kind,
                oauthId,
                organizationId,
                outputBytes,
                outputRows,
                peakMemoryBytes,
                platformClientId,
                queryState,
                queuedTimeMs,
                resources,
                restricted,
                serviceAccountId,
                serviceAccountName,
                source,
                sql,
                sqlTruncated,
                timestamp,
                updateType,
                userEmail,
                userName,
                wallTimeMs,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "AuditLogPageAuditEntryDataItem{"
                + "action="
                + action
                + ", actorKind="
                + actorKind
                + ", allow="
                + allow
                + ", clientSource="
                + clientSource
                + ", clientTraceTag="
                + clientTraceTag
                + ", columnsAccessed="
                + columnsAccessed
                + ", completedAt="
                + completedAt
                + ", cpuTimeMs="
                + cpuTimeMs
                + ", dataDockId="
                + dataDockId
                + ", decisionCount="
                + decisionCount
                + ", errorCode="
                + errorCode
                + ", event="
                + event
                + ", eventType="
                + eventType
                + ", failureMessage="
                + failureMessage
                + ", id="
                + id
                + ", ingestedAt="
                + ingestedAt
                + ", inputBytes="
                + inputBytes
                + ", inputRows="
                + inputRows
                + ", kind="
                + kind
                + ", oauthId="
                + oauthId
                + ", organizationId="
                + organizationId
                + ", outputBytes="
                + outputBytes
                + ", outputRows="
                + outputRows
                + ", peakMemoryBytes="
                + peakMemoryBytes
                + ", platformClientId="
                + platformClientId
                + ", queryState="
                + queryState
                + ", queuedTimeMs="
                + queuedTimeMs
                + ", resources="
                + resources
                + ", restricted="
                + restricted
                + ", serviceAccountId="
                + serviceAccountId
                + ", serviceAccountName="
                + serviceAccountName
                + ", source="
                + source
                + ", sql="
                + sql
                + ", sqlTruncated="
                + sqlTruncated
                + ", timestamp="
                + timestamp
                + ", updateType="
                + updateType
                + ", userEmail="
                + userEmail
                + ", userName="
                + userName
                + ", wallTimeMs="
                + wallTimeMs
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link AuditLogPageAuditEntryDataItem}. */
    public static final class Builder {
        private JsonField<String> action = JsonField.missing();
        private AuditActorKind actorKind;
        private JsonField<Boolean> allow = JsonField.missing();
        private JsonField<String> clientSource = JsonField.missing();
        private JsonField<String> clientTraceTag = JsonField.missing();
        private List<String> columnsAccessed;
        private JsonField<OffsetDateTime> completedAt = JsonField.missing();
        private JsonField<Long> cpuTimeMs = JsonField.missing();
        private JsonField<String> dataDockId = JsonField.missing();
        private JsonField<Long> decisionCount = JsonField.missing();
        private JsonField<String> errorCode = JsonField.missing();
        private JsonField<AuditLogEvent> event = JsonField.missing();
        private String eventType;
        private JsonField<String> failureMessage = JsonField.missing();
        private String id;
        private JsonField<OffsetDateTime> ingestedAt = JsonField.missing();
        private JsonField<Long> inputBytes = JsonField.missing();
        private JsonField<Long> inputRows = JsonField.missing();
        private AuditEntryKind kind;
        private String oauthId;
        private UUID organizationId;
        private JsonField<Long> outputBytes = JsonField.missing();
        private JsonField<Long> outputRows = JsonField.missing();
        private JsonField<Long> peakMemoryBytes = JsonField.missing();
        private JsonField<String> platformClientId = JsonField.missing();
        private JsonField<String> queryState = JsonField.missing();
        private JsonField<Long> queuedTimeMs = JsonField.missing();
        private List<String> resources;
        private JsonField<Boolean> restricted = JsonField.missing();
        private JsonField<UUID> serviceAccountId = JsonField.missing();
        private JsonField<String> serviceAccountName = JsonField.missing();
        private JsonField<String> source = JsonField.missing();
        private JsonField<String> sql = JsonField.missing();
        private JsonField<Boolean> sqlTruncated = JsonField.missing();
        private OffsetDateTime timestamp;
        private JsonField<String> updateType = JsonField.missing();
        private JsonField<String> userEmail = JsonField.missing();
        private JsonField<String> userName = JsonField.missing();
        private JsonField<Long> wallTimeMs = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The OPA operation for an event (<code>GetObject</code>, …); <code>None</code> for a query
         * row.
         *
         * @param action the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder action(String action) {
            this.action = JsonField.ofNullable(action);
            return this;
        }

        /**
         * The {@code actor_kind} property.
         *
         * @param actorKind the value
         * @return this builder
         */
        public Builder actorKind(AuditActorKind actorKind) {
            this.actorKind = actorKind;
            return this;
        }

        /**
         * Overall verdict; <code>None</code> when no boolean decision contributed one
         * (filter-only).
         *
         * @param allow the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder allow(Boolean allow) {
            this.allow = JsonField.ofNullable(allow);
            return this;
        }

        /**
         * <code>context.source</code> — the client that submitted the query (<code>trino-cli</code>
         * , <code>bifrost</code>, …).
         *
         * @param clientSource the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder clientSource(String clientSource) {
            this.clientSource = JsonField.ofNullable(clientSource);
            return this;
        }

        /**
         * The submitting Hyperfluid client's own id for the statement (tinyQuery history id,
         * Bifrost access-event <code>query_id</code>); <code>None</code> for other clients.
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
         * @param completedAt the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder completedAt(OffsetDateTime completedAt) {
            this.completedAt = JsonField.ofNullable(completedAt);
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
         * The {@code data_dock_id} property.
         *
         * @param dataDockId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder dataDockId(String dataDockId) {
            this.dataDockId = JsonField.ofNullable(dataDockId);
            return this;
        }

        /**
         * Number of OPA decisions compacted into a query row; <code>None</code> for events.
         *
         * @param decisionCount the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder decisionCount(Long decisionCount) {
            this.decisionCount = JsonField.ofNullable(decisionCount);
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
         * The {@code event} property.
         *
         * @param event the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder event(AuditLogEvent event) {
            this.event = JsonField.ofNullable(event);
            return this;
        }

        /**
         * The bronze <code>event_type</code> (<code>data_dock_opa_evaluation</code>, <code>
         * console_authz_decision</code>, …).
         *
         * @param eventType the value
         * @return this builder
         */
        public Builder eventType(String eventType) {
            this.eventType = eventType;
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
         * <code>query_id</code> for a query, <code>record_id</code> for an event — the drill-down
         * key.
         *
         * @param id the value
         * @return this builder
         */
        public Builder id(String id) {
            this.id = id;
            return this;
        }

        /**
         * When the platform received the (last) decision behind this row — the arrival-time twin of
         * <code>timestamp</code>, so a reader can tell a late-arriving row from a late-happening
         * one.
         *
         * @param ingestedAt the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder ingestedAt(OffsetDateTime ingestedAt) {
            this.ingestedAt = JsonField.ofNullable(ingestedAt);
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
         * The {@code kind} property.
         *
         * @param kind the value
         * @return this builder
         */
        public Builder kind(AuditEntryKind kind) {
            this.kind = kind;
            return this;
        }

        /**
         * The {@code oauth_id} property.
         *
         * @param oauthId the value
         * @return this builder
         */
        public Builder oauthId(String oauthId) {
            this.oauthId = oauthId;
            return this;
        }

        /**
         * Always the row's real org, projected on every branch of the union — including on the
         * cross-org internal read, where it is what lets the cockpit label/filter the merged stream
         * client-side (the cockpit maps ids to names itself via its own org list, never the
         * reverse).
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
         * Set only when <code>actor_kind</code> is <code>platform</code> — the provisioned client's
         * Keycloak <code>client_id</code> (<code>&lt;dock&gt;-bifrost-sa</code>, <code>
         * &lt;org&gt;-storage-sa</code>, …).
         *
         * @param platformClientId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder platformClientId(String platformClientId) {
            this.platformClientId = JsonField.ofNullable(platformClientId);
            return this;
        }

        /**
         * <code>FINISHED</code> / <code>FAILED</code> (Trino's own <code>QueryState</code>, passed
         * through verbatim).
         *
         * @param queryState the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder queryState(String queryState) {
            this.queryState = JsonField.ofNullable(queryState);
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
         * Tables touched (query) or the single resource id (event), best-effort.
         *
         * @param resources the value
         * @return this builder
         */
        public Builder resources(List<String> resources) {
            this.resources = Utils.mutableList(resources);
            return this;
        }

        /**
         * Adds an item to {@code resources}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addResourcesItem(String item) {
            if (this.resources == null) {
                this.resources = new ArrayList<>();
            }
            this.resources.add(item);
            return this;
        }

        /**
         * The query ran but a row filter or column mask shaped the result. Query rows only.
         *
         * @param restricted the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder restricted(Boolean restricted) {
            this.restricted = JsonField.ofNullable(restricted);
            return this;
        }

        /**
         * Set only when <code>actor_kind</code> is <code>service_account</code> — the console
         * <code>service_accounts.id</code>, so the UI can link to the account.
         *
         * @param serviceAccountId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder serviceAccountId(UUID serviceAccountId) {
            this.serviceAccountId = JsonField.ofNullable(serviceAccountId);
            return this;
        }

        /**
         * The {@code service_account_name} property.
         *
         * @param serviceAccountName the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder serviceAccountName(String serviceAccountName) {
            this.serviceAccountName = JsonField.ofNullable(serviceAccountName);
            return this;
        }

        /**
         * <code>trino</code> / <code>s3-gateway</code> / <code>console</code> — origin of the
         * action.
         *
         * @param source the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder source(String source) {
            this.source = JsonField.ofNullable(source);
            return this;
        }

        /**
         * The rest of this block is populated only once the Trino query-completion listener's event
         * has landed for this query (ADR-0040 roadmap item 4) — <code>None</code>/empty on a query
         * row until then, and always <code>None</code>/empty on an event row (the <code>
         * access_events</code> branch of the union projects NULLs).
         *
         * @param sql the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder sql(String sql) {
            this.sql = JsonField.ofNullable(sql);
            return this;
        }

        /**
         * The {@code sql_truncated} property.
         *
         * @param sqlTruncated the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder sqlTruncated(Boolean sqlTruncated) {
            this.sqlTruncated = JsonField.ofNullable(sqlTruncated);
            return this;
        }

        /**
         * When the action happened (a query's start, an event's original timestamp).
         *
         * @param timestamp the value
         * @return this builder
         */
        public Builder timestamp(OffsetDateTime timestamp) {
            this.timestamp = timestamp;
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
         * The {@code user_email} property.
         *
         * @param userEmail the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder userEmail(String userEmail) {
            this.userEmail = JsonField.ofNullable(userEmail);
            return this;
        }

        /**
         * The {@code user_name} property.
         *
         * @param userName the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder userName(String userName) {
            this.userName = JsonField.ofNullable(userName);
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
         * The {@code AuditLogPageAuditEntryDataItem}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public AuditLogPageAuditEntryDataItem build() {
            Utils.checkRequired(actorKind, "actor_kind");
            Utils.checkRequired(columnsAccessed, "columns_accessed");
            Utils.checkRequired(eventType, "event_type");
            Utils.checkRequired(id, "id");
            Utils.checkRequired(kind, "kind");
            Utils.checkRequired(oauthId, "oauth_id");
            Utils.checkRequired(organizationId, "organization_id");
            Utils.checkRequired(resources, "resources");
            Utils.checkRequired(timestamp, "timestamp");
            return new AuditLogPageAuditEntryDataItem(this);
        }
    }

    /**
     * Parse {@code json} as {@code AuditLogPageAuditEntryDataItem}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static AuditLogPageAuditEntryDataItem fromJson(String json) {
        return Utils.parse(json, AuditLogPageAuditEntryDataItem.class);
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

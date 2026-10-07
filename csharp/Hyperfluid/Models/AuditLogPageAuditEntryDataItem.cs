// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// One row in the unified audit log; a query and an event share the same columns.
/// </summary>
public sealed partial record AuditLogPageAuditEntryDataItem
{
    /// <summary>
    /// The OPA operation for an event (<c>GetObject</c>, …); <c>None</c> for a query row.
    /// </summary>
    [JsonPropertyName("action")]
    public string? Action { get; init; }

    /// <summary>The <c>actor_kind</c> property.</summary>
    [JsonPropertyName("actor_kind")]
    public required AuditActorKind ActorKind { get; init; }

    /// <summary>
    /// Overall verdict; <c>None</c> when no boolean decision contributed one (filter-only).
    /// </summary>
    [JsonPropertyName("allow")]
    public bool? Allow { get; init; }

    /// <summary>
    /// <c>context.source</c> — the client that submitted the query (<c>trino-cli</c>, <c>bifrost</c>, …).
    /// </summary>
    [JsonPropertyName("client_source")]
    public string? ClientSource { get; init; }

    /// <summary>
    /// The submitting Hyperfluid client's own id for the statement (tinyQuery
    /// history id, Bifrost access-event <c>query_id</c>); <c>None</c> for other clients.
    /// </summary>
    [JsonPropertyName("client_trace_tag")]
    public string? ClientTraceTag { get; init; }

    /// <summary>
    /// <c>catalog.schema.table.column</c>, from <c>metadata.tables[].columns[]</c>.
    /// </summary>
    [JsonPropertyName("columns_accessed")]
    public required IReadOnlyList<string> ColumnsAccessed { get; init; }

    /// <summary>The <c>completed_at</c> property.</summary>
    [JsonPropertyName("completed_at")]
    public DateTimeOffset? CompletedAt { get; init; }

    /// <summary>The <c>cpu_time_ms</c> property.</summary>
    [JsonPropertyName("cpu_time_ms")]
    public long? CpuTimeMs { get; init; }

    /// <summary>The <c>data_dock_id</c> property.</summary>
    [JsonPropertyName("data_dock_id")]
    public string? DataDockId { get; init; }

    /// <summary>
    /// Number of OPA decisions compacted into a query row; <c>None</c> for events.
    /// </summary>
    [JsonPropertyName("decision_count")]
    public long? DecisionCount { get; init; }

    /// <summary>The <c>error_code</c> property.</summary>
    [JsonPropertyName("error_code")]
    public string? ErrorCode { get; init; }

    /// <summary>The <c>event</c> property.</summary>
    [JsonPropertyName("event")]
    public AuditLogEvent? Event { get; init; }

    /// <summary>
    /// The bronze <c>event_type</c> (<c>data_dock_opa_evaluation</c>, <c>console_authz_decision</c>, …).
    /// </summary>
    [JsonPropertyName("event_type")]
    public required string EventType { get; init; }

    /// <summary>The <c>failure_message</c> property.</summary>
    [JsonPropertyName("failure_message")]
    public string? FailureMessage { get; init; }

    /// <summary>
    /// <c>query_id</c> for a query, <c>record_id</c> for an event — the drill-down key.
    /// </summary>
    [JsonPropertyName("id")]
    public required string Id { get; init; }

    /// <summary>
    /// When the platform received the (last) decision behind this row — the arrival-time twin of
    /// <c>timestamp</c>, so a reader can tell a late-arriving row from a late-happening one.
    /// </summary>
    [JsonPropertyName("ingested_at")]
    public DateTimeOffset? IngestedAt { get; init; }

    /// <summary>The <c>input_bytes</c> property.</summary>
    [JsonPropertyName("input_bytes")]
    public long? InputBytes { get; init; }

    /// <summary>The <c>input_rows</c> property.</summary>
    [JsonPropertyName("input_rows")]
    public long? InputRows { get; init; }

    /// <summary>The <c>kind</c> property.</summary>
    [JsonPropertyName("kind")]
    public required AuditEntryKind Kind { get; init; }

    /// <summary>The <c>oauth_id</c> property.</summary>
    [JsonPropertyName("oauth_id")]
    public required string OauthId { get; init; }

    /// <summary>
    /// Always the row's real org, projected on every branch of the union — including on the
    /// cross-org internal read, where it is what lets the cockpit label/filter the merged stream
    /// client-side (the cockpit maps ids to names itself via its own org list, never the reverse).
    /// </summary>
    [JsonPropertyName("organization_id")]
    public required Guid OrganizationId { get; init; }

    /// <summary>The <c>output_bytes</c> property.</summary>
    [JsonPropertyName("output_bytes")]
    public long? OutputBytes { get; init; }

    /// <summary>The <c>output_rows</c> property.</summary>
    [JsonPropertyName("output_rows")]
    public long? OutputRows { get; init; }

    /// <summary>The <c>peak_memory_bytes</c> property.</summary>
    [JsonPropertyName("peak_memory_bytes")]
    public long? PeakMemoryBytes { get; init; }

    /// <summary>
    /// Set only when <c>actor_kind</c> is <c>platform</c> — the provisioned client's
    /// Keycloak <c>client_id</c> (<c>&lt;dock&gt;-bifrost-sa</c>, <c>&lt;org&gt;-storage-sa</c>, …).
    /// </summary>
    [JsonPropertyName("platform_client_id")]
    public string? PlatformClientId { get; init; }

    /// <summary>
    /// <c>FINISHED</c> / <c>FAILED</c> (Trino's own <c>QueryState</c>, passed through verbatim).
    /// </summary>
    [JsonPropertyName("query_state")]
    public string? QueryState { get; init; }

    /// <summary>The <c>queued_time_ms</c> property.</summary>
    [JsonPropertyName("queued_time_ms")]
    public long? QueuedTimeMs { get; init; }

    /// <summary>
    /// Tables touched (query) or the single resource id (event), best-effort.
    /// </summary>
    [JsonPropertyName("resources")]
    public required IReadOnlyList<string> Resources { get; init; }

    /// <summary>
    /// The query ran but a row filter or column mask shaped the result. Query rows only.
    /// </summary>
    [JsonPropertyName("restricted")]
    public bool? Restricted { get; init; }

    /// <summary>
    /// Set only when <c>actor_kind</c> is <c>service_account</c> — the console
    /// <c>service_accounts.id</c>, so the UI can link to the account.
    /// </summary>
    [JsonPropertyName("service_account_id")]
    public Guid? ServiceAccountId { get; init; }

    /// <summary>The <c>service_account_name</c> property.</summary>
    [JsonPropertyName("service_account_name")]
    public string? ServiceAccountName { get; init; }

    /// <summary>
    /// <c>trino</c> / <c>s3-gateway</c> / <c>console</c> — origin of the action.
    /// </summary>
    [JsonPropertyName("source")]
    public string? Source { get; init; }

    /// <summary>
    /// The rest of this block is populated only once the Trino query-completion
    /// listener's event has landed for this query (ADR-0040 roadmap item 4) —
    /// <c>None</c>/empty on a query row until then, and always <c>None</c>/empty on an
    /// event row (the <c>access_events</c> branch of the union projects NULLs).
    /// </summary>
    [JsonPropertyName("sql")]
    public string? Sql { get; init; }

    /// <summary>The <c>sql_truncated</c> property.</summary>
    [JsonPropertyName("sql_truncated")]
    public bool? SqlTruncated { get; init; }

    /// <summary>
    /// When the action happened (a query's start, an event's original timestamp).
    /// </summary>
    [JsonPropertyName("timestamp")]
    public required DateTimeOffset Timestamp { get; init; }

    /// <summary>The <c>update_type</c> property.</summary>
    [JsonPropertyName("update_type")]
    public string? UpdateType { get; init; }

    /// <summary>The <c>user_email</c> property.</summary>
    [JsonPropertyName("user_email")]
    public string? UserEmail { get; init; }

    /// <summary>The <c>user_name</c> property.</summary>
    [JsonPropertyName("user_name")]
    public string? UserName { get; init; }

    /// <summary>The <c>wall_time_ms</c> property.</summary>
    [JsonPropertyName("wall_time_ms")]
    public long? WallTimeMs { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(AuditLogPageAuditEntryDataItem? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Action, other.Action)
        && global::Hyperfluid.Equality.Equal(ActorKind, other.ActorKind)
        && global::Hyperfluid.Equality.Equal(Allow, other.Allow)
        && global::Hyperfluid.Equality.Equal(ClientSource, other.ClientSource)
        && global::Hyperfluid.Equality.Equal(ClientTraceTag, other.ClientTraceTag)
        && global::Hyperfluid.Equality.Equal(ColumnsAccessed, other.ColumnsAccessed)
        && global::Hyperfluid.Equality.Equal(CompletedAt, other.CompletedAt)
        && global::Hyperfluid.Equality.Equal(CpuTimeMs, other.CpuTimeMs)
        && global::Hyperfluid.Equality.Equal(DataDockId, other.DataDockId)
        && global::Hyperfluid.Equality.Equal(DecisionCount, other.DecisionCount)
        && global::Hyperfluid.Equality.Equal(ErrorCode, other.ErrorCode)
        && global::Hyperfluid.Equality.Equal(Event, other.Event)
        && global::Hyperfluid.Equality.Equal(EventType, other.EventType)
        && global::Hyperfluid.Equality.Equal(FailureMessage, other.FailureMessage)
        && global::Hyperfluid.Equality.Equal(Id, other.Id)
        && global::Hyperfluid.Equality.Equal(IngestedAt, other.IngestedAt)
        && global::Hyperfluid.Equality.Equal(InputBytes, other.InputBytes)
        && global::Hyperfluid.Equality.Equal(InputRows, other.InputRows)
        && global::Hyperfluid.Equality.Equal(Kind, other.Kind)
        && global::Hyperfluid.Equality.Equal(OauthId, other.OauthId)
        && global::Hyperfluid.Equality.Equal(OrganizationId, other.OrganizationId)
        && global::Hyperfluid.Equality.Equal(OutputBytes, other.OutputBytes)
        && global::Hyperfluid.Equality.Equal(OutputRows, other.OutputRows)
        && global::Hyperfluid.Equality.Equal(PeakMemoryBytes, other.PeakMemoryBytes)
        && global::Hyperfluid.Equality.Equal(PlatformClientId, other.PlatformClientId)
        && global::Hyperfluid.Equality.Equal(QueryState, other.QueryState)
        && global::Hyperfluid.Equality.Equal(QueuedTimeMs, other.QueuedTimeMs)
        && global::Hyperfluid.Equality.Equal(Resources, other.Resources)
        && global::Hyperfluid.Equality.Equal(Restricted, other.Restricted)
        && global::Hyperfluid.Equality.Equal(ServiceAccountId, other.ServiceAccountId)
        && global::Hyperfluid.Equality.Equal(ServiceAccountName, other.ServiceAccountName)
        && global::Hyperfluid.Equality.Equal(Source, other.Source)
        && global::Hyperfluid.Equality.Equal(Sql, other.Sql)
        && global::Hyperfluid.Equality.Equal(SqlTruncated, other.SqlTruncated)
        && global::Hyperfluid.Equality.Equal(Timestamp, other.Timestamp)
        && global::Hyperfluid.Equality.Equal(UpdateType, other.UpdateType)
        && global::Hyperfluid.Equality.Equal(UserEmail, other.UserEmail)
        && global::Hyperfluid.Equality.Equal(UserName, other.UserName)
        && global::Hyperfluid.Equality.Equal(WallTimeMs, other.WallTimeMs)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Action));
        hash.Add(global::Hyperfluid.Equality.Hash(ActorKind));
        hash.Add(global::Hyperfluid.Equality.Hash(Allow));
        hash.Add(global::Hyperfluid.Equality.Hash(ClientSource));
        hash.Add(global::Hyperfluid.Equality.Hash(ClientTraceTag));
        hash.Add(global::Hyperfluid.Equality.Hash(ColumnsAccessed));
        hash.Add(global::Hyperfluid.Equality.Hash(CompletedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(CpuTimeMs));
        hash.Add(global::Hyperfluid.Equality.Hash(DataDockId));
        hash.Add(global::Hyperfluid.Equality.Hash(DecisionCount));
        hash.Add(global::Hyperfluid.Equality.Hash(ErrorCode));
        hash.Add(global::Hyperfluid.Equality.Hash(Event));
        hash.Add(global::Hyperfluid.Equality.Hash(EventType));
        hash.Add(global::Hyperfluid.Equality.Hash(FailureMessage));
        hash.Add(global::Hyperfluid.Equality.Hash(Id));
        hash.Add(global::Hyperfluid.Equality.Hash(IngestedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(InputBytes));
        hash.Add(global::Hyperfluid.Equality.Hash(InputRows));
        hash.Add(global::Hyperfluid.Equality.Hash(Kind));
        hash.Add(global::Hyperfluid.Equality.Hash(OauthId));
        hash.Add(global::Hyperfluid.Equality.Hash(OrganizationId));
        hash.Add(global::Hyperfluid.Equality.Hash(OutputBytes));
        hash.Add(global::Hyperfluid.Equality.Hash(OutputRows));
        hash.Add(global::Hyperfluid.Equality.Hash(PeakMemoryBytes));
        hash.Add(global::Hyperfluid.Equality.Hash(PlatformClientId));
        hash.Add(global::Hyperfluid.Equality.Hash(QueryState));
        hash.Add(global::Hyperfluid.Equality.Hash(QueuedTimeMs));
        hash.Add(global::Hyperfluid.Equality.Hash(Resources));
        hash.Add(global::Hyperfluid.Equality.Hash(Restricted));
        hash.Add(global::Hyperfluid.Equality.Hash(ServiceAccountId));
        hash.Add(global::Hyperfluid.Equality.Hash(ServiceAccountName));
        hash.Add(global::Hyperfluid.Equality.Hash(Source));
        hash.Add(global::Hyperfluid.Equality.Hash(Sql));
        hash.Add(global::Hyperfluid.Equality.Hash(SqlTruncated));
        hash.Add(global::Hyperfluid.Equality.Hash(Timestamp));
        hash.Add(global::Hyperfluid.Equality.Hash(UpdateType));
        hash.Add(global::Hyperfluid.Equality.Hash(UserEmail));
        hash.Add(global::Hyperfluid.Equality.Hash(UserName));
        hash.Add(global::Hyperfluid.Equality.Hash(WallTimeMs));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

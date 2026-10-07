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
/// A query-completion event, distilled from Trino's <c>QueryCompletedEvent</c>.
/// </summary>
public sealed partial record TrinoQueryCompletedLog
{
    /// <summary>The <c>client_source</c> property.</summary>
    [JsonPropertyName("client_source")]
    public string? ClientSource { get; init; }

    /// <summary>
    /// The <c>hf_trace:</c> tag the submitting Hyperfluid client put in the
    /// statement — tinyQuery's history entry id, or Bifrost's access-event
    /// <c>query_id</c> — so the audit trace joins back to that client's own record.
    /// Absent for any other client (<c>trino-cli</c>, a JDBC driver, …).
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
    public required DateTimeOffset CompletedAt { get; init; }

    /// <summary>The <c>cpu_time_ms</c> property.</summary>
    [JsonPropertyName("cpu_time_ms")]
    public long? CpuTimeMs { get; init; }

    /// <summary>The <c>created_at</c> property.</summary>
    [JsonPropertyName("created_at")]
    public required DateTimeOffset CreatedAt { get; init; }

    /// <summary>
    /// The console DB data-dock id — resolved from the URL path by the
    /// handler, NEVER trusted from the body (Trino has no notion of it).
    /// </summary>
    [JsonPropertyName("data_dock_id")]
    public required Guid DataDockId { get; init; }

    /// <summary>The <c>error_code</c> property.</summary>
    [JsonPropertyName("error_code")]
    public string? ErrorCode { get; init; }

    /// <summary>
    /// The Trino event, hygiene-stripped (huge plan/operator-summary/GC-stats
    /// fields removed, warnings collapsed to <c>{code, message}</c>) but otherwise
    /// verbatim.
    /// </summary>
    [JsonPropertyName("event")]
    public required IReadOnlyDictionary<string, JsonNode> Event { get; init; }

    /// <summary>The <c>failure_message</c> property.</summary>
    [JsonPropertyName("failure_message")]
    public string? FailureMessage { get; init; }

    /// <summary>The <c>input_bytes</c> property.</summary>
    [JsonPropertyName("input_bytes")]
    public long? InputBytes { get; init; }

    /// <summary>The <c>input_rows</c> property.</summary>
    [JsonPropertyName("input_rows")]
    public long? InputRows { get; init; }

    /// <summary>The <c>output_bytes</c> property.</summary>
    [JsonPropertyName("output_bytes")]
    public long? OutputBytes { get; init; }

    /// <summary>The <c>output_rows</c> property.</summary>
    [JsonPropertyName("output_rows")]
    public long? OutputRows { get; init; }

    /// <summary>The <c>peak_memory_bytes</c> property.</summary>
    [JsonPropertyName("peak_memory_bytes")]
    public long? PeakMemoryBytes { get; init; }

    /// <summary>The <c>query_id</c> property.</summary>
    [JsonPropertyName("query_id")]
    public required string QueryId { get; init; }

    /// <summary>
    /// <c>FINISHED</c> / <c>FAILED</c> (Trino's <c>QueryState</c> enum, passed through verbatim).
    /// </summary>
    [JsonPropertyName("query_state")]
    public required string QueryState { get; init; }

    /// <summary>
    /// Trino's <c>QueryType</c> (<c>SELECT</c>, <c>INSERT</c>, <c>DATA_DEFINITION</c>, …) from
    /// <c>context.queryType</c>; absent on rows ingested before it was distilled.
    /// </summary>
    [JsonPropertyName("query_type")]
    public string? QueryType { get; init; }

    /// <summary>The <c>queued_time_ms</c> property.</summary>
    [JsonPropertyName("queued_time_ms")]
    public long? QueuedTimeMs { get; init; }

    /// <summary>
    /// Always present: <c>metadata.query</c> is mandatory (see
    /// [<c>build_trino_query_completed_log</c>]), just possibly capped. The
    /// <c>/* hf_trace:… */</c> comment Hyperfluid's own clients attach is peeled
    /// off into [<c>Self::client_trace_tag</c>] first, so this is the statement as
    /// the caller wrote it.
    /// </summary>
    [JsonPropertyName("sql")]
    public required string Sql { get; init; }

    /// <summary>
    /// [<c>hf_lib_query_engine::sql_fingerprint::sql_fingerprint_hash</c>] of the
    /// tag-stripped statement: literals and whitespace collapsed, then hashed,
    /// so re-runs of one dashboard query share a value to group on.
    /// </summary>
    [JsonPropertyName("sql_fingerprint")]
    public required string SqlFingerprint { get; init; }

    /// <summary>The <c>sql_truncated</c> property.</summary>
    [JsonPropertyName("sql_truncated")]
    public required bool SqlTruncated { get; init; }

    /// <summary>The <c>tables_touched</c> property.</summary>
    [JsonPropertyName("tables_touched")]
    public required IReadOnlyList<string> TablesTouched { get; init; }

    /// <summary>The <c>update_type</c> property.</summary>
    [JsonPropertyName("update_type")]
    public string? UpdateType { get; init; }

    /// <summary>The <c>wall_time_ms</c> property.</summary>
    [JsonPropertyName("wall_time_ms")]
    public long? WallTimeMs { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(TrinoQueryCompletedLog? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(ClientSource, other.ClientSource)
        && global::Hyperfluid.Equality.Equal(ClientTraceTag, other.ClientTraceTag)
        && global::Hyperfluid.Equality.Equal(ColumnsAccessed, other.ColumnsAccessed)
        && global::Hyperfluid.Equality.Equal(CompletedAt, other.CompletedAt)
        && global::Hyperfluid.Equality.Equal(CpuTimeMs, other.CpuTimeMs)
        && global::Hyperfluid.Equality.Equal(CreatedAt, other.CreatedAt)
        && global::Hyperfluid.Equality.Equal(DataDockId, other.DataDockId)
        && global::Hyperfluid.Equality.Equal(ErrorCode, other.ErrorCode)
        && global::Hyperfluid.Equality.Equal(Event, other.Event)
        && global::Hyperfluid.Equality.Equal(FailureMessage, other.FailureMessage)
        && global::Hyperfluid.Equality.Equal(InputBytes, other.InputBytes)
        && global::Hyperfluid.Equality.Equal(InputRows, other.InputRows)
        && global::Hyperfluid.Equality.Equal(OutputBytes, other.OutputBytes)
        && global::Hyperfluid.Equality.Equal(OutputRows, other.OutputRows)
        && global::Hyperfluid.Equality.Equal(PeakMemoryBytes, other.PeakMemoryBytes)
        && global::Hyperfluid.Equality.Equal(QueryId, other.QueryId)
        && global::Hyperfluid.Equality.Equal(QueryState, other.QueryState)
        && global::Hyperfluid.Equality.Equal(QueryType, other.QueryType)
        && global::Hyperfluid.Equality.Equal(QueuedTimeMs, other.QueuedTimeMs)
        && global::Hyperfluid.Equality.Equal(Sql, other.Sql)
        && global::Hyperfluid.Equality.Equal(SqlFingerprint, other.SqlFingerprint)
        && global::Hyperfluid.Equality.Equal(SqlTruncated, other.SqlTruncated)
        && global::Hyperfluid.Equality.Equal(TablesTouched, other.TablesTouched)
        && global::Hyperfluid.Equality.Equal(UpdateType, other.UpdateType)
        && global::Hyperfluid.Equality.Equal(WallTimeMs, other.WallTimeMs)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(ClientSource));
        hash.Add(global::Hyperfluid.Equality.Hash(ClientTraceTag));
        hash.Add(global::Hyperfluid.Equality.Hash(ColumnsAccessed));
        hash.Add(global::Hyperfluid.Equality.Hash(CompletedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(CpuTimeMs));
        hash.Add(global::Hyperfluid.Equality.Hash(CreatedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(DataDockId));
        hash.Add(global::Hyperfluid.Equality.Hash(ErrorCode));
        hash.Add(global::Hyperfluid.Equality.Hash(Event));
        hash.Add(global::Hyperfluid.Equality.Hash(FailureMessage));
        hash.Add(global::Hyperfluid.Equality.Hash(InputBytes));
        hash.Add(global::Hyperfluid.Equality.Hash(InputRows));
        hash.Add(global::Hyperfluid.Equality.Hash(OutputBytes));
        hash.Add(global::Hyperfluid.Equality.Hash(OutputRows));
        hash.Add(global::Hyperfluid.Equality.Hash(PeakMemoryBytes));
        hash.Add(global::Hyperfluid.Equality.Hash(QueryId));
        hash.Add(global::Hyperfluid.Equality.Hash(QueryState));
        hash.Add(global::Hyperfluid.Equality.Hash(QueryType));
        hash.Add(global::Hyperfluid.Equality.Hash(QueuedTimeMs));
        hash.Add(global::Hyperfluid.Equality.Hash(Sql));
        hash.Add(global::Hyperfluid.Equality.Hash(SqlFingerprint));
        hash.Add(global::Hyperfluid.Equality.Hash(SqlTruncated));
        hash.Add(global::Hyperfluid.Equality.Hash(TablesTouched));
        hash.Add(global::Hyperfluid.Equality.Hash(UpdateType));
        hash.Add(global::Hyperfluid.Equality.Hash(WallTimeMs));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

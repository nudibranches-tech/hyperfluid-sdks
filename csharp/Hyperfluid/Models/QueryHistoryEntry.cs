// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>QueryHistoryEntry</c> object.</summary>
public sealed partial record QueryHistoryEntry
{
    /// <summary>The <c>analysis_time_ms</c> property.</summary>
    [JsonPropertyName("analysis_time_ms")]
    public long? AnalysisTimeMs { get; init; }

    /// <summary>The <c>bytes_scanned</c> property.</summary>
    [JsonPropertyName("bytes_scanned")]
    public long? BytesScanned { get; init; }

    /// <summary>The <c>cpu_time_ms</c> property.</summary>
    [JsonPropertyName("cpu_time_ms")]
    public long? CpuTimeMs { get; init; }

    /// <summary>The <c>created_at</c> property.</summary>
    [JsonPropertyName("created_at")]
    public required DateTimeOffset CreatedAt { get; init; }

    /// <summary>The <c>data_dock_id</c> property.</summary>
    [JsonPropertyName("data_dock_id")]
    public required Guid DataDockId { get; init; }

    /// <summary>The <c>error_message</c> property.</summary>
    [JsonPropertyName("error_message")]
    public string? ErrorMessage { get; init; }

    /// <summary>
    /// The service account whose token actually executed this run, and which
    /// Trino/OPA therefore authorized it as.
    /// </summary>
    /// <remarks>
    /// Distinct from <c>user_id</c>, which is who the run is attributed to. For an
    /// interactive run they are the same person and this is <c>None</c>. For a
    /// scheduled run they differ by design (see ADR-0041): the query belongs
    /// to its author, but it reads the data as the account assigned to it.
    /// Recorded per run rather than derived from the schedule, because a
    /// schedule's account can be reassigned and the audit question is about
    /// the identity that held the token at run time.
    /// </remarks>
    [JsonPropertyName("executed_as_service_account_id")]
    public Guid? ExecutedAsServiceAccountId { get; init; }

    /// <summary>The <c>execution_time_ms</c> property.</summary>
    [JsonPropertyName("execution_time_ms")]
    public long? ExecutionTimeMs { get; init; }

    /// <summary>The <c>id</c> property.</summary>
    [JsonPropertyName("id")]
    public required Guid Id { get; init; }

    /// <summary>The <c>organization_id</c> property.</summary>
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

    /// <summary>The <c>physical_input_bytes</c> property.</summary>
    [JsonPropertyName("physical_input_bytes")]
    public long? PhysicalInputBytes { get; init; }

    /// <summary>The <c>physical_input_rows</c> property.</summary>
    [JsonPropertyName("physical_input_rows")]
    public long? PhysicalInputRows { get; init; }

    /// <summary>The <c>planning_time_ms</c> property.</summary>
    [JsonPropertyName("planning_time_ms")]
    public long? PlanningTimeMs { get; init; }

    /// <summary>The <c>queued_time_ms</c> property.</summary>
    [JsonPropertyName("queued_time_ms")]
    public long? QueuedTimeMs { get; init; }

    /// <summary>
    /// The run's actual output — <c>{columns, rows, total_rows, truncated}</c> —
    /// populated only for scheduled runs (<c>scheduled_query_id.is_some()</c>),
    /// capped to <c>MAX_STORED_RESULT_ROWS</c>. <c>None</c> on every row returned by
    /// <c>list()</c> (kept out of that query to stay light for the interactive
    /// History tab); only a single-entry fetch selects it.
    /// </summary>
    [JsonPropertyName("result_data")]
    public JsonNode? ResultData { get; init; }

    /// <summary>The <c>rows_returned</c> property.</summary>
    [JsonPropertyName("rows_returned")]
    public long? RowsReturned { get; init; }

    /// <summary>The <c>saved_query_id</c> property.</summary>
    [JsonPropertyName("saved_query_id")]
    public Guid? SavedQueryId { get; init; }

    /// <summary>
    /// Set when a scheduler triggered this run, to the id of the saved query
    /// whose <c>schedule</c> came due — <c>saved_query_id</c> alone cannot tell a
    /// scheduled run from a user clicking Run on the same saved query.
    /// </summary>
    /// <remarks>
    /// Reserved by the original SQL Runner design (PRD-001), which modelled a
    /// scheduled query as its own entity. A schedule is a property of a saved
    /// query instead, so this now points at that saved query rather than at a
    /// separate row. Populated whenever a run is schedule-triggered — the
    /// cron poller or an on-demand <c>run_saved_query</c> call — and <c>None</c> for
    /// ordinary interactive runs.
    /// </remarks>
    [JsonPropertyName("scheduled_query_id")]
    public Guid? ScheduledQueryId { get; init; }

    /// <summary>The <c>sql_text</c> property.</summary>
    [JsonPropertyName("sql_text")]
    public required string SqlText { get; init; }

    /// <summary>The <c>statement_type</c> property.</summary>
    [JsonPropertyName("statement_type")]
    public string? StatementType { get; init; }

    /// <summary>The <c>status</c> property.</summary>
    [JsonPropertyName("status")]
    public required string Status { get; init; }

    /// <summary>The <c>trino_query_id</c> property.</summary>
    [JsonPropertyName("trino_query_id")]
    public string? TrinoQueryId { get; init; }

    /// <summary>The <c>user_id</c> property.</summary>
    [JsonPropertyName("user_id")]
    public required Guid UserId { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(QueryHistoryEntry? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(AnalysisTimeMs, other.AnalysisTimeMs)
        && global::Hyperfluid.Equality.Equal(BytesScanned, other.BytesScanned)
        && global::Hyperfluid.Equality.Equal(CpuTimeMs, other.CpuTimeMs)
        && global::Hyperfluid.Equality.Equal(CreatedAt, other.CreatedAt)
        && global::Hyperfluid.Equality.Equal(DataDockId, other.DataDockId)
        && global::Hyperfluid.Equality.Equal(ErrorMessage, other.ErrorMessage)
        && global::Hyperfluid.Equality.Equal(ExecutedAsServiceAccountId, other.ExecutedAsServiceAccountId)
        && global::Hyperfluid.Equality.Equal(ExecutionTimeMs, other.ExecutionTimeMs)
        && global::Hyperfluid.Equality.Equal(Id, other.Id)
        && global::Hyperfluid.Equality.Equal(OrganizationId, other.OrganizationId)
        && global::Hyperfluid.Equality.Equal(OutputBytes, other.OutputBytes)
        && global::Hyperfluid.Equality.Equal(OutputRows, other.OutputRows)
        && global::Hyperfluid.Equality.Equal(PeakMemoryBytes, other.PeakMemoryBytes)
        && global::Hyperfluid.Equality.Equal(PhysicalInputBytes, other.PhysicalInputBytes)
        && global::Hyperfluid.Equality.Equal(PhysicalInputRows, other.PhysicalInputRows)
        && global::Hyperfluid.Equality.Equal(PlanningTimeMs, other.PlanningTimeMs)
        && global::Hyperfluid.Equality.Equal(QueuedTimeMs, other.QueuedTimeMs)
        && global::Hyperfluid.Equality.Equal(ResultData, other.ResultData)
        && global::Hyperfluid.Equality.Equal(RowsReturned, other.RowsReturned)
        && global::Hyperfluid.Equality.Equal(SavedQueryId, other.SavedQueryId)
        && global::Hyperfluid.Equality.Equal(ScheduledQueryId, other.ScheduledQueryId)
        && global::Hyperfluid.Equality.Equal(SqlText, other.SqlText)
        && global::Hyperfluid.Equality.Equal(StatementType, other.StatementType)
        && global::Hyperfluid.Equality.Equal(Status, other.Status)
        && global::Hyperfluid.Equality.Equal(TrinoQueryId, other.TrinoQueryId)
        && global::Hyperfluid.Equality.Equal(UserId, other.UserId)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(AnalysisTimeMs));
        hash.Add(global::Hyperfluid.Equality.Hash(BytesScanned));
        hash.Add(global::Hyperfluid.Equality.Hash(CpuTimeMs));
        hash.Add(global::Hyperfluid.Equality.Hash(CreatedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(DataDockId));
        hash.Add(global::Hyperfluid.Equality.Hash(ErrorMessage));
        hash.Add(global::Hyperfluid.Equality.Hash(ExecutedAsServiceAccountId));
        hash.Add(global::Hyperfluid.Equality.Hash(ExecutionTimeMs));
        hash.Add(global::Hyperfluid.Equality.Hash(Id));
        hash.Add(global::Hyperfluid.Equality.Hash(OrganizationId));
        hash.Add(global::Hyperfluid.Equality.Hash(OutputBytes));
        hash.Add(global::Hyperfluid.Equality.Hash(OutputRows));
        hash.Add(global::Hyperfluid.Equality.Hash(PeakMemoryBytes));
        hash.Add(global::Hyperfluid.Equality.Hash(PhysicalInputBytes));
        hash.Add(global::Hyperfluid.Equality.Hash(PhysicalInputRows));
        hash.Add(global::Hyperfluid.Equality.Hash(PlanningTimeMs));
        hash.Add(global::Hyperfluid.Equality.Hash(QueuedTimeMs));
        hash.Add(global::Hyperfluid.Equality.Hash(ResultData));
        hash.Add(global::Hyperfluid.Equality.Hash(RowsReturned));
        hash.Add(global::Hyperfluid.Equality.Hash(SavedQueryId));
        hash.Add(global::Hyperfluid.Equality.Hash(ScheduledQueryId));
        hash.Add(global::Hyperfluid.Equality.Hash(SqlText));
        hash.Add(global::Hyperfluid.Equality.Hash(StatementType));
        hash.Add(global::Hyperfluid.Equality.Hash(Status));
        hash.Add(global::Hyperfluid.Equality.Hash(TrinoQueryId));
        hash.Add(global::Hyperfluid.Equality.Hash(UserId));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

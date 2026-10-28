// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>IcebergOptimizeRun</c> object.</summary>
public sealed partial record IcebergOptimizeRun
{
    /// <summary>The <c>completed_at</c> property.</summary>
    [JsonPropertyName("completed_at")]
    public DateTimeOffset? CompletedAt { get; init; }

    /// <summary>The <c>created_at</c> property.</summary>
    [JsonPropertyName("created_at")]
    public required DateTimeOffset CreatedAt { get; init; }

    /// <summary>
    /// Wall-clock duration measured by the runner.
    /// </summary>
    [JsonPropertyName("duration_ms")]
    public long? DurationMs { get; init; }

    /// <summary>
    /// Errors the runner reported. Always <c>null</c> in the history list; read the
    /// run itself (<c>GET …/optimize/runs/{run_id}</c>) for it.
    /// </summary>
    [JsonPropertyName("error_details")]
    public JsonNode? ErrorDetails { get; init; }

    /// <summary>
    /// Set when the terminal status did not come from the runner itself (today:
    /// the stuck-run reaper).
    /// </summary>
    [JsonPropertyName("finished_reason")]
    public string? FinishedReason { get; init; }

    /// <summary>The <c>id</c> property.</summary>
    [JsonPropertyName("id")]
    public required Guid Id { get; init; }

    /// <summary>The <c>job_name</c> property.</summary>
    [JsonPropertyName("job_name")]
    public string? JobName { get; init; }

    /// <summary>
    /// Raw log lines the runner reported, newest last. The pod's full output
    /// lives in the log store and is read through the run's <c>/logs</c> route;
    /// this is the summary the runner chose to persist. Always <c>null</c> in the
    /// history list; read the run itself for it.
    /// </summary>
    [JsonPropertyName("log_output")]
    public string? LogOutput { get; init; }

    /// <summary>
    /// Run-level outcome totals — see [<c>OptimizeRunMetrics</c>].
    /// </summary>
    [JsonPropertyName("metrics")]
    public JsonNode? Metrics { get; init; }

    /// <summary>The <c>namespace</c> property.</summary>
    [JsonPropertyName("namespace")]
    public string? Namespace { get; init; }

    /// <summary>The <c>optimize_config_id</c> property.</summary>
    [JsonPropertyName("optimize_config_id")]
    public required Guid OptimizeConfigId { get; init; }

    /// <summary>
    /// Pod that executed the run, as it reported itself. Scopes the log query;
    /// <c>None</c> means the run never got far enough to register.
    /// </summary>
    [JsonPropertyName("pod_name")]
    public string? PodName { get; init; }

    /// <summary>The <c>started_at</c> property.</summary>
    [JsonPropertyName("started_at")]
    public required DateTimeOffset StartedAt { get; init; }

    /// <summary>The <c>status</c> property.</summary>
    [JsonPropertyName("status")]
    public required string Status { get; init; }

    /// <summary>
    /// Per-table results — see [<c>OptimizeTableResult</c>]. Always <c>null</c> in the
    /// history list; read the run itself for it.
    /// </summary>
    [JsonPropertyName("table_results")]
    public JsonNode? TableResults { get; init; }

    /// <summary>The <c>tables_failed</c> property.</summary>
    [JsonPropertyName("tables_failed")]
    public int? TablesFailed { get; init; }

    /// <summary>The <c>tables_processed</c> property.</summary>
    [JsonPropertyName("tables_processed")]
    public int? TablesProcessed { get; init; }

    /// <summary>The <c>tables_succeeded</c> property.</summary>
    [JsonPropertyName("tables_succeeded")]
    public int? TablesSucceeded { get; init; }

    /// <summary>
    /// <c>scheduled</c> or <c>manual</c>.
    /// </summary>
    [JsonPropertyName("trigger_source")]
    public required string TriggerSource { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(IcebergOptimizeRun? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(CompletedAt, other.CompletedAt)
        && global::Hyperfluid.Equality.Equal(CreatedAt, other.CreatedAt)
        && global::Hyperfluid.Equality.Equal(DurationMs, other.DurationMs)
        && global::Hyperfluid.Equality.Equal(ErrorDetails, other.ErrorDetails)
        && global::Hyperfluid.Equality.Equal(FinishedReason, other.FinishedReason)
        && global::Hyperfluid.Equality.Equal(Id, other.Id)
        && global::Hyperfluid.Equality.Equal(JobName, other.JobName)
        && global::Hyperfluid.Equality.Equal(LogOutput, other.LogOutput)
        && global::Hyperfluid.Equality.Equal(Metrics, other.Metrics)
        && global::Hyperfluid.Equality.Equal(Namespace, other.Namespace)
        && global::Hyperfluid.Equality.Equal(OptimizeConfigId, other.OptimizeConfigId)
        && global::Hyperfluid.Equality.Equal(PodName, other.PodName)
        && global::Hyperfluid.Equality.Equal(StartedAt, other.StartedAt)
        && global::Hyperfluid.Equality.Equal(Status, other.Status)
        && global::Hyperfluid.Equality.Equal(TableResults, other.TableResults)
        && global::Hyperfluid.Equality.Equal(TablesFailed, other.TablesFailed)
        && global::Hyperfluid.Equality.Equal(TablesProcessed, other.TablesProcessed)
        && global::Hyperfluid.Equality.Equal(TablesSucceeded, other.TablesSucceeded)
        && global::Hyperfluid.Equality.Equal(TriggerSource, other.TriggerSource)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(CompletedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(CreatedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(DurationMs));
        hash.Add(global::Hyperfluid.Equality.Hash(ErrorDetails));
        hash.Add(global::Hyperfluid.Equality.Hash(FinishedReason));
        hash.Add(global::Hyperfluid.Equality.Hash(Id));
        hash.Add(global::Hyperfluid.Equality.Hash(JobName));
        hash.Add(global::Hyperfluid.Equality.Hash(LogOutput));
        hash.Add(global::Hyperfluid.Equality.Hash(Metrics));
        hash.Add(global::Hyperfluid.Equality.Hash(Namespace));
        hash.Add(global::Hyperfluid.Equality.Hash(OptimizeConfigId));
        hash.Add(global::Hyperfluid.Equality.Hash(PodName));
        hash.Add(global::Hyperfluid.Equality.Hash(StartedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(Status));
        hash.Add(global::Hyperfluid.Equality.Hash(TableResults));
        hash.Add(global::Hyperfluid.Equality.Hash(TablesFailed));
        hash.Add(global::Hyperfluid.Equality.Hash(TablesProcessed));
        hash.Add(global::Hyperfluid.Equality.Hash(TablesSucceeded));
        hash.Add(global::Hyperfluid.Equality.Hash(TriggerSource));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

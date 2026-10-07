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
/// Rolling outcome of a catalog's maintenance, over the summary window.
/// </summary>
/// <remarks>
/// Everything here is derived from runs the console recorded, not from the
/// metrics store: the runner is a batch pod that is gone by the time anyone
/// looks, so its outcome numbers are reported to us and kept, rather than
/// scraped.
/// </remarks>
public sealed partial record IcebergOptimizeSummary
{
    /// <summary>
    /// Median-free on purpose: the average is what a capacity conversation
    /// uses, and a single run's outlier is visible in the history right below.
    /// </summary>
    [JsonPropertyName("avg_duration_ms")]
    public long? AvgDurationMs { get; init; }

    /// <summary>
    /// Storage the window's runs handed back, i.e. sum of <c>bytes_before -
    /// bytes_after</c> over runs where both were measured. Can be negative:
    /// compaction rewrites files and a run can legitimately end up larger.
    /// </summary>
    [JsonPropertyName("bytes_reclaimed")]
    public required long BytesReclaimed { get; init; }

    /// <summary>
    /// Files merged away, same basis as <c>bytes_reclaimed</c>.
    /// </summary>
    [JsonPropertyName("files_removed")]
    public required long FilesRemoved { get; init; }

    /// <summary>The <c>last_run_at</c> property.</summary>
    [JsonPropertyName("last_run_at")]
    public DateTimeOffset? LastRunAt { get; init; }

    /// <summary>The <c>last_run_status</c> property.</summary>
    [JsonPropertyName("last_run_status")]
    public string? LastRunStatus { get; init; }

    /// <summary>The <c>last_success_at</c> property.</summary>
    [JsonPropertyName("last_success_at")]
    public DateTimeOffset? LastSuccessAt { get; init; }

    /// <summary>The <c>runs_failed</c> property.</summary>
    [JsonPropertyName("runs_failed")]
    public required long RunsFailed { get; init; }

    /// <summary>
    /// Runs still in flight (or never terminated) at read time.
    /// </summary>
    [JsonPropertyName("runs_running")]
    public required long RunsRunning { get; init; }

    /// <summary>The <c>runs_succeeded</c> property.</summary>
    [JsonPropertyName("runs_succeeded")]
    public required long RunsSucceeded { get; init; }

    /// <summary>The <c>runs_total</c> property.</summary>
    [JsonPropertyName("runs_total")]
    public required long RunsTotal { get; init; }

    /// <summary>The <c>snapshots_expired</c> property.</summary>
    [JsonPropertyName("snapshots_expired")]
    public required long SnapshotsExpired { get; init; }

    /// <summary>The <c>tables_last_run</c> property.</summary>
    [JsonPropertyName("tables_last_run")]
    public int? TablesLastRun { get; init; }

    /// <summary>
    /// Length of the window these totals cover.
    /// </summary>
    [JsonPropertyName("window_days")]
    public required int WindowDays { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(IcebergOptimizeSummary? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(AvgDurationMs, other.AvgDurationMs)
        && global::Hyperfluid.Equality.Equal(BytesReclaimed, other.BytesReclaimed)
        && global::Hyperfluid.Equality.Equal(FilesRemoved, other.FilesRemoved)
        && global::Hyperfluid.Equality.Equal(LastRunAt, other.LastRunAt)
        && global::Hyperfluid.Equality.Equal(LastRunStatus, other.LastRunStatus)
        && global::Hyperfluid.Equality.Equal(LastSuccessAt, other.LastSuccessAt)
        && global::Hyperfluid.Equality.Equal(RunsFailed, other.RunsFailed)
        && global::Hyperfluid.Equality.Equal(RunsRunning, other.RunsRunning)
        && global::Hyperfluid.Equality.Equal(RunsSucceeded, other.RunsSucceeded)
        && global::Hyperfluid.Equality.Equal(RunsTotal, other.RunsTotal)
        && global::Hyperfluid.Equality.Equal(SnapshotsExpired, other.SnapshotsExpired)
        && global::Hyperfluid.Equality.Equal(TablesLastRun, other.TablesLastRun)
        && global::Hyperfluid.Equality.Equal(WindowDays, other.WindowDays)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(AvgDurationMs));
        hash.Add(global::Hyperfluid.Equality.Hash(BytesReclaimed));
        hash.Add(global::Hyperfluid.Equality.Hash(FilesRemoved));
        hash.Add(global::Hyperfluid.Equality.Hash(LastRunAt));
        hash.Add(global::Hyperfluid.Equality.Hash(LastRunStatus));
        hash.Add(global::Hyperfluid.Equality.Hash(LastSuccessAt));
        hash.Add(global::Hyperfluid.Equality.Hash(RunsFailed));
        hash.Add(global::Hyperfluid.Equality.Hash(RunsRunning));
        hash.Add(global::Hyperfluid.Equality.Hash(RunsSucceeded));
        hash.Add(global::Hyperfluid.Equality.Hash(RunsTotal));
        hash.Add(global::Hyperfluid.Equality.Hash(SnapshotsExpired));
        hash.Add(global::Hyperfluid.Equality.Hash(TablesLastRun));
        hash.Add(global::Hyperfluid.Equality.Hash(WindowDays));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

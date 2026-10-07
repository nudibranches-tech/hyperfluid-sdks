// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>IcebergOptimizeConfig</c> object.</summary>
public sealed partial record IcebergOptimizeConfig
{
    /// <summary>The <c>analyze_statistics_enabled</c> property.</summary>
    [JsonPropertyName("analyze_statistics_enabled")]
    public required bool AnalyzeStatisticsEnabled { get; init; }

    /// <summary>The <c>compact_files_enabled</c> property.</summary>
    [JsonPropertyName("compact_files_enabled")]
    public required bool CompactFilesEnabled { get; init; }

    /// <summary>The <c>compact_files_size_threshold</c> property.</summary>
    [JsonPropertyName("compact_files_size_threshold")]
    public string? CompactFilesSizeThreshold { get; init; }

    /// <summary>The <c>created_at</c> property.</summary>
    [JsonPropertyName("created_at")]
    public required DateTimeOffset CreatedAt { get; init; }

    /// <summary>The <c>data_container_id</c> property.</summary>
    [JsonPropertyName("data_container_id")]
    public required Guid DataContainerId { get; init; }

    /// <summary>
    /// Glob patterns excluded after <c>include_patterns</c> has been applied.
    /// </summary>
    [JsonPropertyName("exclude_patterns")]
    public required IReadOnlyList<string> ExcludePatterns { get; init; }

    /// <summary>The <c>expire_snapshots_enabled</c> property.</summary>
    [JsonPropertyName("expire_snapshots_enabled")]
    public required bool ExpireSnapshotsEnabled { get; init; }

    /// <summary>The <c>expire_snapshots_retention</c> property.</summary>
    [JsonPropertyName("expire_snapshots_retention")]
    public string? ExpireSnapshotsRetention { get; init; }

    /// <summary>The <c>id</c> property.</summary>
    [JsonPropertyName("id")]
    public required Guid Id { get; init; }

    /// <summary>
    /// Glob patterns matched against <c>schema.table</c>. Empty means every table.
    /// </summary>
    [JsonPropertyName("include_patterns")]
    public required IReadOnlyList<string> IncludePatterns { get; init; }

    /// <summary>The <c>last_run_at</c> property.</summary>
    [JsonPropertyName("last_run_at")]
    public DateTimeOffset? LastRunAt { get; init; }

    /// <summary>The <c>last_run_status</c> property.</summary>
    [JsonPropertyName("last_run_status")]
    public string? LastRunStatus { get; init; }

    /// <summary>
    /// Wall-clock budget for a run. <c>None</c> means unbounded, which is also what
    /// every pre-existing config has.
    /// </summary>
    [JsonPropertyName("max_duration_minutes")]
    public int? MaxDurationMinutes { get; init; }

    /// <summary>
    /// How many tables the runner may optimize concurrently.
    /// </summary>
    [JsonPropertyName("max_parallel_tables")]
    public required int MaxParallelTables { get; init; }

    /// <summary>The <c>remove_orphan_files_enabled</c> property.</summary>
    [JsonPropertyName("remove_orphan_files_enabled")]
    public required bool RemoveOrphanFilesEnabled { get; init; }

    /// <summary>The <c>remove_orphan_files_retention</c> property.</summary>
    [JsonPropertyName("remove_orphan_files_retention")]
    public string? RemoveOrphanFilesRetention { get; init; }

    /// <summary>The <c>schedule</c> property.</summary>
    [JsonPropertyName("schedule")]
    public required string Schedule { get; init; }

    /// <summary>
    /// Skip a table whose current snapshot is the one a previous run already
    /// left it optimized at.
    /// </summary>
    [JsonPropertyName("skip_unchanged")]
    public required bool SkipUnchanged { get; init; }

    /// <summary>The <c>suspend</c> property.</summary>
    [JsonPropertyName("suspend")]
    public required bool Suspend { get; init; }

    /// <summary>The <c>tables_optimized</c> property.</summary>
    [JsonPropertyName("tables_optimized")]
    public int? TablesOptimized { get; init; }

    /// <summary>The <c>updated_at</c> property.</summary>
    [JsonPropertyName("updated_at")]
    public required DateTimeOffset UpdatedAt { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(IcebergOptimizeConfig? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(AnalyzeStatisticsEnabled, other.AnalyzeStatisticsEnabled)
        && global::Hyperfluid.Equality.Equal(CompactFilesEnabled, other.CompactFilesEnabled)
        && global::Hyperfluid.Equality.Equal(CompactFilesSizeThreshold, other.CompactFilesSizeThreshold)
        && global::Hyperfluid.Equality.Equal(CreatedAt, other.CreatedAt)
        && global::Hyperfluid.Equality.Equal(DataContainerId, other.DataContainerId)
        && global::Hyperfluid.Equality.Equal(ExcludePatterns, other.ExcludePatterns)
        && global::Hyperfluid.Equality.Equal(ExpireSnapshotsEnabled, other.ExpireSnapshotsEnabled)
        && global::Hyperfluid.Equality.Equal(ExpireSnapshotsRetention, other.ExpireSnapshotsRetention)
        && global::Hyperfluid.Equality.Equal(Id, other.Id)
        && global::Hyperfluid.Equality.Equal(IncludePatterns, other.IncludePatterns)
        && global::Hyperfluid.Equality.Equal(LastRunAt, other.LastRunAt)
        && global::Hyperfluid.Equality.Equal(LastRunStatus, other.LastRunStatus)
        && global::Hyperfluid.Equality.Equal(MaxDurationMinutes, other.MaxDurationMinutes)
        && global::Hyperfluid.Equality.Equal(MaxParallelTables, other.MaxParallelTables)
        && global::Hyperfluid.Equality.Equal(RemoveOrphanFilesEnabled, other.RemoveOrphanFilesEnabled)
        && global::Hyperfluid.Equality.Equal(RemoveOrphanFilesRetention, other.RemoveOrphanFilesRetention)
        && global::Hyperfluid.Equality.Equal(Schedule, other.Schedule)
        && global::Hyperfluid.Equality.Equal(SkipUnchanged, other.SkipUnchanged)
        && global::Hyperfluid.Equality.Equal(Suspend, other.Suspend)
        && global::Hyperfluid.Equality.Equal(TablesOptimized, other.TablesOptimized)
        && global::Hyperfluid.Equality.Equal(UpdatedAt, other.UpdatedAt)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(AnalyzeStatisticsEnabled));
        hash.Add(global::Hyperfluid.Equality.Hash(CompactFilesEnabled));
        hash.Add(global::Hyperfluid.Equality.Hash(CompactFilesSizeThreshold));
        hash.Add(global::Hyperfluid.Equality.Hash(CreatedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(DataContainerId));
        hash.Add(global::Hyperfluid.Equality.Hash(ExcludePatterns));
        hash.Add(global::Hyperfluid.Equality.Hash(ExpireSnapshotsEnabled));
        hash.Add(global::Hyperfluid.Equality.Hash(ExpireSnapshotsRetention));
        hash.Add(global::Hyperfluid.Equality.Hash(Id));
        hash.Add(global::Hyperfluid.Equality.Hash(IncludePatterns));
        hash.Add(global::Hyperfluid.Equality.Hash(LastRunAt));
        hash.Add(global::Hyperfluid.Equality.Hash(LastRunStatus));
        hash.Add(global::Hyperfluid.Equality.Hash(MaxDurationMinutes));
        hash.Add(global::Hyperfluid.Equality.Hash(MaxParallelTables));
        hash.Add(global::Hyperfluid.Equality.Hash(RemoveOrphanFilesEnabled));
        hash.Add(global::Hyperfluid.Equality.Hash(RemoveOrphanFilesRetention));
        hash.Add(global::Hyperfluid.Equality.Hash(Schedule));
        hash.Add(global::Hyperfluid.Equality.Hash(SkipUnchanged));
        hash.Add(global::Hyperfluid.Equality.Hash(Suspend));
        hash.Add(global::Hyperfluid.Equality.Hash(TablesOptimized));
        hash.Add(global::Hyperfluid.Equality.Hash(UpdatedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

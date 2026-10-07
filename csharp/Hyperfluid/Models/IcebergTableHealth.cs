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
/// One table, measured and graded.
/// </summary>
/// <remarks>
/// The raw measurement travels with the verdict on purpose: a badge nobody can
/// check is a badge nobody believes, and the numbers are what make "compact
/// this" an argument rather than an instruction.
/// </remarks>
public sealed partial record IcebergTableHealth
{
    /// <summary>
    /// Mean data file size — the number the compaction target is set against.
    /// </summary>
    [JsonPropertyName("avg_data_file_bytes")]
    public long? AvgDataFileBytes { get; init; }

    /// <summary>
    /// Roughly how few data files compaction could leave behind. A floor, not
    /// a promise: Iceberg will not merge across partitions.
    /// </summary>
    [JsonPropertyName("compacted_file_estimate")]
    public long? CompactedFileEstimate { get; init; }

    /// <summary>The <c>data_bytes</c> property.</summary>
    [JsonPropertyName("data_bytes")]
    public long? DataBytes { get; init; }

    /// <summary>The <c>data_file_count</c> property.</summary>
    [JsonPropertyName("data_file_count")]
    public long? DataFileCount { get; init; }

    /// <summary>The <c>delete_bytes</c> property.</summary>
    [JsonPropertyName("delete_bytes")]
    public long? DeleteBytes { get; init; }

    /// <summary>The <c>delete_file_count</c> property.</summary>
    [JsonPropertyName("delete_file_count")]
    public long? DeleteFileCount { get; init; }

    /// <summary>The <c>file_count</c> property.</summary>
    [JsonPropertyName("file_count")]
    public long? FileCount { get; init; }

    /// <summary>The <c>findings</c> property.</summary>
    [JsonPropertyName("findings")]
    public required IReadOnlyList<TableHealthFinding> Findings { get; init; }

    /// <summary>
    /// Whether the catalog's maintenance schedule would touch this table.
    /// </summary>
    /// <remarks>
    /// A fragmented table its own schedule excludes is the finding nobody goes
    /// looking for: the maintenance page says everything succeeded, because
    /// everything it was allowed to touch did.
    /// </remarks>
    [JsonPropertyName("in_maintenance_scope")]
    public required bool InMaintenanceScope { get; init; }

    /// <summary>The <c>last_commit_at</c> property.</summary>
    [JsonPropertyName("last_commit_at")]
    public DateTimeOffset? LastCommitAt { get; init; }

    /// <summary>The <c>max_data_file_bytes</c> property.</summary>
    [JsonPropertyName("max_data_file_bytes")]
    public long? MaxDataFileBytes { get; init; }

    /// <summary>The <c>measured_at</c> property.</summary>
    [JsonPropertyName("measured_at")]
    public required DateTimeOffset MeasuredAt { get; init; }

    /// <summary>
    /// <c>scan</c> (an on-demand sweep) or <c>run</c> (a maintenance run reporting the
    /// state it left the table in).
    /// </summary>
    [JsonPropertyName("measured_by")]
    public required string MeasuredBy { get; init; }

    /// <summary>The <c>min_data_file_bytes</c> property.</summary>
    [JsonPropertyName("min_data_file_bytes")]
    public long? MinDataFileBytes { get; init; }

    /// <summary>The <c>oldest_snapshot_at</c> property.</summary>
    [JsonPropertyName("oldest_snapshot_at")]
    public DateTimeOffset? OldestSnapshotAt { get; init; }

    /// <summary>
    /// True when only the basic <c>$files</c> aggregate could be read, so
    /// file-content-dependent findings could not be evaluated at all. The
    /// severity then covers less than it appears to, and the UI says so.
    /// </summary>
    [JsonPropertyName("partial_measurement")]
    public required bool PartialMeasurement { get; init; }

    /// <summary>The <c>record_count</c> property.</summary>
    [JsonPropertyName("record_count")]
    public long? RecordCount { get; init; }

    /// <summary>The <c>schema_name</c> property.</summary>
    [JsonPropertyName("schema_name")]
    public required string SchemaName { get; init; }

    /// <summary>The <c>severity</c> property.</summary>
    [JsonPropertyName("severity")]
    public required TableHealthSeverity Severity { get; init; }

    /// <summary>
    /// Bare table name, split out so the UI does not have to parse the FQN.
    /// </summary>
    [JsonPropertyName("short_name")]
    public required string ShortName { get; init; }

    /// <summary>The <c>small_data_file_count</c> property.</summary>
    [JsonPropertyName("small_data_file_count")]
    public long? SmallDataFileCount { get; init; }

    /// <summary>
    /// Share of data files below the threshold, <c>0..1</c>.
    /// </summary>
    [JsonPropertyName("small_file_ratio")]
    public double? SmallFileRatio { get; init; }

    /// <summary>
    /// The threshold this measurement's small-file count was taken against.
    /// Shown so a reader can tell a stale grading from a current one.
    /// </summary>
    [JsonPropertyName("small_file_threshold_bytes")]
    public long? SmallFileThresholdBytes { get; init; }

    /// <summary>The <c>snapshot_count</c> property.</summary>
    [JsonPropertyName("snapshot_count")]
    public long? SnapshotCount { get; init; }

    /// <summary>
    /// <c>catalog.schema.table</c> — the same string a maintenance run reports.
    /// </summary>
    [JsonPropertyName("table_name")]
    public required string TableName { get; init; }

    /// <summary>The <c>total_bytes</c> property.</summary>
    [JsonPropertyName("total_bytes")]
    public long? TotalBytes { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(IcebergTableHealth? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(AvgDataFileBytes, other.AvgDataFileBytes)
        && global::Hyperfluid.Equality.Equal(CompactedFileEstimate, other.CompactedFileEstimate)
        && global::Hyperfluid.Equality.Equal(DataBytes, other.DataBytes)
        && global::Hyperfluid.Equality.Equal(DataFileCount, other.DataFileCount)
        && global::Hyperfluid.Equality.Equal(DeleteBytes, other.DeleteBytes)
        && global::Hyperfluid.Equality.Equal(DeleteFileCount, other.DeleteFileCount)
        && global::Hyperfluid.Equality.Equal(FileCount, other.FileCount)
        && global::Hyperfluid.Equality.Equal(Findings, other.Findings)
        && global::Hyperfluid.Equality.Equal(InMaintenanceScope, other.InMaintenanceScope)
        && global::Hyperfluid.Equality.Equal(LastCommitAt, other.LastCommitAt)
        && global::Hyperfluid.Equality.Equal(MaxDataFileBytes, other.MaxDataFileBytes)
        && global::Hyperfluid.Equality.Equal(MeasuredAt, other.MeasuredAt)
        && global::Hyperfluid.Equality.Equal(MeasuredBy, other.MeasuredBy)
        && global::Hyperfluid.Equality.Equal(MinDataFileBytes, other.MinDataFileBytes)
        && global::Hyperfluid.Equality.Equal(OldestSnapshotAt, other.OldestSnapshotAt)
        && global::Hyperfluid.Equality.Equal(PartialMeasurement, other.PartialMeasurement)
        && global::Hyperfluid.Equality.Equal(RecordCount, other.RecordCount)
        && global::Hyperfluid.Equality.Equal(SchemaName, other.SchemaName)
        && global::Hyperfluid.Equality.Equal(Severity, other.Severity)
        && global::Hyperfluid.Equality.Equal(ShortName, other.ShortName)
        && global::Hyperfluid.Equality.Equal(SmallDataFileCount, other.SmallDataFileCount)
        && global::Hyperfluid.Equality.Equal(SmallFileRatio, other.SmallFileRatio)
        && global::Hyperfluid.Equality.Equal(SmallFileThresholdBytes, other.SmallFileThresholdBytes)
        && global::Hyperfluid.Equality.Equal(SnapshotCount, other.SnapshotCount)
        && global::Hyperfluid.Equality.Equal(TableName, other.TableName)
        && global::Hyperfluid.Equality.Equal(TotalBytes, other.TotalBytes)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(AvgDataFileBytes));
        hash.Add(global::Hyperfluid.Equality.Hash(CompactedFileEstimate));
        hash.Add(global::Hyperfluid.Equality.Hash(DataBytes));
        hash.Add(global::Hyperfluid.Equality.Hash(DataFileCount));
        hash.Add(global::Hyperfluid.Equality.Hash(DeleteBytes));
        hash.Add(global::Hyperfluid.Equality.Hash(DeleteFileCount));
        hash.Add(global::Hyperfluid.Equality.Hash(FileCount));
        hash.Add(global::Hyperfluid.Equality.Hash(Findings));
        hash.Add(global::Hyperfluid.Equality.Hash(InMaintenanceScope));
        hash.Add(global::Hyperfluid.Equality.Hash(LastCommitAt));
        hash.Add(global::Hyperfluid.Equality.Hash(MaxDataFileBytes));
        hash.Add(global::Hyperfluid.Equality.Hash(MeasuredAt));
        hash.Add(global::Hyperfluid.Equality.Hash(MeasuredBy));
        hash.Add(global::Hyperfluid.Equality.Hash(MinDataFileBytes));
        hash.Add(global::Hyperfluid.Equality.Hash(OldestSnapshotAt));
        hash.Add(global::Hyperfluid.Equality.Hash(PartialMeasurement));
        hash.Add(global::Hyperfluid.Equality.Hash(RecordCount));
        hash.Add(global::Hyperfluid.Equality.Hash(SchemaName));
        hash.Add(global::Hyperfluid.Equality.Hash(Severity));
        hash.Add(global::Hyperfluid.Equality.Hash(ShortName));
        hash.Add(global::Hyperfluid.Equality.Hash(SmallDataFileCount));
        hash.Add(global::Hyperfluid.Equality.Hash(SmallFileRatio));
        hash.Add(global::Hyperfluid.Equality.Hash(SmallFileThresholdBytes));
        hash.Add(global::Hyperfluid.Equality.Hash(SnapshotCount));
        hash.Add(global::Hyperfluid.Equality.Hash(TableName));
        hash.Add(global::Hyperfluid.Equality.Hash(TotalBytes));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

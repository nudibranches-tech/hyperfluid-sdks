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
/// What one table looked like before and after its operations ran.
/// </summary>
/// <remarks>
/// Trino's <c>ALTER TABLE … EXECUTE optimize</c> reports nothing about what it did,
/// so these are measured by the runner from the table's own <c>$files</c> and
/// <c>$snapshots</c> metadata tables on either side of the operations. <c>None</c> means
/// the measurement itself failed — never zero, which would read as "nothing to
/// reclaim".
/// </remarks>
public sealed partial record OptimizeTableResult
{
    /// <summary>The <c>bytes_after</c> property.</summary>
    [JsonPropertyName("bytes_after")]
    public long? BytesAfter { get; init; }

    /// <summary>The <c>bytes_before</c> property.</summary>
    [JsonPropertyName("bytes_before")]
    public long? BytesBefore { get; init; }

    /// <summary>The <c>duration_ms</c> property.</summary>
    [JsonPropertyName("duration_ms")]
    public long? DurationMs { get; init; }

    /// <summary>The <c>files_after</c> property.</summary>
    [JsonPropertyName("files_after")]
    public long? FilesAfter { get; init; }

    /// <summary>The <c>files_before</c> property.</summary>
    [JsonPropertyName("files_before")]
    public long? FilesBefore { get; init; }

    /// <summary>
    /// The table's full physical layout as the run LEFT it, which is what the
    /// health store is graded on. Absent for a skipped table (nothing was
    /// measured) and for a report from a runner that predates the field, so an
    /// older image degrades to "health is not refreshed by runs" rather than to
    /// a wall of blank measurements.
    /// </summary>
    /// <remarks>
    /// Opaque in the OpenAPI on purpose: it is transport from the runner into
    /// the health store, and nothing in the console reads it off a run. The
    /// typed shape the UI does read is <c>IcebergTableHealth</c>, from the health
    /// routes.
    /// </remarks>
    [JsonPropertyName("layout")]
    public IReadOnlyDictionary<string, JsonNode>? Layout { get; init; }

    /// <summary>The <c>operations</c> property.</summary>
    [JsonPropertyName("operations")]
    public required IReadOnlyList<OptimizeOperationResult> Operations { get; init; }

    /// <summary>
    /// Why the table was skipped (unchanged since last run, out of time budget,
    /// excluded by pattern).
    /// </summary>
    [JsonPropertyName("skip_reason")]
    public string? SkipReason { get; init; }

    /// <summary>
    /// Snapshot id current at the end of the table's run — the value the next
    /// run compares against when <c>skip_unchanged</c> is on.
    /// </summary>
    [JsonPropertyName("snapshot_id")]
    public string? SnapshotId { get; init; }

    /// <summary>The <c>snapshots_after</c> property.</summary>
    [JsonPropertyName("snapshots_after")]
    public long? SnapshotsAfter { get; init; }

    /// <summary>The <c>snapshots_before</c> property.</summary>
    [JsonPropertyName("snapshots_before")]
    public long? SnapshotsBefore { get; init; }

    /// <summary>
    /// <c>pending</c> (in scope, not started), <c>running</c> (in flight), <c>ok</c>, <c>failed</c>
    /// or <c>skipped</c>.
    /// </summary>
    [JsonPropertyName("status")]
    public required string Status { get; init; }

    /// <summary>The <c>table</c> property.</summary>
    [JsonPropertyName("table")]
    public required string Table { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(OptimizeTableResult? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(BytesAfter, other.BytesAfter)
        && global::Hyperfluid.Equality.Equal(BytesBefore, other.BytesBefore)
        && global::Hyperfluid.Equality.Equal(DurationMs, other.DurationMs)
        && global::Hyperfluid.Equality.Equal(FilesAfter, other.FilesAfter)
        && global::Hyperfluid.Equality.Equal(FilesBefore, other.FilesBefore)
        && global::Hyperfluid.Equality.Equal(Layout, other.Layout)
        && global::Hyperfluid.Equality.Equal(Operations, other.Operations)
        && global::Hyperfluid.Equality.Equal(SkipReason, other.SkipReason)
        && global::Hyperfluid.Equality.Equal(SnapshotId, other.SnapshotId)
        && global::Hyperfluid.Equality.Equal(SnapshotsAfter, other.SnapshotsAfter)
        && global::Hyperfluid.Equality.Equal(SnapshotsBefore, other.SnapshotsBefore)
        && global::Hyperfluid.Equality.Equal(Status, other.Status)
        && global::Hyperfluid.Equality.Equal(Table, other.Table)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(BytesAfter));
        hash.Add(global::Hyperfluid.Equality.Hash(BytesBefore));
        hash.Add(global::Hyperfluid.Equality.Hash(DurationMs));
        hash.Add(global::Hyperfluid.Equality.Hash(FilesAfter));
        hash.Add(global::Hyperfluid.Equality.Hash(FilesBefore));
        hash.Add(global::Hyperfluid.Equality.Hash(Layout));
        hash.Add(global::Hyperfluid.Equality.Hash(Operations));
        hash.Add(global::Hyperfluid.Equality.Hash(SkipReason));
        hash.Add(global::Hyperfluid.Equality.Hash(SnapshotId));
        hash.Add(global::Hyperfluid.Equality.Hash(SnapshotsAfter));
        hash.Add(global::Hyperfluid.Equality.Hash(SnapshotsBefore));
        hash.Add(global::Hyperfluid.Equality.Hash(Status));
        hash.Add(global::Hyperfluid.Equality.Hash(Table));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

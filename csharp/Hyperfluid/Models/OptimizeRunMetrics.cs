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
/// Run-level totals across every table the run touched.
/// </summary>
public sealed partial record OptimizeRunMetrics
{
    /// <summary>
    /// True when the run stopped starting tables because it hit its budget.
    /// </summary>
    [JsonPropertyName("budget_exhausted")]
    public required bool BudgetExhausted { get; init; }

    /// <summary>The <c>bytes_after</c> property.</summary>
    [JsonPropertyName("bytes_after")]
    public required long BytesAfter { get; init; }

    /// <summary>The <c>bytes_before</c> property.</summary>
    [JsonPropertyName("bytes_before")]
    public required long BytesBefore { get; init; }

    /// <summary>The <c>files_after</c> property.</summary>
    [JsonPropertyName("files_after")]
    public required long FilesAfter { get; init; }

    /// <summary>The <c>files_before</c> property.</summary>
    [JsonPropertyName("files_before")]
    public required long FilesBefore { get; init; }

    /// <summary>The <c>snapshots_after</c> property.</summary>
    [JsonPropertyName("snapshots_after")]
    public required long SnapshotsAfter { get; init; }

    /// <summary>The <c>snapshots_before</c> property.</summary>
    [JsonPropertyName("snapshots_before")]
    public required long SnapshotsBefore { get; init; }

    /// <summary>
    /// Tables the run had to leave alone because a concurrent writer kept
    /// winning the commit. Not failures — the next run tries them again.
    /// </summary>
    /// <remarks>
    /// <c>#[serde(default)]</c> because a runner image that predates the field still
    /// reports, and a missing count has to read as "none", not as a rejected
    /// report that leaves the run stuck on <c>running</c>.
    /// </remarks>
    [JsonPropertyName("tables_conflicted")]
    public int? TablesConflicted { get; init; }

    /// <summary>
    /// Tables skipped because nothing changed since the last successful run.
    /// </summary>
    [JsonPropertyName("tables_skipped")]
    public required int TablesSkipped { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(OptimizeRunMetrics? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(BudgetExhausted, other.BudgetExhausted)
        && global::Hyperfluid.Equality.Equal(BytesAfter, other.BytesAfter)
        && global::Hyperfluid.Equality.Equal(BytesBefore, other.BytesBefore)
        && global::Hyperfluid.Equality.Equal(FilesAfter, other.FilesAfter)
        && global::Hyperfluid.Equality.Equal(FilesBefore, other.FilesBefore)
        && global::Hyperfluid.Equality.Equal(SnapshotsAfter, other.SnapshotsAfter)
        && global::Hyperfluid.Equality.Equal(SnapshotsBefore, other.SnapshotsBefore)
        && global::Hyperfluid.Equality.Equal(TablesConflicted, other.TablesConflicted)
        && global::Hyperfluid.Equality.Equal(TablesSkipped, other.TablesSkipped)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(BudgetExhausted));
        hash.Add(global::Hyperfluid.Equality.Hash(BytesAfter));
        hash.Add(global::Hyperfluid.Equality.Hash(BytesBefore));
        hash.Add(global::Hyperfluid.Equality.Hash(FilesAfter));
        hash.Add(global::Hyperfluid.Equality.Hash(FilesBefore));
        hash.Add(global::Hyperfluid.Equality.Hash(SnapshotsAfter));
        hash.Add(global::Hyperfluid.Equality.Hash(SnapshotsBefore));
        hash.Add(global::Hyperfluid.Equality.Hash(TablesConflicted));
        hash.Add(global::Hyperfluid.Equality.Hash(TablesSkipped));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

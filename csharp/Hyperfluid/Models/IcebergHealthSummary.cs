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
/// The catalog at a glance.
/// </summary>
public sealed partial record IcebergHealthSummary
{
    /// <summary>The <c>delete_files_total</c> property.</summary>
    [JsonPropertyName("delete_files_total")]
    public required long DeleteFilesTotal { get; init; }

    /// <summary>The <c>last_scan</c> property.</summary>
    [JsonPropertyName("last_scan")]
    public IcebergHealthScan? LastScan { get; init; }

    /// <summary>The <c>newest_measured_at</c> property.</summary>
    [JsonPropertyName("newest_measured_at")]
    public DateTimeOffset? NewestMeasuredAt { get; init; }

    /// <summary>
    /// Oldest measurement in the set: how far behind the whole picture is.
    /// </summary>
    [JsonPropertyName("oldest_measured_at")]
    public DateTimeOffset? OldestMeasuredAt { get; init; }

    /// <summary>
    /// Data files compaction could plausibly remove, summed over tables that
    /// need it.
    /// </summary>
    [JsonPropertyName("reclaimable_files")]
    public required long ReclaimableFiles { get; init; }

    /// <summary>
    /// Small data files across the catalog — the raw size of the compaction
    /// backlog.
    /// </summary>
    [JsonPropertyName("small_files_total")]
    public required long SmallFilesTotal { get; init; }

    /// <summary>The <c>tables_critical</c> property.</summary>
    [JsonPropertyName("tables_critical")]
    public required long TablesCritical { get; init; }

    /// <summary>The <c>tables_healthy</c> property.</summary>
    [JsonPropertyName("tables_healthy")]
    public required long TablesHealthy { get; init; }

    /// <summary>The <c>tables_measured</c> property.</summary>
    [JsonPropertyName("tables_measured")]
    public required long TablesMeasured { get; init; }

    /// <summary>
    /// Tables that need attention and that the maintenance schedule does not
    /// cover — work the nightly run will never do, however green it looks.
    /// </summary>
    [JsonPropertyName("tables_needing_attention_out_of_scope")]
    public required long TablesNeedingAttentionOutOfScope { get; init; }

    /// <summary>The <c>tables_unknown</c> property.</summary>
    [JsonPropertyName("tables_unknown")]
    public required long TablesUnknown { get; init; }

    /// <summary>The <c>tables_warning</c> property.</summary>
    [JsonPropertyName("tables_warning")]
    public required long TablesWarning { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(IcebergHealthSummary? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(DeleteFilesTotal, other.DeleteFilesTotal)
        && global::Hyperfluid.Equality.Equal(LastScan, other.LastScan)
        && global::Hyperfluid.Equality.Equal(NewestMeasuredAt, other.NewestMeasuredAt)
        && global::Hyperfluid.Equality.Equal(OldestMeasuredAt, other.OldestMeasuredAt)
        && global::Hyperfluid.Equality.Equal(ReclaimableFiles, other.ReclaimableFiles)
        && global::Hyperfluid.Equality.Equal(SmallFilesTotal, other.SmallFilesTotal)
        && global::Hyperfluid.Equality.Equal(TablesCritical, other.TablesCritical)
        && global::Hyperfluid.Equality.Equal(TablesHealthy, other.TablesHealthy)
        && global::Hyperfluid.Equality.Equal(TablesMeasured, other.TablesMeasured)
        && global::Hyperfluid.Equality.Equal(TablesNeedingAttentionOutOfScope, other.TablesNeedingAttentionOutOfScope)
        && global::Hyperfluid.Equality.Equal(TablesUnknown, other.TablesUnknown)
        && global::Hyperfluid.Equality.Equal(TablesWarning, other.TablesWarning)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(DeleteFilesTotal));
        hash.Add(global::Hyperfluid.Equality.Hash(LastScan));
        hash.Add(global::Hyperfluid.Equality.Hash(NewestMeasuredAt));
        hash.Add(global::Hyperfluid.Equality.Hash(OldestMeasuredAt));
        hash.Add(global::Hyperfluid.Equality.Hash(ReclaimableFiles));
        hash.Add(global::Hyperfluid.Equality.Hash(SmallFilesTotal));
        hash.Add(global::Hyperfluid.Equality.Hash(TablesCritical));
        hash.Add(global::Hyperfluid.Equality.Hash(TablesHealthy));
        hash.Add(global::Hyperfluid.Equality.Hash(TablesMeasured));
        hash.Add(global::Hyperfluid.Equality.Hash(TablesNeedingAttentionOutOfScope));
        hash.Add(global::Hyperfluid.Equality.Hash(TablesUnknown));
        hash.Add(global::Hyperfluid.Equality.Hash(TablesWarning));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

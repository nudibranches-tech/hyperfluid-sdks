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
/// What "too small", "too many deletes" and "too much history" currently mean
/// for this catalog.
/// </summary>
public sealed partial record HealthThresholds
{
    /// <summary>
    /// True when these came from the catalog's own maintenance schedule rather
    /// than from the defaults.
    /// </summary>
    [JsonPropertyName("from_schedule")]
    public required bool FromSchedule { get; init; }

    /// <summary>
    /// Derived from the schedule's <c>compact_files.file_size_threshold</c>, or the
    /// platform default when no schedule exists.
    /// </summary>
    [JsonPropertyName("small_file_threshold_bytes")]
    public required long SmallFileThresholdBytes { get; init; }

    /// <summary>
    /// Derived from <c>expire_snapshots.retention_threshold</c>, in days.
    /// </summary>
    [JsonPropertyName("snapshot_retention_days")]
    public required double SnapshotRetentionDays { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(HealthThresholds? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(FromSchedule, other.FromSchedule)
        && global::Hyperfluid.Equality.Equal(SmallFileThresholdBytes, other.SmallFileThresholdBytes)
        && global::Hyperfluid.Equality.Equal(SnapshotRetentionDays, other.SnapshotRetentionDays)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(FromSchedule));
        hash.Add(global::Hyperfluid.Equality.Hash(SmallFileThresholdBytes));
        hash.Add(global::Hyperfluid.Equality.Hash(SnapshotRetentionDays));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

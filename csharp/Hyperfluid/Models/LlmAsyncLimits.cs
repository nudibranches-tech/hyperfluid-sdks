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
/// The limits the plane runs under, as the console config holds them. Read-only here: the
/// console shows them next to the live counts. <c>Default</c> is the fallback values only.
/// </summary>
public sealed partial record LlmAsyncLimits
{
    /// <summary>The <c>max_batch_lines</c> property.</summary>
    [JsonPropertyName("max_batch_lines")]
    public required int MaxBatchLines { get; init; }

    /// <summary>The <c>max_completion_window_hours</c> property.</summary>
    [JsonPropertyName("max_completion_window_hours")]
    public required int MaxCompletionWindowHours { get; init; }

    /// <summary>The <c>max_file_bytes</c> property.</summary>
    [JsonPropertyName("max_file_bytes")]
    public required long MaxFileBytes { get; init; }

    /// <summary>The <c>max_queued_items_per_org</c> property.</summary>
    [JsonPropertyName("max_queued_items_per_org")]
    public required int MaxQueuedItemsPerOrg { get; init; }

    /// <summary>The <c>max_stored_bytes_per_org</c> property.</summary>
    [JsonPropertyName("max_stored_bytes_per_org")]
    public required long MaxStoredBytesPerOrg { get; init; }

    /// <summary>The <c>metadata_retention_days</c> property.</summary>
    [JsonPropertyName("metadata_retention_days")]
    public required int MetadataRetentionDays { get; init; }

    /// <summary>The <c>per_org_in_flight</c> property.</summary>
    [JsonPropertyName("per_org_in_flight")]
    public required int PerOrgInFlight { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(LlmAsyncLimits? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(MaxBatchLines, other.MaxBatchLines)
        && global::Hyperfluid.Equality.Equal(MaxCompletionWindowHours, other.MaxCompletionWindowHours)
        && global::Hyperfluid.Equality.Equal(MaxFileBytes, other.MaxFileBytes)
        && global::Hyperfluid.Equality.Equal(MaxQueuedItemsPerOrg, other.MaxQueuedItemsPerOrg)
        && global::Hyperfluid.Equality.Equal(MaxStoredBytesPerOrg, other.MaxStoredBytesPerOrg)
        && global::Hyperfluid.Equality.Equal(MetadataRetentionDays, other.MetadataRetentionDays)
        && global::Hyperfluid.Equality.Equal(PerOrgInFlight, other.PerOrgInFlight)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(MaxBatchLines));
        hash.Add(global::Hyperfluid.Equality.Hash(MaxCompletionWindowHours));
        hash.Add(global::Hyperfluid.Equality.Hash(MaxFileBytes));
        hash.Add(global::Hyperfluid.Equality.Hash(MaxQueuedItemsPerOrg));
        hash.Add(global::Hyperfluid.Equality.Hash(MaxStoredBytesPerOrg));
        hash.Add(global::Hyperfluid.Equality.Hash(MetadataRetentionDays));
        hash.Add(global::Hyperfluid.Equality.Hash(PerOrgInFlight));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

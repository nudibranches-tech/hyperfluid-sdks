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
/// Whether transfers of this bucket can use the environment's transit space,
/// and its windows. The transit bucket's name is not a
/// field: it is the platform's to pick.
/// </summary>
public sealed partial record ArchiveTransitInfo
{
    /// <summary>The <c>available</c> property.</summary>
    [JsonPropertyName("available")]
    public required bool Available { get; init; }

    /// <summary>
    /// The source bytes one export may read.
    /// </summary>
    [JsonPropertyName("max_source_bytes")]
    public required long MaxSourceBytes { get; init; }

    /// <summary>
    /// The size of one transit upload.
    /// </summary>
    [JsonPropertyName("max_upload_bytes")]
    public required long MaxUploadBytes { get; init; }

    /// <summary>
    /// How long a completed transit export can be downloaded.
    /// </summary>
    [JsonPropertyName("retention_hours")]
    public required int RetentionHours { get; init; }

    /// <summary>The <c>unavailable_reason</c> property.</summary>
    [JsonPropertyName("unavailable_reason")]
    public TransitUnavailableReason? UnavailableReason { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(ArchiveTransitInfo? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Available, other.Available)
        && global::Hyperfluid.Equality.Equal(MaxSourceBytes, other.MaxSourceBytes)
        && global::Hyperfluid.Equality.Equal(MaxUploadBytes, other.MaxUploadBytes)
        && global::Hyperfluid.Equality.Equal(RetentionHours, other.RetentionHours)
        && global::Hyperfluid.Equality.Equal(UnavailableReason, other.UnavailableReason)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Available));
        hash.Add(global::Hyperfluid.Equality.Hash(MaxSourceBytes));
        hash.Add(global::Hyperfluid.Equality.Hash(MaxUploadBytes));
        hash.Add(global::Hyperfluid.Equality.Hash(RetentionHours));
        hash.Add(global::Hyperfluid.Equality.Hash(UnavailableReason));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

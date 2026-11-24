// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>BucketVersioningResponse</c> object.</summary>
public sealed partial record BucketVersioningResponse
{
    /// <summary>
    /// Whether versioning can be changed on this bucket.
    /// </summary>
    [JsonPropertyName("available")]
    public required bool Available { get; init; }

    /// <summary>
    /// Bytes held by versions that are no longer the current one, as of the
    /// last usage sweep. Absent while no recent reading exists.
    /// </summary>
    [JsonPropertyName("noncurrent_bytes")]
    public long? NoncurrentBytes { get; init; }

    /// <summary>The <c>pending</c> property.</summary>
    [JsonPropertyName("pending")]
    public BucketVersioningSetting? Pending { get; init; }

    /// <summary>The <c>status</c> property.</summary>
    [JsonPropertyName("status")]
    public required BucketVersioningStatus Status { get; init; }

    /// <summary>The <c>unavailable_reason</c> property.</summary>
    [JsonPropertyName("unavailable_reason")]
    public BucketOptionUnavailable? UnavailableReason { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(BucketVersioningResponse? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Available, other.Available)
        && global::Hyperfluid.Equality.Equal(NoncurrentBytes, other.NoncurrentBytes)
        && global::Hyperfluid.Equality.Equal(Pending, other.Pending)
        && global::Hyperfluid.Equality.Equal(Status, other.Status)
        && global::Hyperfluid.Equality.Equal(UnavailableReason, other.UnavailableReason)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Available));
        hash.Add(global::Hyperfluid.Equality.Hash(NoncurrentBytes));
        hash.Add(global::Hyperfluid.Equality.Hash(Pending));
        hash.Add(global::Hyperfluid.Equality.Hash(Status));
        hash.Add(global::Hyperfluid.Equality.Hash(UnavailableReason));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

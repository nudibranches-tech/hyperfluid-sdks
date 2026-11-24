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
/// One version of an object, or the delete marker a delete left in its place.
/// </summary>
public sealed partial record BucketObjectVersion
{
    /// <summary>The <c>etag</c> property.</summary>
    [JsonPropertyName("etag")]
    public string? Etag { get; init; }

    /// <summary>The <c>is_delete_marker</c> property.</summary>
    [JsonPropertyName("is_delete_marker")]
    public required bool IsDeleteMarker { get; init; }

    /// <summary>
    /// Whether this is what a plain read of the key answers. A latest delete
    /// marker means the key reads as deleted.
    /// </summary>
    [JsonPropertyName("is_latest")]
    public required bool IsLatest { get; init; }

    /// <summary>The <c>key</c> property.</summary>
    [JsonPropertyName("key")]
    public required string Key { get; init; }

    /// <summary>The <c>last_modified</c> property.</summary>
    [JsonPropertyName("last_modified")]
    public required string LastModified { get; init; }

    /// <summary>
    /// Absent on a delete marker.
    /// </summary>
    [JsonPropertyName("size")]
    public long? Size { get; init; }

    /// <summary>
    /// <c>null</c> names the version written before versioning was enabled.
    /// </summary>
    [JsonPropertyName("version_id")]
    public required string VersionId { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(BucketObjectVersion? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Etag, other.Etag)
        && global::Hyperfluid.Equality.Equal(IsDeleteMarker, other.IsDeleteMarker)
        && global::Hyperfluid.Equality.Equal(IsLatest, other.IsLatest)
        && global::Hyperfluid.Equality.Equal(Key, other.Key)
        && global::Hyperfluid.Equality.Equal(LastModified, other.LastModified)
        && global::Hyperfluid.Equality.Equal(Size, other.Size)
        && global::Hyperfluid.Equality.Equal(VersionId, other.VersionId)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Etag));
        hash.Add(global::Hyperfluid.Equality.Hash(IsDeleteMarker));
        hash.Add(global::Hyperfluid.Equality.Hash(IsLatest));
        hash.Add(global::Hyperfluid.Equality.Hash(Key));
        hash.Add(global::Hyperfluid.Equality.Hash(LastModified));
        hash.Add(global::Hyperfluid.Equality.Hash(Size));
        hash.Add(global::Hyperfluid.Equality.Hash(VersionId));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

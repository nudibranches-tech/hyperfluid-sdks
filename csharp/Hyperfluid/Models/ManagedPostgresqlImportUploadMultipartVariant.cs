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
/// <c>PUT</c> each <c>part_size</c> slice to its part URL, then call
/// complete-multipart with the returned ETags (or abort-multipart).
/// </summary>
public sealed partial record ManagedPostgresqlImportUploadMultipartVariant
{
    /// <summary>The <c>part_size</c> property.</summary>
    [JsonPropertyName("part_size")]
    public required long PartSize { get; init; }

    /// <summary>The <c>part_urls</c> property.</summary>
    [JsonPropertyName("part_urls")]
    public required IReadOnlyList<MultipartPartUrl> PartUrls { get; init; }

    /// <summary>The <c>upload_id</c> property.</summary>
    [JsonPropertyName("upload_id")]
    public required string UploadId { get; init; }

    /// <summary>The <c>upload_type</c> property.</summary>
    [JsonPropertyName("upload_type")]
    public string UploadType { get; init; } = "multipart";

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(ManagedPostgresqlImportUploadMultipartVariant? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(PartSize, other.PartSize)
        && global::Hyperfluid.Equality.Equal(PartUrls, other.PartUrls)
        && global::Hyperfluid.Equality.Equal(UploadId, other.UploadId)
        && global::Hyperfluid.Equality.Equal(UploadType, other.UploadType)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(PartSize));
        hash.Add(global::Hyperfluid.Equality.Hash(PartUrls));
        hash.Add(global::Hyperfluid.Equality.Hash(UploadId));
        hash.Add(global::Hyperfluid.Equality.Hash(UploadType));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

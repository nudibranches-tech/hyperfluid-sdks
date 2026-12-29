// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>BucketObjectDetails</c> object.</summary>
public sealed partial record BucketObjectDetails
{
    /// <summary>The <c>cache_control</c> property.</summary>
    [JsonPropertyName("cache_control")]
    public string? CacheControl { get; init; }

    /// <summary>The <c>content_disposition</c> property.</summary>
    [JsonPropertyName("content_disposition")]
    public string? ContentDisposition { get; init; }

    /// <summary>The <c>content_encoding</c> property.</summary>
    [JsonPropertyName("content_encoding")]
    public string? ContentEncoding { get; init; }

    /// <summary>The <c>content_language</c> property.</summary>
    [JsonPropertyName("content_language")]
    public string? ContentLanguage { get; init; }

    /// <summary>The <c>content_type</c> property.</summary>
    [JsonPropertyName("content_type")]
    public string? ContentType { get; init; }

    /// <summary>The <c>etag</c> property.</summary>
    [JsonPropertyName("etag")]
    public string? Etag { get; init; }

    /// <summary>
    /// The object's <c>x-amz-meta-*</c> headers, without this prefix.
    /// </summary>
    [JsonPropertyName("metadata")]
    public required IReadOnlyDictionary<string, string> Metadata { get; init; }

    /// <summary>
    /// Absent when the storage names none: its default class.
    /// </summary>
    [JsonPropertyName("storage_class")]
    public string? StorageClass { get; init; }

    /// <summary>
    /// Absent when the storage did not return them, for instance because it has
    /// no object tags.
    /// </summary>
    [JsonPropertyName("tags")]
    public IReadOnlyList<BucketTagInput>? Tags { get; init; }

    /// <summary>
    /// Absent on a bucket that was never versioned.
    /// </summary>
    [JsonPropertyName("version_id")]
    public string? VersionId { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(BucketObjectDetails? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(CacheControl, other.CacheControl)
        && global::Hyperfluid.Equality.Equal(ContentDisposition, other.ContentDisposition)
        && global::Hyperfluid.Equality.Equal(ContentEncoding, other.ContentEncoding)
        && global::Hyperfluid.Equality.Equal(ContentLanguage, other.ContentLanguage)
        && global::Hyperfluid.Equality.Equal(ContentType, other.ContentType)
        && global::Hyperfluid.Equality.Equal(Etag, other.Etag)
        && global::Hyperfluid.Equality.Equal(Metadata, other.Metadata)
        && global::Hyperfluid.Equality.Equal(StorageClass, other.StorageClass)
        && global::Hyperfluid.Equality.Equal(Tags, other.Tags)
        && global::Hyperfluid.Equality.Equal(VersionId, other.VersionId)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(CacheControl));
        hash.Add(global::Hyperfluid.Equality.Hash(ContentDisposition));
        hash.Add(global::Hyperfluid.Equality.Hash(ContentEncoding));
        hash.Add(global::Hyperfluid.Equality.Hash(ContentLanguage));
        hash.Add(global::Hyperfluid.Equality.Hash(ContentType));
        hash.Add(global::Hyperfluid.Equality.Hash(Etag));
        hash.Add(global::Hyperfluid.Equality.Hash(Metadata));
        hash.Add(global::Hyperfluid.Equality.Hash(StorageClass));
        hash.Add(global::Hyperfluid.Equality.Hash(Tags));
        hash.Add(global::Hyperfluid.Equality.Hash(VersionId));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

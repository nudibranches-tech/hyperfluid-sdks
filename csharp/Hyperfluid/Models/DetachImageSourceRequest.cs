// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>DetachImageSourceRequest</c> object.</summary>
public sealed partial record DetachImageSourceRequest
{
    /// <summary>
    /// <c>sha256:</c> digest of the image, pulled in preference to the tag.
    /// </summary>
    [JsonPropertyName("image_digest")]
    public string? ImageDigest { get; init; }

    /// <summary>
    /// Organization OCI registry secret to pull <c>image_repository</c> with.
    /// </summary>
    [JsonPropertyName("image_pull_secret")]
    public string? ImagePullSecret { get; init; }

    /// <summary>
    /// Image to run instead of the one the source last resolved, sent with
    /// <c>image_tag</c> and/or <c>image_digest</c>. Required when the source has not
    /// resolved an image yet.
    /// </summary>
    [JsonPropertyName("image_repository")]
    public string? ImageRepository { get; init; }

    /// <summary>
    /// Tag of <c>image_repository</c>.
    /// </summary>
    [JsonPropertyName("image_tag")]
    public string? ImageTag { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(DetachImageSourceRequest? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(ImageDigest, other.ImageDigest)
        && global::Hyperfluid.Equality.Equal(ImagePullSecret, other.ImagePullSecret)
        && global::Hyperfluid.Equality.Equal(ImageRepository, other.ImageRepository)
        && global::Hyperfluid.Equality.Equal(ImageTag, other.ImageTag)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(ImageDigest));
        hash.Add(global::Hyperfluid.Equality.Hash(ImagePullSecret));
        hash.Add(global::Hyperfluid.Equality.Hash(ImageRepository));
        hash.Add(global::Hyperfluid.Equality.Hash(ImageTag));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

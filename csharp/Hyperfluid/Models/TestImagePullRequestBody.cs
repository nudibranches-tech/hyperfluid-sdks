// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>TestImagePullRequestBody</c> object.</summary>
public sealed partial record TestImagePullRequestBody
{
    /// <summary>
    /// Optional secret-manager entry name with OCI credentials. Omit for public images.
    /// </summary>
    [JsonPropertyName("image_pull_secret")]
    public string? ImagePullSecret { get; init; }

    /// <summary>
    /// Image repository, e.g. <c>ghcr.io/my-org/my-app</c>.
    /// </summary>
    [JsonPropertyName("image_repository")]
    public required string ImageRepository { get; init; }

    /// <summary>
    /// Image tag, e.g. <c>1.2.3</c> or <c>latest</c>.
    /// </summary>
    [JsonPropertyName("image_tag")]
    public required string ImageTag { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(TestImagePullRequestBody? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(ImagePullSecret, other.ImagePullSecret)
        && global::Hyperfluid.Equality.Equal(ImageRepository, other.ImageRepository)
        && global::Hyperfluid.Equality.Equal(ImageTag, other.ImageTag)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(ImagePullSecret));
        hash.Add(global::Hyperfluid.Equality.Hash(ImageRepository));
        hash.Add(global::Hyperfluid.Equality.Hash(ImageTag));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

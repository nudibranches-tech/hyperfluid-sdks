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
/// Where the product runs now: a Change's Preview, Staging, Production.
/// </summary>
public sealed partial record ArchDeployment
{
    /// <summary>The <c>by</c> property.</summary>
    [JsonPropertyName("by")]
    public Guid? By { get; init; }

    /// <summary>The <c>change</c> property.</summary>
    [JsonPropertyName("change")]
    public ChangeRef? Change { get; init; }

    /// <summary>
    /// Staging and Production: the image digest of every part of the pinned release, by part.
    /// </summary>
    [JsonPropertyName("digests")]
    public IReadOnlyDictionary<string, string>? Digests { get; init; }

    /// <summary>
    /// The entry part's image digest.
    /// </summary>
    [JsonPropertyName("image_digest")]
    public string? ImageDigest { get; init; }

    /// <summary>The <c>place</c> property.</summary>
    [JsonPropertyName("place")]
    public required DeploymentPlace Place { get; init; }

    /// <summary>
    /// A Preview still being deployed is not ready.
    /// </summary>
    [JsonPropertyName("ready")]
    public required bool Ready { get; init; }

    /// <summary>The <c>release</c> property.</summary>
    [JsonPropertyName("release")]
    public ReleaseRef? Release { get; init; }

    /// <summary>The <c>since</c> property.</summary>
    [JsonPropertyName("since")]
    public DateTimeOffset? Since { get; init; }

    /// <summary>The <c>url</c> property.</summary>
    [JsonPropertyName("url")]
    public string? Url { get; init; }

    /// <summary>The <c>volume_size</c> property.</summary>
    [JsonPropertyName("volume_size")]
    public string? VolumeSize { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(ArchDeployment? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(By, other.By)
        && global::Hyperfluid.Equality.Equal(Change, other.Change)
        && global::Hyperfluid.Equality.Equal(Digests, other.Digests)
        && global::Hyperfluid.Equality.Equal(ImageDigest, other.ImageDigest)
        && global::Hyperfluid.Equality.Equal(Place, other.Place)
        && global::Hyperfluid.Equality.Equal(Ready, other.Ready)
        && global::Hyperfluid.Equality.Equal(Release, other.Release)
        && global::Hyperfluid.Equality.Equal(Since, other.Since)
        && global::Hyperfluid.Equality.Equal(Url, other.Url)
        && global::Hyperfluid.Equality.Equal(VolumeSize, other.VolumeSize)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(By));
        hash.Add(global::Hyperfluid.Equality.Hash(Change));
        hash.Add(global::Hyperfluid.Equality.Hash(Digests));
        hash.Add(global::Hyperfluid.Equality.Hash(ImageDigest));
        hash.Add(global::Hyperfluid.Equality.Hash(Place));
        hash.Add(global::Hyperfluid.Equality.Hash(Ready));
        hash.Add(global::Hyperfluid.Equality.Hash(Release));
        hash.Add(global::Hyperfluid.Equality.Hash(Since));
        hash.Add(global::Hyperfluid.Equality.Hash(Url));
        hash.Add(global::Hyperfluid.Equality.Hash(VolumeSize));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

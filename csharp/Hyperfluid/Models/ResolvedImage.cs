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
/// Image a Git source resolved, after merging the file's <c>[defaults.image]</c>.
/// </summary>
public sealed partial record ResolvedImage
{
    /// <summary>The <c>digest</c> property.</summary>
    [JsonPropertyName("digest")]
    public string? Digest { get; init; }

    /// <summary>
    /// Secret Manager name of the <c>oci_registry_config</c> secret to pull with.
    /// </summary>
    [JsonPropertyName("pullSecret")]
    public string? PullSecret { get; init; }

    /// <summary>The <c>repository</c> property.</summary>
    [JsonPropertyName("repository")]
    public required string Repository { get; init; }

    /// <summary>The <c>tag</c> property.</summary>
    [JsonPropertyName("tag")]
    public string? Tag { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(ResolvedImage? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Digest, other.Digest)
        && global::Hyperfluid.Equality.Equal(PullSecret, other.PullSecret)
        && global::Hyperfluid.Equality.Equal(Repository, other.Repository)
        && global::Hyperfluid.Equality.Equal(Tag, other.Tag)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Digest));
        hash.Add(global::Hyperfluid.Equality.Hash(PullSecret));
        hash.Add(global::Hyperfluid.Equality.Hash(Repository));
        hash.Add(global::Hyperfluid.Equality.Hash(Tag));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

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
/// One image to keep warm in a proxy's cache.
/// </summary>
public sealed partial record MirrorImageBody
{
    /// <summary>
    /// Tag or digest to pre-sync (<c>16</c>, <c>sha256:...</c>).
    /// </summary>
    [JsonPropertyName("reference")]
    public required string Reference { get; init; }

    /// <summary>
    /// Repository path on the upstream (<c>library/postgres</c>).
    /// </summary>
    [JsonPropertyName("repository")]
    public required string Repository { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(MirrorImageBody? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Reference, other.Reference)
        && global::Hyperfluid.Equality.Equal(Repository, other.Repository)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Reference));
        hash.Add(global::Hyperfluid.Equality.Hash(Repository));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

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
/// One field that differs between the live resource and Git.
/// </summary>
public sealed partial record ArgocdFieldChange
{
    /// <summary>The <c>desired</c> property.</summary>
    [JsonPropertyName("desired")]
    public string? Desired { get; init; }

    /// <summary>
    /// Only for Hyperfluid kinds; at most 200 characters.
    /// </summary>
    [JsonPropertyName("live")]
    public string? Live { get; init; }

    /// <summary>
    /// Sanitized path segments (at most 100 characters, 32 deep), never a
    /// joined string.
    /// </summary>
    [JsonPropertyName("path_segments")]
    public required IReadOnlyList<string> PathSegments { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(ArgocdFieldChange? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Desired, other.Desired)
        && global::Hyperfluid.Equality.Equal(Live, other.Live)
        && global::Hyperfluid.Equality.Equal(PathSegments, other.PathSegments)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Desired));
        hash.Add(global::Hyperfluid.Equality.Hash(Live));
        hash.Add(global::Hyperfluid.Equality.Hash(PathSegments));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

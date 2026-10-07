// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>AtlasLocalizedText</c> object.</summary>
public sealed partial record AtlasLocalizedText
{
    /// <summary>The <c>en</c> property.</summary>
    [JsonPropertyName("en")]
    public required string En { get; init; }

    /// <summary>The <c>fr</c> property.</summary>
    [JsonPropertyName("fr")]
    public required string Fr { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(AtlasLocalizedText? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(En, other.En)
        && global::Hyperfluid.Equality.Equal(Fr, other.Fr)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(En));
        hash.Add(global::Hyperfluid.Equality.Hash(Fr));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

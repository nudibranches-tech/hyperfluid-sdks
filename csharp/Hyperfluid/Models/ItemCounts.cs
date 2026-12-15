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
/// How many Spec items the version adds, rewrites and removes.
/// </summary>
public sealed partial record ItemCounts
{
    /// <summary>The <c>added</c> property.</summary>
    [JsonPropertyName("added")]
    public required int Added { get; init; }

    /// <summary>The <c>modified</c> property.</summary>
    [JsonPropertyName("modified")]
    public required int Modified { get; init; }

    /// <summary>The <c>removed</c> property.</summary>
    [JsonPropertyName("removed")]
    public required int Removed { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(ItemCounts? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Added, other.Added)
        && global::Hyperfluid.Equality.Equal(Modified, other.Modified)
        && global::Hyperfluid.Equality.Equal(Removed, other.Removed)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Added));
        hash.Add(global::Hyperfluid.Equality.Hash(Modified));
        hash.Add(global::Hyperfluid.Equality.Hash(Removed));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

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
/// Body of <c>PUT .../placement-groups/defaults</c>: one product at one level.
/// </summary>
public sealed partial record SetPlacementDefaultRequest
{
    /// <summary>
    /// The group, or <c>shared-pool</c>. Null clears the default: the next level
    /// (organization, then platform) applies.
    /// </summary>
    [JsonPropertyName("group")]
    public string? Group { get; init; }

    /// <summary>
    /// Harbor id: a harbor-level default. Absent: organization level.
    /// </summary>
    [JsonPropertyName("harbor")]
    public Guid? Harbor { get; init; }

    /// <summary>The <c>product</c> property.</summary>
    [JsonPropertyName("product")]
    public required PlacementProduct Product { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(SetPlacementDefaultRequest? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Group, other.Group)
        && global::Hyperfluid.Equality.Equal(Harbor, other.Harbor)
        && global::Hyperfluid.Equality.Equal(Product, other.Product)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Group));
        hash.Add(global::Hyperfluid.Equality.Hash(Harbor));
        hash.Add(global::Hyperfluid.Equality.Hash(Product));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

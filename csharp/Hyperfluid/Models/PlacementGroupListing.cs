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
/// The placements an organization may choose, for one harbor and product.
/// </summary>
public sealed partial record PlacementGroupListing
{
    /// <summary>
    /// The asked product takes a tenant choice (D8: virtual machines do,
    /// dev workstations take their defaults only). <c>false</c> without a
    /// product. The console shows its picker only when this is <c>true</c> and
    /// there is more than one option (D5).
    /// </summary>
    [JsonPropertyName("choice_allowed")]
    public required bool ChoiceAllowed { get; init; }

    /// <summary>The <c>default</c> property.</summary>
    [JsonPropertyName("default")]
    public PlacementGroupDefault? Default { get; init; }

    /// <summary>
    /// The shared pool first, then the groups by id.
    /// </summary>
    [JsonPropertyName("items")]
    public required IReadOnlyList<PlacementGroupOption> Items { get; init; }

    /// <summary>The <c>product</c> property.</summary>
    [JsonPropertyName("product")]
    public PlacementProduct? Product { get; init; }

    /// <summary>The <c>spread</c> property.</summary>
    [JsonPropertyName("spread")]
    public required SpreadLevel Spread { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(PlacementGroupListing? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(ChoiceAllowed, other.ChoiceAllowed)
        && global::Hyperfluid.Equality.Equal(Default, other.Default)
        && global::Hyperfluid.Equality.Equal(Items, other.Items)
        && global::Hyperfluid.Equality.Equal(Product, other.Product)
        && global::Hyperfluid.Equality.Equal(Spread, other.Spread)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(ChoiceAllowed));
        hash.Add(global::Hyperfluid.Equality.Hash(Default));
        hash.Add(global::Hyperfluid.Equality.Hash(Items));
        hash.Add(global::Hyperfluid.Equality.Hash(Product));
        hash.Add(global::Hyperfluid.Equality.Hash(Spread));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

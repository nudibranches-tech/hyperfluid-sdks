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
/// The platform's runner sizing catalog.
/// </summary>
public sealed partial record RunnerFlavorCatalogResponse
{
    /// <summary>The <c>custom_bounds</c> property.</summary>
    [JsonPropertyName("custom_bounds")]
    public required CustomFlavorBoundsDto CustomBounds { get; init; }

    /// <summary>The <c>default_flavor</c> property.</summary>
    [JsonPropertyName("default_flavor")]
    public required RunnerFlavorName DefaultFlavor { get; init; }

    /// <summary>The <c>flavors</c> property.</summary>
    [JsonPropertyName("flavors")]
    public required IReadOnlyList<RunnerFlavorCatalogEntry> Flavors { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(RunnerFlavorCatalogResponse? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(CustomBounds, other.CustomBounds)
        && global::Hyperfluid.Equality.Equal(DefaultFlavor, other.DefaultFlavor)
        && global::Hyperfluid.Equality.Equal(Flavors, other.Flavors)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(CustomBounds));
        hash.Add(global::Hyperfluid.Equality.Hash(DefaultFlavor));
        hash.Add(global::Hyperfluid.Equality.Hash(Flavors));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

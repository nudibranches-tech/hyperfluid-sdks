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
/// What the Yggdrasil UI ships, parsed from its <c>tokens.css</c> ([<c>values::StyleDefaults::shipped</c>]).
/// </summary>
public sealed partial record StyleDefaults
{
    /// <summary>The <c>colors</c> property.</summary>
    [JsonPropertyName("colors")]
    public required IReadOnlyDictionary<string, string> Colors { get; init; }

    /// <summary>The <c>density_pct</c> property.</summary>
    [JsonPropertyName("density_pct")]
    public required int DensityPct { get; init; }

    /// <summary>The <c>font_stack</c> property.</summary>
    [JsonPropertyName("font_stack")]
    public required string FontStack { get; init; }

    /// <summary>The <c>radius_px</c> property.</summary>
    [JsonPropertyName("radius_px")]
    public required int RadiusPx { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(StyleDefaults? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Colors, other.Colors)
        && global::Hyperfluid.Equality.Equal(DensityPct, other.DensityPct)
        && global::Hyperfluid.Equality.Equal(FontStack, other.FontStack)
        && global::Hyperfluid.Equality.Equal(RadiusPx, other.RadiusPx)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Colors));
        hash.Add(global::Hyperfluid.Equality.Hash(DensityPct));
        hash.Add(global::Hyperfluid.Equality.Hash(FontStack));
        hash.Add(global::Hyperfluid.Equality.Hash(RadiusPx));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

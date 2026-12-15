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
/// The fixed output of increment 1, scaled in the page.
/// </summary>
public sealed partial record BluewarpOutput
{
    /// <summary>The <c>fps</c> property.</summary>
    [JsonPropertyName("fps")]
    public required int Fps { get; init; }

    /// <summary>The <c>height</c> property.</summary>
    [JsonPropertyName("height")]
    public required int Height { get; init; }

    /// <summary>The <c>width</c> property.</summary>
    [JsonPropertyName("width")]
    public required int Width { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(BluewarpOutput? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Fps, other.Fps)
        && global::Hyperfluid.Equality.Equal(Height, other.Height)
        && global::Hyperfluid.Equality.Equal(Width, other.Width)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Fps));
        hash.Add(global::Hyperfluid.Equality.Hash(Height));
        hash.Add(global::Hyperfluid.Equality.Hash(Width));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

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
/// The screen (and the element of it) a comment points at; neither for a comment on the whole app
/// ("add a success screen", "make the buttons green").
/// </summary>
public sealed partial record DraftFocus
{
    /// <summary>
    /// The element of the screen as the sketch names it (<c>field:freezer</c>, <c>action:create</c>).
    /// </summary>
    [JsonPropertyName("element")]
    public string? Element { get; init; }

    /// <summary>
    /// The id of a Screen of the current draft (<c>s2</c>); absent for the whole app.
    /// </summary>
    [JsonPropertyName("screen")]
    public string? Screen { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(DraftFocus? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Element, other.Element)
        && global::Hyperfluid.Equality.Equal(Screen, other.Screen)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Element));
        hash.Add(global::Hyperfluid.Equality.Hash(Screen));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

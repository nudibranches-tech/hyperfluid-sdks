// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>JourneyStep</c> object.</summary>
public sealed partial record JourneyStep
{
    /// <summary>
    /// <c>create</c>, <c>update</c> or a transition of the Screen's entity.
    /// </summary>
    [JsonPropertyName("action")]
    public string? Action { get; init; }

    /// <summary>
    /// The Example that proves the step.
    /// </summary>
    [JsonPropertyName("example")]
    public string? Example { get; init; }

    /// <summary>The <c>need</c> property.</summary>
    [JsonPropertyName("need")]
    public string? Need { get; init; }

    /// <summary>The <c>screen</c> property.</summary>
    [JsonPropertyName("screen")]
    public string? Screen { get; init; }

    /// <summary>The <c>text</c> property.</summary>
    [JsonPropertyName("text")]
    public required string Text { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(JourneyStep? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Action, other.Action)
        && global::Hyperfluid.Equality.Equal(Example, other.Example)
        && global::Hyperfluid.Equality.Equal(Need, other.Need)
        && global::Hyperfluid.Equality.Equal(Screen, other.Screen)
        && global::Hyperfluid.Equality.Equal(Text, other.Text)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Action));
        hash.Add(global::Hyperfluid.Equality.Hash(Example));
        hash.Add(global::Hyperfluid.Equality.Hash(Need));
        hash.Add(global::Hyperfluid.Equality.Hash(Screen));
        hash.Add(global::Hyperfluid.Equality.Hash(Text));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

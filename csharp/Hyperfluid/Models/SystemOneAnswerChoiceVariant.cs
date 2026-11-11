// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>SystemOneAnswerChoiceVariant</c> object.</summary>
public sealed partial record SystemOneAnswerChoiceVariant
{
    /// <summary>
    /// The most probable choice name (the first one on a tie).
    /// </summary>
    [JsonPropertyName("choice")]
    public required string Choice { get; init; }

    /// <summary>The <c>confidence</c> property.</summary>
    [JsonPropertyName("confidence")]
    public required double Confidence { get; init; }

    /// <summary>
    /// Every choice of the question, keyed by name, summing to 1.
    /// </summary>
    [JsonPropertyName("probabilities")]
    public required IReadOnlyDictionary<string, double> Probabilities { get; init; }

    /// <summary>The <c>type</c> property.</summary>
    [JsonPropertyName("type")]
    public string Type { get; init; } = "choice";

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(SystemOneAnswerChoiceVariant? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Choice, other.Choice)
        && global::Hyperfluid.Equality.Equal(Confidence, other.Confidence)
        && global::Hyperfluid.Equality.Equal(Probabilities, other.Probabilities)
        && global::Hyperfluid.Equality.Equal(Type, other.Type)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Choice));
        hash.Add(global::Hyperfluid.Equality.Hash(Confidence));
        hash.Add(global::Hyperfluid.Equality.Hash(Probabilities));
        hash.Add(global::Hyperfluid.Equality.Hash(Type));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

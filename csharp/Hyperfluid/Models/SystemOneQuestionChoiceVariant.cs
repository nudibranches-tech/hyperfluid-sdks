// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>SystemOneQuestionChoiceVariant</c> object.</summary>
public sealed partial record SystemOneQuestionChoiceVariant
{
    /// <summary>
    /// Choice name → description of when it applies (<c>null</c>: the name alone).
    /// </summary>
    [JsonPropertyName("criteria")]
    public IReadOnlyDictionary<string, JsonNode>? Criteria { get; init; }

    /// <summary>The <c>instructions</c> property.</summary>
    [JsonPropertyName("instructions")]
    public JsonNode? Instructions { get; init; }

    /// <summary>The <c>type</c> property.</summary>
    [JsonPropertyName("type")]
    public string Type { get; init; } = "choice";

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(SystemOneQuestionChoiceVariant? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Criteria, other.Criteria)
        && global::Hyperfluid.Equality.Equal(Instructions, other.Instructions)
        && global::Hyperfluid.Equality.Equal(Type, other.Type)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Criteria));
        hash.Add(global::Hyperfluid.Equality.Hash(Instructions));
        hash.Add(global::Hyperfluid.Equality.Hash(Type));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

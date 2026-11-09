// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>DecisionUsage</c> object.</summary>
public sealed partial record DecisionUsage
{
    /// <summary>The <c>decisions</c> property.</summary>
    [JsonPropertyName("decisions")]
    public required int Decisions { get; init; }

    /// <summary>The <c>prompt_tokens</c> property.</summary>
    [JsonPropertyName("prompt_tokens")]
    public required long PromptTokens { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(DecisionUsage? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Decisions, other.Decisions)
        && global::Hyperfluid.Equality.Equal(PromptTokens, other.PromptTokens)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Decisions));
        hash.Add(global::Hyperfluid.Equality.Hash(PromptTokens));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

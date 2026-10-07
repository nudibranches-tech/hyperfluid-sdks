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
/// What the agent may spend answering one question. Both unset means the
/// runtime derives them from the serving's advertised context window.
/// </summary>
public sealed partial record AiAgentBudgetsDto
{
    /// <summary>
    /// Completion tokens per turn.
    /// </summary>
    [JsonPropertyName("max_completion_tokens")]
    public int? MaxCompletionTokens { get; init; }

    /// <summary>
    /// Tool-call round-trips per question (runtime default 10).
    /// </summary>
    [JsonPropertyName("max_turns")]
    public int? MaxTurns { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(AiAgentBudgetsDto? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(MaxCompletionTokens, other.MaxCompletionTokens)
        && global::Hyperfluid.Equality.Equal(MaxTurns, other.MaxTurns)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(MaxCompletionTokens));
        hash.Add(global::Hyperfluid.Equality.Hash(MaxTurns));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

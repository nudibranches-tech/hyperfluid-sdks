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
/// Decision models the agent consults (decision-models.md section 6.2).
/// </summary>
/// <remarks>
/// <c>routing</c> is accepted on a routing agent only, <c>grounding</c> on an agent that can
/// retrieve content (<c>search</c> or <c>query</c>). A threshold left out is the runtime's
/// constant (routing 0.80, grounding 0.50) and is never filled in here.
/// </remarks>
public sealed partial record AiAgentDecisionsDto
{
    /// <summary>The <c>grounding</c> property.</summary>
    [JsonPropertyName("grounding")]
    public AgentDecisionUseDto? Grounding { get; init; }

    /// <summary>The <c>routing</c> property.</summary>
    [JsonPropertyName("routing")]
    public AgentDecisionUseDto? Routing { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(AiAgentDecisionsDto? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Grounding, other.Grounding)
        && global::Hyperfluid.Equality.Equal(Routing, other.Routing)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Grounding));
        hash.Add(global::Hyperfluid.Equality.Hash(Routing));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

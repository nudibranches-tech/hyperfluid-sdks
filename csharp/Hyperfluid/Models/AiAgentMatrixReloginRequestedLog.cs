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
/// Audit payload for a Matrix re-login request on an AI agent. The actor is the
/// enclosing request's <c>oauth_id</c>.
/// </summary>
public sealed partial record AiAgentMatrixReloginRequestedLog
{
    /// <summary>
    /// The agent's object name (<c>AiAgent</c> CR).
    /// </summary>
    [JsonPropertyName("agent")]
    public required string Agent { get; init; }

    /// <summary>The <c>ai_agent_id</c> property.</summary>
    [JsonPropertyName("ai_agent_id")]
    public required Guid AiAgentId { get; init; }

    /// <summary>
    /// The secrets the gateway is given again: the bot's password and its
    /// recovery key.
    /// </summary>
    [JsonPropertyName("secret_ids")]
    public required IReadOnlyList<Guid> SecretIds { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(AiAgentMatrixReloginRequestedLog? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Agent, other.Agent)
        && global::Hyperfluid.Equality.Equal(AiAgentId, other.AiAgentId)
        && global::Hyperfluid.Equality.Equal(SecretIds, other.SecretIds)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Agent));
        hash.Add(global::Hyperfluid.Equality.Hash(AiAgentId));
        hash.Add(global::Hyperfluid.Equality.Hash(SecretIds));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

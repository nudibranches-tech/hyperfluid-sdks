// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>AskAiAgentResponse</c> object.</summary>
public sealed partial record AskAiAgentResponse
{
    /// <summary>
    /// The agent's answer, plain text.
    /// </summary>
    [JsonPropertyName("answer")]
    public required string Answer { get; init; }

    /// <summary>
    /// The conversation this answer belongs to — either the id the caller sent, or
    /// a freshly minted one. Echoed so a client that did not supply one still ends
    /// up with a conversation it can continue, and so the id format has a single
    /// authority rather than every caller inventing its own.
    /// </summary>
    [JsonPropertyName("session_id")]
    public required Guid SessionId { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(AskAiAgentResponse? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Answer, other.Answer)
        && global::Hyperfluid.Equality.Equal(SessionId, other.SessionId)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Answer));
        hash.Add(global::Hyperfluid.Equality.Hash(SessionId));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

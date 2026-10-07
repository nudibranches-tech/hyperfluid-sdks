// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>AskAiAgentRequest</c> object.</summary>
public sealed partial record AskAiAgentRequest
{
    /// <summary>
    /// Natural-language question for the agent.
    /// </summary>
    [JsonPropertyName("question")]
    public required string Question { get; init; }

    /// <summary>
    /// Conversation this question belongs to, so the agent can answer with the
    /// history of the exchange rather than treating every message as the first.
    /// </summary>
    /// <remarks>
    /// <para>
    /// Omit it to start a new conversation — the response carries the id that was
    /// minted, and sending it back on the next question continues the thread. Mail
    /// needs no equivalent: it derives its conversation from the message headers.
    /// </para>
    /// <para>
    /// This id IS the conversation's key: the same value comes back from
    /// <c>GET …/sessions</c> and addresses the transcript and delete routes. Typed as a
    /// <c>Uuid</c> so a value the read routes could not accept is rejected here rather
    /// than reaching the agent.
    /// </para>
    /// </remarks>
    [JsonPropertyName("session_id")]
    public Guid? SessionId { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(AskAiAgentRequest? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Question, other.Question)
        && global::Hyperfluid.Equality.Equal(SessionId, other.SessionId)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Question));
        hash.Add(global::Hyperfluid.Equality.Hash(SessionId));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

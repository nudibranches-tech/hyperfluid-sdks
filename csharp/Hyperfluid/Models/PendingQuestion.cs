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
/// One opencode question request that is CURRENTLY pending (awaiting the
/// user's answers), normalized like <c>PendingPermission</c>. The list endpoint
/// returns ALL pending requests across ALL sessions of the workstation so the
/// browser can reconcile prompts it never saw on the socket.
/// </summary>
public sealed partial record PendingQuestion
{
    /// <summary>
    /// The asking tool call's id (<c>call_...</c>); matches the message part's
    /// <c>call_id</c> so the UI can render the prompt inline in the thread.
    /// </summary>
    [JsonPropertyName("call_id")]
    public string? CallId { get; init; }

    /// <summary>
    /// Opencode question request id (<c>que_...</c>); reply via the
    /// <c>.../questions/{rid}/reply</c> route.
    /// </summary>
    [JsonPropertyName("id")]
    public required string Id { get; init; }

    /// <summary>
    /// Message the asking <c>question</c> tool call belongs to (<c>msg_...</c>), when
    /// opencode linked the request to a tool call.
    /// </summary>
    [JsonPropertyName("message_id")]
    public string? MessageId { get; init; }

    /// <summary>
    /// The questions to put to the user, in order.
    /// </summary>
    [JsonPropertyName("questions")]
    public required IReadOnlyList<QuestionInfo> Questions { get; init; }

    /// <summary>
    /// Opencode session id (<c>ses_...</c>) the request belongs to.
    /// </summary>
    [JsonPropertyName("session_id")]
    public required string SessionId { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(PendingQuestion? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(CallId, other.CallId)
        && global::Hyperfluid.Equality.Equal(Id, other.Id)
        && global::Hyperfluid.Equality.Equal(MessageId, other.MessageId)
        && global::Hyperfluid.Equality.Equal(Questions, other.Questions)
        && global::Hyperfluid.Equality.Equal(SessionId, other.SessionId)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(CallId));
        hash.Add(global::Hyperfluid.Equality.Hash(Id));
        hash.Add(global::Hyperfluid.Equality.Hash(MessageId));
        hash.Add(global::Hyperfluid.Equality.Hash(Questions));
        hash.Add(global::Hyperfluid.Equality.Hash(SessionId));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

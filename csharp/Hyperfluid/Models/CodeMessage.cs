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
/// A message of the session's conversation: opencode's, normalized, plus who
/// sent it. <c>author</c> is absent on assistant messages and on user messages the
/// console did not send (a slash command, a terminal client).
/// </summary>
public sealed partial record CodeMessage
{
    /// <summary>
    /// Whether opencode marked the message finished (<c>info.time.completed</c>).
    /// <c>false</c> on the assistant message of a turn still streaming — the UI
    /// uses this to decide which message hosts the live thinking indicator,
    /// so a follow-up send can't briefly animate the PREVIOUS turn's message.
    /// </summary>
    [JsonPropertyName("completed")]
    public required bool Completed { get; init; }

    /// <summary>
    /// ISO-8601 time the message was finished, once it is.
    /// </summary>
    [JsonPropertyName("completed_at")]
    public string? CompletedAt { get; init; }

    /// <summary>
    /// Concatenated text of every <c>text</c> part, in order.
    /// </summary>
    [JsonPropertyName("content")]
    public required string Content { get; init; }

    /// <summary>
    /// Cost in USD for the turn, if reported.
    /// </summary>
    [JsonPropertyName("cost")]
    public double? Cost { get; init; }

    /// <summary>
    /// ISO-8601 timestamp derived from opencode's <c>info.time.created</c> (epoch ms).
    /// </summary>
    [JsonPropertyName("created_at")]
    public required string CreatedAt { get; init; }

    /// <summary>
    /// Human-readable failure of the turn, when opencode aborted it
    /// (<c>info.error</c>, e.g. a provider rejecting the API key). The UI renders it
    /// as an error callout in the assistant bubble — without this, a failed
    /// turn shows as an EMPTY assistant message and looks like a mystery
    /// instead of an actionable error.
    /// </summary>
    [JsonPropertyName("error")]
    public string? Error { get; init; }

    /// <summary>
    /// Opencode message id (<c>msg_...</c>).
    /// </summary>
    [JsonPropertyName("id")]
    public required string Id { get; init; }

    /// <summary>
    /// The user stopped the turn while this message was written.
    /// </summary>
    [JsonPropertyName("interrupted")]
    public bool? Interrupted { get; init; }

    /// <summary>
    /// Ordered agentic parts: prose, reasoning, tool calls, patches.
    /// </summary>
    [JsonPropertyName("parts")]
    public required IReadOnlyList<MessagePart> Parts { get; init; }

    /// <summary>The <c>retry</c> property.</summary>
    [JsonPropertyName("retry")]
    public MessageRetry? Retry { get; init; }

    /// <summary>The <c>role</c> property.</summary>
    [JsonPropertyName("role")]
    public required MessageRole Role { get; init; }

    /// <summary>The <c>session_id</c> property.</summary>
    [JsonPropertyName("session_id")]
    public required string SessionId { get; init; }

    /// <summary>
    /// Total tokens for the turn, if opencode reported a step-finish.
    /// </summary>
    [JsonPropertyName("tokens")]
    public int? Tokens { get; init; }

    /// <summary>The <c>author</c> property.</summary>
    [JsonPropertyName("author")]
    public CodeMessageAuthor? Author { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(CodeMessage? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Completed, other.Completed)
        && global::Hyperfluid.Equality.Equal(CompletedAt, other.CompletedAt)
        && global::Hyperfluid.Equality.Equal(Content, other.Content)
        && global::Hyperfluid.Equality.Equal(Cost, other.Cost)
        && global::Hyperfluid.Equality.Equal(CreatedAt, other.CreatedAt)
        && global::Hyperfluid.Equality.Equal(Error, other.Error)
        && global::Hyperfluid.Equality.Equal(Id, other.Id)
        && global::Hyperfluid.Equality.Equal(Interrupted, other.Interrupted)
        && global::Hyperfluid.Equality.Equal(Parts, other.Parts)
        && global::Hyperfluid.Equality.Equal(Retry, other.Retry)
        && global::Hyperfluid.Equality.Equal(Role, other.Role)
        && global::Hyperfluid.Equality.Equal(SessionId, other.SessionId)
        && global::Hyperfluid.Equality.Equal(Tokens, other.Tokens)
        && global::Hyperfluid.Equality.Equal(Author, other.Author)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Completed));
        hash.Add(global::Hyperfluid.Equality.Hash(CompletedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(Content));
        hash.Add(global::Hyperfluid.Equality.Hash(Cost));
        hash.Add(global::Hyperfluid.Equality.Hash(CreatedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(Error));
        hash.Add(global::Hyperfluid.Equality.Hash(Id));
        hash.Add(global::Hyperfluid.Equality.Hash(Interrupted));
        hash.Add(global::Hyperfluid.Equality.Hash(Parts));
        hash.Add(global::Hyperfluid.Equality.Hash(Retry));
        hash.Add(global::Hyperfluid.Equality.Hash(Role));
        hash.Add(global::Hyperfluid.Equality.Hash(SessionId));
        hash.Add(global::Hyperfluid.Equality.Hash(Tokens));
        hash.Add(global::Hyperfluid.Equality.Hash(Author));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

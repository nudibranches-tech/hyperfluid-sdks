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
/// Mail activity counters as reported by the agent runtime. In-memory on the
/// pod: they reset on restart (persistent activity is a later milestone).
/// </summary>
public sealed partial record AiAgentMailStatsResponse
{
    /// <summary>
    /// Whether the runtime has the mail interface configured.
    /// </summary>
    [JsonPropertyName("enabled")]
    public required bool Enabled { get; init; }

    /// <summary>
    /// Messages that could not be handled: an error reply, or a reply given up on
    /// after its send failed repeatedly. NOT incremented while a reply is still
    /// being retried — see <c>undelivered</c> for that.
    /// </summary>
    [JsonPropertyName("errors")]
    public required long Errors { get; init; }

    /// <summary>
    /// Messages dropped by the sender allowlist.
    /// </summary>
    [JsonPropertyName("ignored_senders")]
    public required long IgnoredSenders { get; init; }

    /// <summary>
    /// RFC3339 timestamp of the last successful reply.
    /// </summary>
    [JsonPropertyName("last_reply_at")]
    public string? LastReplyAt { get; init; }

    /// <summary>
    /// Messages fetched and processed, whatever the outcome.
    /// </summary>
    [JsonPropertyName("received")]
    public required long Received { get; init; }

    /// <summary>
    /// Answers emailed back.
    /// </summary>
    [JsonPropertyName("replied")]
    public required long Replied { get; init; }

    /// <summary>
    /// Replies generated but not yet delivered, waiting on a send that keeps
    /// failing. A gauge, not a counter: it returns to zero when they go out or are
    /// given up on (at which point <c>errors</c> counts one).
    /// </summary>
    /// <remarks>
    /// <c>serde(default)</c> so a console talking to an agent from before this field
    /// existed — mid-rollout — reads zero instead of failing the whole response.
    /// </remarks>
    [JsonPropertyName("undelivered")]
    public long? Undelivered { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(AiAgentMailStatsResponse? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Enabled, other.Enabled)
        && global::Hyperfluid.Equality.Equal(Errors, other.Errors)
        && global::Hyperfluid.Equality.Equal(IgnoredSenders, other.IgnoredSenders)
        && global::Hyperfluid.Equality.Equal(LastReplyAt, other.LastReplyAt)
        && global::Hyperfluid.Equality.Equal(Received, other.Received)
        && global::Hyperfluid.Equality.Equal(Replied, other.Replied)
        && global::Hyperfluid.Equality.Equal(Undelivered, other.Undelivered)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Enabled));
        hash.Add(global::Hyperfluid.Equality.Hash(Errors));
        hash.Add(global::Hyperfluid.Equality.Hash(IgnoredSenders));
        hash.Add(global::Hyperfluid.Equality.Hash(LastReplyAt));
        hash.Add(global::Hyperfluid.Equality.Hash(Received));
        hash.Add(global::Hyperfluid.Equality.Hash(Replied));
        hash.Add(global::Hyperfluid.Equality.Hash(Undelivered));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

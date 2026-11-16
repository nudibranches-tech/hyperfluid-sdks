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
/// The Slack channel: a per-agent Slack app in Socket Mode, created from
/// <c>GET …/channels/slack/manifest</c>.
/// </summary>
public sealed partial record AiAgentSlackChannelConfig
{
    /// <summary>
    /// Channel ids (<c>C…</c>, <c>G…</c>) the bot answers in.
    /// </summary>
    [JsonPropertyName("allowed_channels")]
    public IReadOnlyList<string>? AllowedChannels { get; init; }

    /// <summary>
    /// User ids (<c>U…</c>, <c>W…</c>) the bot answers.
    /// </summary>
    [JsonPropertyName("allowed_users")]
    public IReadOnlyList<string>? AllowedUsers { get; init; }

    /// <summary>
    /// Id of a <c>plaintext</c> secret holding the app-level token (<c>xapp-…</c>, scope
    /// <c>connections:write</c>). Required.
    /// </summary>
    [JsonPropertyName("app_token_secret_id")]
    public Guid? AppTokenSecretId { get; init; }

    /// <summary>
    /// Id of a <c>plaintext</c> secret holding the bot token (<c>xoxb-…</c>). Required.
    /// </summary>
    [JsonPropertyName("bot_token_secret_id")]
    public Guid? BotTokenSecretId { get; init; }

    /// <summary>
    /// Answer direct messages; takes effect only with <c>allowed_users</c>. Absent: off.
    /// </summary>
    [JsonPropertyName("direct_messages")]
    public bool? DirectMessages { get; init; }

    /// <summary>
    /// The workspace id (<c>T0123…</c>). Required: every other workspace is dropped.
    /// </summary>
    [JsonPropertyName("team_id")]
    public string? TeamId { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(AiAgentSlackChannelConfig? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(AllowedChannels, other.AllowedChannels)
        && global::Hyperfluid.Equality.Equal(AllowedUsers, other.AllowedUsers)
        && global::Hyperfluid.Equality.Equal(AppTokenSecretId, other.AppTokenSecretId)
        && global::Hyperfluid.Equality.Equal(BotTokenSecretId, other.BotTokenSecretId)
        && global::Hyperfluid.Equality.Equal(DirectMessages, other.DirectMessages)
        && global::Hyperfluid.Equality.Equal(TeamId, other.TeamId)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(AllowedChannels));
        hash.Add(global::Hyperfluid.Equality.Hash(AllowedUsers));
        hash.Add(global::Hyperfluid.Equality.Hash(AppTokenSecretId));
        hash.Add(global::Hyperfluid.Equality.Hash(BotTokenSecretId));
        hash.Add(global::Hyperfluid.Equality.Hash(DirectMessages));
        hash.Add(global::Hyperfluid.Equality.Hash(TeamId));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

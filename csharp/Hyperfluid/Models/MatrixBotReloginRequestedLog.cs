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
/// Audit payload for a Matrix re-login request on an organization's alert bot
/// (ADR-0069). The actor is the enclosing request's <c>oauth_id</c>.
/// </summary>
public sealed partial record MatrixBotReloginRequestedLog
{
    /// <summary>
    /// The bot's display name.
    /// </summary>
    [JsonPropertyName("bot")]
    public required string Bot { get; init; }

    /// <summary>The <c>bot_id</c> property.</summary>
    [JsonPropertyName("bot_id")]
    public required Guid BotId { get; init; }

    /// <summary>
    /// The secrets the notifier is given again: the bot's password and its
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
    public bool Equals(MatrixBotReloginRequestedLog? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Bot, other.Bot)
        && global::Hyperfluid.Equality.Equal(BotId, other.BotId)
        && global::Hyperfluid.Equality.Equal(SecretIds, other.SecretIds)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Bot));
        hash.Add(global::Hyperfluid.Equality.Hash(BotId));
        hash.Add(global::Hyperfluid.Equality.Hash(SecretIds));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

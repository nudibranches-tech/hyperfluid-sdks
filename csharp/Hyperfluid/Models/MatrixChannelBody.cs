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
/// The bot and room a Matrix channel write names. <c>room</c> is a room id (<c>!…</c>) or an alias
/// (<c>#…</c>): an alias is resolved through the bot, and only the id is stored.
/// </summary>
public sealed partial record MatrixChannelBody
{
    /// <summary>The <c>bot_id</c> property.</summary>
    [JsonPropertyName("bot_id")]
    public required Guid BotId { get; init; }

    /// <summary>The <c>room</c> property.</summary>
    [JsonPropertyName("room")]
    public required string Room { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(MatrixChannelBody? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(BotId, other.BotId)
        && global::Hyperfluid.Equality.Equal(Room, other.Room)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(BotId));
        hash.Add(global::Hyperfluid.Equality.Hash(Room));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

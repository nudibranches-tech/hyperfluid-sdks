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
/// The bot and room of a Matrix channel.
/// </summary>
public sealed partial record MatrixChannelDto
{
    /// <summary>The <c>bot_id</c> property.</summary>
    [JsonPropertyName("bot_id")]
    public required Guid BotId { get; init; }

    /// <summary>
    /// The bot's display name, <c>None</c> for a bot that no longer exists.
    /// </summary>
    [JsonPropertyName("bot_name")]
    public string? BotName { get; init; }

    /// <summary>
    /// The room id the alerts are posted to.
    /// </summary>
    [JsonPropertyName("room_id")]
    public required string RoomId { get; init; }

    /// <summary>
    /// The alias the room was named by, when it was, for display.
    /// </summary>
    [JsonPropertyName("room_label")]
    public string? RoomLabel { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(MatrixChannelDto? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(BotId, other.BotId)
        && global::Hyperfluid.Equality.Equal(BotName, other.BotName)
        && global::Hyperfluid.Equality.Equal(RoomId, other.RoomId)
        && global::Hyperfluid.Equality.Equal(RoomLabel, other.RoomLabel)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(BotId));
        hash.Add(global::Hyperfluid.Equality.Hash(BotName));
        hash.Add(global::Hyperfluid.Equality.Hash(RoomId));
        hash.Add(global::Hyperfluid.Equality.Hash(RoomLabel));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

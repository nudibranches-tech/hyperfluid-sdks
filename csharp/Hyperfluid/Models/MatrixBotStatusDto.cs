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
/// What the operator reports about the bot's notifier, read live from its custom resource.
/// </summary>
public sealed partial record MatrixBotStatusDto
{
    /// <summary>
    /// The Matrix device the bot lives on, once its first login completed.
    /// </summary>
    [JsonPropertyName("device_id")]
    public string? DeviceId { get; init; }

    /// <summary>The <c>last_event_at</c> property.</summary>
    [JsonPropertyName("last_event_at")]
    public DateTimeOffset? LastEventAt { get; init; }

    /// <summary>
    /// What the phase is about; names the action when a re-login is needed.
    /// </summary>
    [JsonPropertyName("message")]
    public string? Message { get; init; }

    /// <summary>The <c>phase</c> property.</summary>
    [JsonPropertyName("phase")]
    public required MatrixBotPhase Phase { get; init; }

    /// <summary>
    /// A re-login request is being served.
    /// </summary>
    [JsonPropertyName("relogin_pending")]
    public required bool ReloginPending { get; init; }

    /// <summary>
    /// The session ended: <c>POST …/relogin</c> makes the bot log in again.
    /// </summary>
    [JsonPropertyName("relogin_required")]
    public required bool ReloginRequired { get; init; }

    /// <summary>
    /// The rooms the bot's channels name, and where the bot stands in each.
    /// </summary>
    [JsonPropertyName("rooms")]
    public required IReadOnlyList<MatrixBotRoomDto> Rooms { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(MatrixBotStatusDto? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(DeviceId, other.DeviceId)
        && global::Hyperfluid.Equality.Equal(LastEventAt, other.LastEventAt)
        && global::Hyperfluid.Equality.Equal(Message, other.Message)
        && global::Hyperfluid.Equality.Equal(Phase, other.Phase)
        && global::Hyperfluid.Equality.Equal(ReloginPending, other.ReloginPending)
        && global::Hyperfluid.Equality.Equal(ReloginRequired, other.ReloginRequired)
        && global::Hyperfluid.Equality.Equal(Rooms, other.Rooms)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(DeviceId));
        hash.Add(global::Hyperfluid.Equality.Hash(LastEventAt));
        hash.Add(global::Hyperfluid.Equality.Hash(Message));
        hash.Add(global::Hyperfluid.Equality.Hash(Phase));
        hash.Add(global::Hyperfluid.Equality.Hash(ReloginPending));
        hash.Add(global::Hyperfluid.Equality.Hash(ReloginRequired));
        hash.Add(global::Hyperfluid.Equality.Hash(Rooms));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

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
/// One channel's state: <c>configured</c> is the block present AND its interface
/// listed; the rest is <c>status.channels.&lt;channel&gt;</c> as the operator stored it.
/// </summary>
public sealed partial record AiAgentChannelStateDto
{
    /// <summary>The <c>configured</c> property.</summary>
    [JsonPropertyName("configured")]
    public required bool Configured { get; init; }

    /// <summary>
    /// Matrix only: the device the bot lives on.
    /// </summary>
    [JsonPropertyName("device_id")]
    public string? DeviceId { get; init; }

    /// <summary>
    /// The bot's identity on the network (MXID, <c>&lt;bot user&gt;@&lt;team&gt;</c>…), once known.
    /// </summary>
    [JsonPropertyName("identity")]
    public string? Identity { get; init; }

    /// <summary>The <c>last_event_at</c> property.</summary>
    [JsonPropertyName("last_event_at")]
    public DateTimeOffset? LastEventAt { get; init; }

    /// <summary>The <c>message</c> property.</summary>
    [JsonPropertyName("message")]
    public string? Message { get; init; }

    /// <summary>The <c>phase</c> property.</summary>
    [JsonPropertyName("phase")]
    public AiAgentChannelPhaseDto? Phase { get; init; }

    /// <summary>
    /// The state below answers the agent's current spec: the operator has
    /// reconciled it, and the channel gateway runs the configuration rendered for
    /// it (or the operator decided this channel's state itself, e.g. refused it).
    /// Until then <c>phase</c> may describe the configuration from before the last
    /// write. Wait for this, then read <c>phase</c>.
    /// </summary>
    [JsonPropertyName("settled")]
    public required bool Settled { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(AiAgentChannelStateDto? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Configured, other.Configured)
        && global::Hyperfluid.Equality.Equal(DeviceId, other.DeviceId)
        && global::Hyperfluid.Equality.Equal(Identity, other.Identity)
        && global::Hyperfluid.Equality.Equal(LastEventAt, other.LastEventAt)
        && global::Hyperfluid.Equality.Equal(Message, other.Message)
        && global::Hyperfluid.Equality.Equal(Phase, other.Phase)
        && global::Hyperfluid.Equality.Equal(Settled, other.Settled)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Configured));
        hash.Add(global::Hyperfluid.Equality.Hash(DeviceId));
        hash.Add(global::Hyperfluid.Equality.Hash(Identity));
        hash.Add(global::Hyperfluid.Equality.Hash(LastEventAt));
        hash.Add(global::Hyperfluid.Equality.Hash(Message));
        hash.Add(global::Hyperfluid.Equality.Hash(Phase));
        hash.Add(global::Hyperfluid.Equality.Hash(Settled));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

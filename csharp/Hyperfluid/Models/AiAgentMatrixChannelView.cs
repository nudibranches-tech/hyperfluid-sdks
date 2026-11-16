// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>AiAgentMatrixChannelView</c> object.</summary>
public sealed partial record AiAgentMatrixChannelView
{
    /// <summary>The <c>config</c> property.</summary>
    [JsonPropertyName("config")]
    public AiAgentMatrixChannelConfig? Config { get; init; }

    /// <summary>
    /// A re-login was requested and the bot has not reconnected since.
    /// </summary>
    [JsonPropertyName("relogin_pending")]
    public required bool ReloginPending { get; init; }

    /// <summary>
    /// The bot's session ended after its first device and logging in again needs
    /// a request: <c>POST …/channels/matrix/relogin</c>.
    /// </summary>
    [JsonPropertyName("relogin_required")]
    public required bool ReloginRequired { get; init; }

    /// <summary>The <c>state</c> property.</summary>
    [JsonPropertyName("state")]
    public required AiAgentChannelStateDto State { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(AiAgentMatrixChannelView? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Config, other.Config)
        && global::Hyperfluid.Equality.Equal(ReloginPending, other.ReloginPending)
        && global::Hyperfluid.Equality.Equal(ReloginRequired, other.ReloginRequired)
        && global::Hyperfluid.Equality.Equal(State, other.State)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Config));
        hash.Add(global::Hyperfluid.Equality.Hash(ReloginPending));
        hash.Add(global::Hyperfluid.Equality.Hash(ReloginRequired));
        hash.Add(global::Hyperfluid.Equality.Hash(State));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

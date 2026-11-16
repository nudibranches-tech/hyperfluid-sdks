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
/// Every chat channel of an agent, what every channel route returns.
/// </summary>
public sealed partial record AiAgentChannelsResponse
{
    /// <summary>
    /// The chat channels may drive general <c>hfctl</c> (set through <c>PATCH</c> on the agent).
    /// </summary>
    [JsonPropertyName("allow_platform_tools")]
    public required bool AllowPlatformTools { get; init; }

    /// <summary>The <c>channel_limits</c> property.</summary>
    [JsonPropertyName("channel_limits")]
    public AiAgentChannelLimitsDto? ChannelLimits { get; init; }

    /// <summary>The <c>discord</c> property.</summary>
    [JsonPropertyName("discord")]
    public required AiAgentDiscordChannelView Discord { get; init; }

    /// <summary>The <c>matrix</c> property.</summary>
    [JsonPropertyName("matrix")]
    public required AiAgentMatrixChannelView Matrix { get; init; }

    /// <summary>The <c>slack</c> property.</summary>
    [JsonPropertyName("slack")]
    public required AiAgentSlackChannelView Slack { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(AiAgentChannelsResponse? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(AllowPlatformTools, other.AllowPlatformTools)
        && global::Hyperfluid.Equality.Equal(ChannelLimits, other.ChannelLimits)
        && global::Hyperfluid.Equality.Equal(Discord, other.Discord)
        && global::Hyperfluid.Equality.Equal(Matrix, other.Matrix)
        && global::Hyperfluid.Equality.Equal(Slack, other.Slack)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(AllowPlatformTools));
        hash.Add(global::Hyperfluid.Equality.Hash(ChannelLimits));
        hash.Add(global::Hyperfluid.Equality.Hash(Discord));
        hash.Add(global::Hyperfluid.Equality.Hash(Matrix));
        hash.Add(global::Hyperfluid.Equality.Hash(Slack));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

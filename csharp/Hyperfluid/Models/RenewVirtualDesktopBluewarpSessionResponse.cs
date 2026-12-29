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
/// The answer of a renewal: a <c>use: renew</c> token with the same <c>sid</c>, <c>cnf</c>,
/// <c>send</c> and <c>hid</c>. <c>Debug</c> never prints the token.
/// </summary>
public sealed partial record RenewVirtualDesktopBluewarpSessionResponse
{
    /// <summary>The <c>channels</c> property.</summary>
    [JsonPropertyName("channels")]
    public required ChannelsSummary Channels { get; init; }

    /// <summary>The <c>expires_at</c> property.</summary>
    [JsonPropertyName("expires_at")]
    public required DateTimeOffset ExpiresAt { get; init; }

    /// <summary>The <c>grants</c> property.</summary>
    [JsonPropertyName("grants")]
    public required IReadOnlyList<BluewarpGrant> Grants { get; init; }

    /// <summary>The <c>token</c> property.</summary>
    [JsonPropertyName("token")]
    public required string Token { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(RenewVirtualDesktopBluewarpSessionResponse? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Channels, other.Channels)
        && global::Hyperfluid.Equality.Equal(ExpiresAt, other.ExpiresAt)
        && global::Hyperfluid.Equality.Equal(Grants, other.Grants)
        && global::Hyperfluid.Equality.Equal(Token, other.Token)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Channels));
        hash.Add(global::Hyperfluid.Equality.Hash(ExpiresAt));
        hash.Add(global::Hyperfluid.Equality.Hash(Grants));
        hash.Add(global::Hyperfluid.Equality.Hash(Token));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

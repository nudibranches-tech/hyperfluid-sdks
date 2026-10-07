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
/// Docker token-auth success body (returned by the real impl in #2294).
/// </summary>
public sealed partial record RegistryTokenResponse
{
    /// <summary>The <c>access_token</c> property.</summary>
    [JsonPropertyName("access_token")]
    public required string AccessToken { get; init; }

    /// <summary>The <c>expires_in</c> property.</summary>
    [JsonPropertyName("expires_in")]
    public required long ExpiresIn { get; init; }

    /// <summary>The <c>issued_at</c> property.</summary>
    [JsonPropertyName("issued_at")]
    public required string IssuedAt { get; init; }

    /// <summary>The <c>token</c> property.</summary>
    [JsonPropertyName("token")]
    public required string Token { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(RegistryTokenResponse? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(AccessToken, other.AccessToken)
        && global::Hyperfluid.Equality.Equal(ExpiresIn, other.ExpiresIn)
        && global::Hyperfluid.Equality.Equal(IssuedAt, other.IssuedAt)
        && global::Hyperfluid.Equality.Equal(Token, other.Token)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(AccessToken));
        hash.Add(global::Hyperfluid.Equality.Hash(ExpiresIn));
        hash.Add(global::Hyperfluid.Equality.Hash(IssuedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(Token));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

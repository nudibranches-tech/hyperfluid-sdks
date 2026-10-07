// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>OciRegistryAuth</c> object.</summary>
public sealed partial record OciRegistryAuth
{
    /// <summary>The <c>auth</c> property.</summary>
    [JsonPropertyName("auth")]
    public required string Auth { get; init; }

    /// <summary>The <c>password</c> property.</summary>
    [JsonPropertyName("password")]
    public required string Password { get; init; }

    /// <summary>The <c>username</c> property.</summary>
    [JsonPropertyName("username")]
    public required string Username { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(OciRegistryAuth? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Auth, other.Auth)
        && global::Hyperfluid.Equality.Equal(Password, other.Password)
        && global::Hyperfluid.Equality.Equal(Username, other.Username)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Auth));
        hash.Add(global::Hyperfluid.Equality.Hash(Password));
        hash.Add(global::Hyperfluid.Equality.Hash(Username));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

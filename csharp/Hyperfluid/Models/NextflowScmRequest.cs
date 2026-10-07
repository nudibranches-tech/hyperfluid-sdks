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
/// Private Git provider the head pulls pipelines from (ADR-0050 §7).
/// </summary>
public sealed partial record NextflowScmRequest
{
    /// <summary>The <c>platform</c> property.</summary>
    [JsonPropertyName("platform")]
    public required NextflowScmPlatform Platform { get; init; }

    /// <summary>
    /// Base URL of a self-hosted server. <c>None</c> means the platform's public
    /// service.
    /// </summary>
    [JsonPropertyName("server")]
    public string? Server { get; init; }

    /// <summary>
    /// Name of a plaintext secret-manager entry holding the access token.
    /// </summary>
    [JsonPropertyName("token_secret")]
    public required string TokenSecret { get; init; }

    /// <summary>The <c>user</c> property.</summary>
    [JsonPropertyName("user")]
    public string? User { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(NextflowScmRequest? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Platform, other.Platform)
        && global::Hyperfluid.Equality.Equal(Server, other.Server)
        && global::Hyperfluid.Equality.Equal(TokenSecret, other.TokenSecret)
        && global::Hyperfluid.Equality.Equal(User, other.User)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Platform));
        hash.Add(global::Hyperfluid.Equality.Hash(Server));
        hash.Add(global::Hyperfluid.Equality.Hash(TokenSecret));
        hash.Add(global::Hyperfluid.Equality.Hash(User));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

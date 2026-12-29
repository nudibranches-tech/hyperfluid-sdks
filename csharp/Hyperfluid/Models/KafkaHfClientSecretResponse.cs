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
/// The credentials of a client, shown once per secret version. Sent with
/// <c>Cache-Control: no-store</c>; never logged or audited.
/// </summary>
public sealed partial record KafkaHfClientSecretResponse
{
    /// <summary>The <c>audience</c> property.</summary>
    [JsonPropertyName("audience")]
    public required string Audience { get; init; }

    /// <summary>The <c>bootstrap_servers</c> property.</summary>
    [JsonPropertyName("bootstrap_servers")]
    public string? BootstrapServers { get; init; }

    /// <summary>The <c>client_secret</c> property.</summary>
    [JsonPropertyName("client_secret")]
    public required string ClientSecret { get; init; }

    /// <summary>The <c>external_bootstrap_servers</c> property.</summary>
    [JsonPropertyName("external_bootstrap_servers")]
    public string? ExternalBootstrapServers { get; init; }

    /// <summary>The <c>keycloak_client_id</c> property.</summary>
    [JsonPropertyName("keycloak_client_id")]
    public required string KeycloakClientId { get; init; }

    /// <summary>The <c>token_endpoint</c> property.</summary>
    [JsonPropertyName("token_endpoint")]
    public required string TokenEndpoint { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(KafkaHfClientSecretResponse? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Audience, other.Audience)
        && global::Hyperfluid.Equality.Equal(BootstrapServers, other.BootstrapServers)
        && global::Hyperfluid.Equality.Equal(ClientSecret, other.ClientSecret)
        && global::Hyperfluid.Equality.Equal(ExternalBootstrapServers, other.ExternalBootstrapServers)
        && global::Hyperfluid.Equality.Equal(KeycloakClientId, other.KeycloakClientId)
        && global::Hyperfluid.Equality.Equal(TokenEndpoint, other.TokenEndpoint)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Audience));
        hash.Add(global::Hyperfluid.Equality.Hash(BootstrapServers));
        hash.Add(global::Hyperfluid.Equality.Hash(ClientSecret));
        hash.Add(global::Hyperfluid.Equality.Hash(ExternalBootstrapServers));
        hash.Add(global::Hyperfluid.Equality.Hash(KeycloakClientId));
        hash.Add(global::Hyperfluid.Equality.Hash(TokenEndpoint));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

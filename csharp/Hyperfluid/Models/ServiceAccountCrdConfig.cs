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
/// Keycloak-client settings read back from the <c>ServiceAccount</c> CRD, for the
/// console's configuration screen. These live only on the CRD — the console
/// database row carries identity and credentials, not client settings.
/// </summary>
public sealed partial record ServiceAccountCrdConfig
{
    /// <summary>The <c>client_id</c> property.</summary>
    [JsonPropertyName("client_id")]
    public required string ClientId { get; init; }

    /// <summary>The <c>description</c> property.</summary>
    [JsonPropertyName("description")]
    public string? Description { get; init; }

    /// <summary>The <c>direct_access_grants_enabled</c> property.</summary>
    [JsonPropertyName("direct_access_grants_enabled")]
    public required bool DirectAccessGrantsEnabled { get; init; }

    /// <summary>The <c>enabled</c> property.</summary>
    [JsonPropertyName("enabled")]
    public required bool Enabled { get; init; }

    /// <summary>
    /// <c>true</c> means a browser-flow (public) client that authenticates without a
    /// secret. Such an account has no downloadable credentials.
    /// </summary>
    [JsonPropertyName("public_client")]
    public required bool PublicClient { get; init; }

    /// <summary>
    /// <c>true</c> once the operator has reconciled the spec into Keycloak.
    /// </summary>
    [JsonPropertyName("ready")]
    public required bool Ready { get; init; }

    /// <summary>The <c>redirect_uris</c> property.</summary>
    [JsonPropertyName("redirect_uris")]
    public required IReadOnlyList<string> RedirectUris { get; init; }

    /// <summary>
    /// Set while a requested secret rotation has not been applied yet.
    /// </summary>
    [JsonPropertyName("secret_rotation_pending")]
    public required bool SecretRotationPending { get; init; }

    /// <summary>The <c>service_accounts_enabled</c> property.</summary>
    [JsonPropertyName("service_accounts_enabled")]
    public required bool ServiceAccountsEnabled { get; init; }

    /// <summary>The <c>web_origins</c> property.</summary>
    [JsonPropertyName("web_origins")]
    public required IReadOnlyList<string> WebOrigins { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(ServiceAccountCrdConfig? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(ClientId, other.ClientId)
        && global::Hyperfluid.Equality.Equal(Description, other.Description)
        && global::Hyperfluid.Equality.Equal(DirectAccessGrantsEnabled, other.DirectAccessGrantsEnabled)
        && global::Hyperfluid.Equality.Equal(Enabled, other.Enabled)
        && global::Hyperfluid.Equality.Equal(PublicClient, other.PublicClient)
        && global::Hyperfluid.Equality.Equal(Ready, other.Ready)
        && global::Hyperfluid.Equality.Equal(RedirectUris, other.RedirectUris)
        && global::Hyperfluid.Equality.Equal(SecretRotationPending, other.SecretRotationPending)
        && global::Hyperfluid.Equality.Equal(ServiceAccountsEnabled, other.ServiceAccountsEnabled)
        && global::Hyperfluid.Equality.Equal(WebOrigins, other.WebOrigins)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(ClientId));
        hash.Add(global::Hyperfluid.Equality.Hash(Description));
        hash.Add(global::Hyperfluid.Equality.Hash(DirectAccessGrantsEnabled));
        hash.Add(global::Hyperfluid.Equality.Hash(Enabled));
        hash.Add(global::Hyperfluid.Equality.Hash(PublicClient));
        hash.Add(global::Hyperfluid.Equality.Hash(Ready));
        hash.Add(global::Hyperfluid.Equality.Hash(RedirectUris));
        hash.Add(global::Hyperfluid.Equality.Hash(SecretRotationPending));
        hash.Add(global::Hyperfluid.Equality.Hash(ServiceAccountsEnabled));
        hash.Add(global::Hyperfluid.Equality.Hash(WebOrigins));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

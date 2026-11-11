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
/// A brokered identity provider as returned to API callers. The client secret
/// is deliberately absent — it is write-only and lives only in Keycloak.
/// </summary>
public sealed partial record IdentityProvider
{
    /// <summary>
    /// Stable identifier and Keycloak alias (e.g. <c>github</c>).
    /// </summary>
    [JsonPropertyName("alias")]
    public required string Alias { get; init; }

    /// <summary>
    /// OAuth client ID; absent for a SAML provider.
    /// </summary>
    [JsonPropertyName("client_id")]
    public string? ClientId { get; init; }

    /// <summary>The <c>display_name</c> property.</summary>
    [JsonPropertyName("display_name")]
    public required string DisplayName { get; init; }

    /// <summary>The <c>enabled</c> property.</summary>
    [JsonPropertyName("enabled")]
    public required bool Enabled { get; init; }

    /// <summary>The <c>kind</c> property.</summary>
    [JsonPropertyName("kind")]
    public required IdentityProviderKind Kind { get; init; }

    /// <summary>
    /// Pushed into the organization by the platform administrator: shown, but
    /// it cannot be edited or deleted here.
    /// </summary>
    [JsonPropertyName("managed_by_platform")]
    public required bool ManagedByPlatform { get; init; }

    /// <summary>
    /// Issuer/base URL, present only for a custom OIDC provider.
    /// </summary>
    [JsonPropertyName("oidc_base_url")]
    public string? OidcBaseUrl { get; init; }

    /// <summary>The <c>saml</c> property.</summary>
    [JsonPropertyName("saml")]
    public SamlSettings? Saml { get; init; }

    /// <summary>
    /// Disabled by the platform while one of its providers owns this
    /// organization's sign-in; re-enabled by the platform when it lets go.
    /// </summary>
    [JsonPropertyName("suspended_by_platform")]
    public required bool SuspendedByPlatform { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(IdentityProvider? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Alias, other.Alias)
        && global::Hyperfluid.Equality.Equal(ClientId, other.ClientId)
        && global::Hyperfluid.Equality.Equal(DisplayName, other.DisplayName)
        && global::Hyperfluid.Equality.Equal(Enabled, other.Enabled)
        && global::Hyperfluid.Equality.Equal(Kind, other.Kind)
        && global::Hyperfluid.Equality.Equal(ManagedByPlatform, other.ManagedByPlatform)
        && global::Hyperfluid.Equality.Equal(OidcBaseUrl, other.OidcBaseUrl)
        && global::Hyperfluid.Equality.Equal(Saml, other.Saml)
        && global::Hyperfluid.Equality.Equal(SuspendedByPlatform, other.SuspendedByPlatform)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Alias));
        hash.Add(global::Hyperfluid.Equality.Hash(ClientId));
        hash.Add(global::Hyperfluid.Equality.Hash(DisplayName));
        hash.Add(global::Hyperfluid.Equality.Hash(Enabled));
        hash.Add(global::Hyperfluid.Equality.Hash(Kind));
        hash.Add(global::Hyperfluid.Equality.Hash(ManagedByPlatform));
        hash.Add(global::Hyperfluid.Equality.Hash(OidcBaseUrl));
        hash.Add(global::Hyperfluid.Equality.Hash(Saml));
        hash.Add(global::Hyperfluid.Equality.Hash(SuspendedByPlatform));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

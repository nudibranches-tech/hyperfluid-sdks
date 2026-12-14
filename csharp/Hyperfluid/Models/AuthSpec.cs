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
/// OIDC authentication for a container app.
/// </summary>
/// <remarks>
/// <para>
/// When present and <c>enabled</c>, the operator provisions an OIDC client in the
/// harbor's organization realm and injects its configuration into the pod as
/// environment variables (<c>OIDC_ISSUER_URL</c>, <c>OIDC_CLIENT_ID</c>, <c>OIDC_SCOPES</c>,
/// and — for <c>Confidential</c> clients — <c>OIDC_CLIENT_SECRET</c>). The container is
/// responsible for performing the OIDC flow itself against that config.
/// </para>
/// <para>
/// The provisioned client is deleted when the app is removed or when <c>enabled</c>
/// flips to false.
/// </para>
/// </remarks>
public sealed partial record AuthSpec
{
    /// <summary>
    /// Paths the identity provider may redirect back to, on each of the app's
    /// hostnames (e.g. <c>/auth/callback</c>). Empty = any path on the app's own
    /// hostnames.
    /// </summary>
    [JsonPropertyName("callbackPaths")]
    public IReadOnlyList<string>? CallbackPaths { get; init; }

    /// <summary>The <c>clientKind</c> property.</summary>
    [JsonPropertyName("clientKind")]
    public OidcClientKind? ClientKind { get; init; }

    /// <summary>
    /// Whether the operator provisions an OIDC client for this app.
    /// </summary>
    [JsonPropertyName("enabled")]
    public bool? Enabled { get; init; }

    /// <summary>
    /// Absolute redirect URIs accepted on top of the app's hostnames, e.g. a
    /// local development callback.
    /// </summary>
    [JsonPropertyName("extraRedirectUris")]
    public IReadOnlyList<string>? ExtraRedirectUris { get; init; }

    /// <summary>The <c>provider</c> property.</summary>
    [JsonPropertyName("provider")]
    public AuthProvider? Provider { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(AuthSpec? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(CallbackPaths, other.CallbackPaths)
        && global::Hyperfluid.Equality.Equal(ClientKind, other.ClientKind)
        && global::Hyperfluid.Equality.Equal(Enabled, other.Enabled)
        && global::Hyperfluid.Equality.Equal(ExtraRedirectUris, other.ExtraRedirectUris)
        && global::Hyperfluid.Equality.Equal(Provider, other.Provider)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(CallbackPaths));
        hash.Add(global::Hyperfluid.Equality.Hash(ClientKind));
        hash.Add(global::Hyperfluid.Equality.Hash(Enabled));
        hash.Add(global::Hyperfluid.Equality.Hash(ExtraRedirectUris));
        hash.Add(global::Hyperfluid.Equality.Hash(Provider));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

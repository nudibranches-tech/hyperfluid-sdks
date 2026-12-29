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
/// Resolved OAuth credentials for a service account, plus the contextual
/// fields (<c>org</c>, <c>org_id</c>, <c>api_url</c>) required by
/// <c>hfctl auth login --service-account</c>.
/// </summary>
public sealed partial record DownloadServiceAccountResponse
{
    /// <summary>
    /// Console API base URL the CLI should target (same value used to generate
    /// the install script).
    /// </summary>
    [JsonPropertyName("api_url")]
    public required string ApiUrl { get; init; }

    /// <summary>The <c>auth_uri</c> property.</summary>
    [JsonPropertyName("auth_uri")]
    public required string AuthUri { get; init; }

    /// <summary>The <c>client_id</c> property.</summary>
    [JsonPropertyName("client_id")]
    public required string ClientId { get; init; }

    /// <summary>The <c>client_secret</c> property.</summary>
    [JsonPropertyName("client_secret")]
    public required string ClientSecret { get; init; }

    /// <summary>The <c>issuer</c> property.</summary>
    [JsonPropertyName("issuer")]
    public required string Issuer { get; init; }

    /// <summary>
    /// Organization slug — lets <c>hfctl auth login --service-account</c> configure
    /// the org automatically, no manual <c>hfctl config set</c> needed.
    /// </summary>
    [JsonPropertyName("org")]
    public required string Org { get; init; }

    /// <summary>
    /// Organization UUID — cached client-side so hfctl skips the slug→id lookup.
    /// </summary>
    [JsonPropertyName("org_id")]
    public required Guid OrgId { get; init; }

    /// <summary>The <c>token_uri</c> property.</summary>
    [JsonPropertyName("token_uri")]
    public required string TokenUri { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(DownloadServiceAccountResponse? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(ApiUrl, other.ApiUrl)
        && global::Hyperfluid.Equality.Equal(AuthUri, other.AuthUri)
        && global::Hyperfluid.Equality.Equal(ClientId, other.ClientId)
        && global::Hyperfluid.Equality.Equal(ClientSecret, other.ClientSecret)
        && global::Hyperfluid.Equality.Equal(Issuer, other.Issuer)
        && global::Hyperfluid.Equality.Equal(Org, other.Org)
        && global::Hyperfluid.Equality.Equal(OrgId, other.OrgId)
        && global::Hyperfluid.Equality.Equal(TokenUri, other.TokenUri)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(ApiUrl));
        hash.Add(global::Hyperfluid.Equality.Hash(AuthUri));
        hash.Add(global::Hyperfluid.Equality.Hash(ClientId));
        hash.Add(global::Hyperfluid.Equality.Hash(ClientSecret));
        hash.Add(global::Hyperfluid.Equality.Hash(Issuer));
        hash.Add(global::Hyperfluid.Equality.Hash(Org));
        hash.Add(global::Hyperfluid.Equality.Hash(OrgId));
        hash.Add(global::Hyperfluid.Equality.Hash(TokenUri));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

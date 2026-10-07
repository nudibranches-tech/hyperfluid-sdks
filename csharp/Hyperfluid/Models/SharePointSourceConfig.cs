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
/// SharePoint source configuration.
/// </summary>
/// <remarks>
/// <para>
/// The connector authenticates as an Entra ID (Azure AD) **application**, not as
/// a user: the client-credentials grant against the tenant's token endpoint,
/// exchanged for a Microsoft Graph token. That is the only shape that survives
/// an unattended nightly run, since it involves no refresh token to expire and
/// no user whose password rotation stops the pipeline.
/// </para>
/// <para>
/// The app registration needs the <c>Sites.Read.All</c> application permission with
/// tenant admin consent — or, better scoped, <c>Sites.Selected</c> plus a per-site
/// grant on just the libraries being ingested.
/// </para>
/// </remarks>
public sealed partial record SharePointSourceConfig
{
    /// <summary>
    /// Application (client) ID of the app registration.
    /// </summary>
    [JsonPropertyName("client_id")]
    public required string ClientId { get; init; }

    /// <summary>
    /// The application's client secret, as a literal.
    /// </summary>
    /// <remarks>
    /// Optional, and mutually exclusive with <c>client_secret_secret</c>: exactly one
    /// of the two is required. Present at all only so a caller with no secret
    /// manager entry can still create a connector; the reference form is the one
    /// the console sends, and the only one that keeps the credential out of the
    /// pipeline document.
    /// </remarks>
    [JsonPropertyName("client_secret")]
    public string? ClientSecret { get; init; }

    /// <summary>The <c>client_secret_secret</c> property.</summary>
    [JsonPropertyName("client_secret_secret")]
    public SecretRef? ClientSecretSecret { get; init; }

    /// <summary>
    /// Document library to ingest, by its display name ("Documents", "Dossiers
    /// patients"). Omit it for the site's default library.
    /// </summary>
    [JsonPropertyName("drive_name")]
    public string? DriveName { get; init; }

    /// <summary>
    /// Folder path within the library, e.g. <c>"Imagerie/2026"</c>. Omit it for the
    /// whole library.
    /// </summary>
    [JsonPropertyName("prefix")]
    public string? Prefix { get; init; }

    /// <summary>
    /// The site to read, as its browser URL:
    /// <c>https://contoso.sharepoint.com/sites/Documents</c>.
    /// </summary>
    /// <remarks>
    /// Taken as a URL rather than a Graph site id because the URL is what a user
    /// can copy out of their address bar, and the id is what no one can find.
    /// The connector resolves one to the other at run time.
    /// </remarks>
    [JsonPropertyName("site_url")]
    public required string SiteUrl { get; init; }

    /// <summary>
    /// Entra ID tenant, as a GUID or a verified domain (<c>contoso.onmicrosoft.com</c>).
    /// </summary>
    [JsonPropertyName("tenant_id")]
    public required string TenantId { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(SharePointSourceConfig? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(ClientId, other.ClientId)
        && global::Hyperfluid.Equality.Equal(ClientSecret, other.ClientSecret)
        && global::Hyperfluid.Equality.Equal(ClientSecretSecret, other.ClientSecretSecret)
        && global::Hyperfluid.Equality.Equal(DriveName, other.DriveName)
        && global::Hyperfluid.Equality.Equal(Prefix, other.Prefix)
        && global::Hyperfluid.Equality.Equal(SiteUrl, other.SiteUrl)
        && global::Hyperfluid.Equality.Equal(TenantId, other.TenantId)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(ClientId));
        hash.Add(global::Hyperfluid.Equality.Hash(ClientSecret));
        hash.Add(global::Hyperfluid.Equality.Hash(ClientSecretSecret));
        hash.Add(global::Hyperfluid.Equality.Hash(DriveName));
        hash.Add(global::Hyperfluid.Equality.Hash(Prefix));
        hash.Add(global::Hyperfluid.Equality.Hash(SiteUrl));
        hash.Add(global::Hyperfluid.Equality.Hash(TenantId));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

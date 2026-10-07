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
/// [<c>SharePointSourceConfig</c>], loosened for an update: the credential pair is
/// optional (omit both to keep the existing one) instead of exactly one being
/// required.
/// </summary>
public sealed partial record UpdateSharePointSourceConfig
{
    /// <summary>
    /// Application (client) ID of the app registration.
    /// </summary>
    [JsonPropertyName("client_id")]
    public required string ClientId { get; init; }

    /// <summary>
    /// A new client secret, as a literal. Mutually exclusive with
    /// <c>client_secret_secret</c>; omit both to keep the credential this
    /// connector already has.
    /// </summary>
    [JsonPropertyName("client_secret")]
    public string? ClientSecret { get; init; }

    /// <summary>The <c>client_secret_secret</c> property.</summary>
    [JsonPropertyName("client_secret_secret")]
    public SecretRef? ClientSecretSecret { get; init; }

    /// <summary>
    /// Document library to ingest. Omit for the site's default library.
    /// </summary>
    [JsonPropertyName("drive_name")]
    public string? DriveName { get; init; }

    /// <summary>
    /// Folder path within the library. Omit for the whole library.
    /// </summary>
    [JsonPropertyName("prefix")]
    public string? Prefix { get; init; }

    /// <summary>
    /// The site to read, as its browser URL.
    /// </summary>
    [JsonPropertyName("site_url")]
    public required string SiteUrl { get; init; }

    /// <summary>
    /// Entra ID tenant, as a GUID or a verified domain.
    /// </summary>
    [JsonPropertyName("tenant_id")]
    public required string TenantId { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(UpdateSharePointSourceConfig? other) =>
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

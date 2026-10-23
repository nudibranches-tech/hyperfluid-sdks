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
/// The Keycloak client settings that can be chosen up front.
/// </summary>
/// <remarks>
/// <para>
/// All of them are optional and fall back to the confidential-machine-account
/// defaults this endpoint has always applied, so a caller that only sends
/// <c>client_id</c> gets exactly the account it used to get.
/// </para>
/// <para>
/// <c>public_client</c> is worth setting here rather than editing afterwards:
/// switching a confidential client to public later destroys its stored secret
/// and there is no way to recover the old one.
/// </para>
/// </remarks>
public sealed partial record CreateServiceAccountCrdRequestBody
{
    /// <summary>
    /// The Keycloak client id, also the name of the <c>ServiceAccount</c> resource:
    /// lowercase letters, digits and hyphens. Clients usually derive it from
    /// <c>display_name</c> as a slug.
    /// </summary>
    [JsonPropertyName("client_id")]
    public required string ClientId { get; init; }

    /// <summary>The <c>description</c> property.</summary>
    [JsonPropertyName("description")]
    public string? Description { get; init; }

    /// <summary>
    /// Human-readable name shown in the console; any characters. Defaults to
    /// <c>client_id</c>.
    /// </summary>
    [JsonPropertyName("display_name")]
    public string? DisplayName { get; init; }

    /// <summary>The <c>enabled</c> property.</summary>
    [JsonPropertyName("enabled")]
    public bool? Enabled { get; init; }

    /// <summary>The <c>public_client</c> property.</summary>
    [JsonPropertyName("public_client")]
    public bool? PublicClient { get; init; }

    /// <summary>The <c>redirect_uris</c> property.</summary>
    [JsonPropertyName("redirect_uris")]
    public IReadOnlyList<string>? RedirectUris { get; init; }

    /// <summary>The <c>web_origins</c> property.</summary>
    [JsonPropertyName("web_origins")]
    public IReadOnlyList<string>? WebOrigins { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(CreateServiceAccountCrdRequestBody? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(ClientId, other.ClientId)
        && global::Hyperfluid.Equality.Equal(Description, other.Description)
        && global::Hyperfluid.Equality.Equal(DisplayName, other.DisplayName)
        && global::Hyperfluid.Equality.Equal(Enabled, other.Enabled)
        && global::Hyperfluid.Equality.Equal(PublicClient, other.PublicClient)
        && global::Hyperfluid.Equality.Equal(RedirectUris, other.RedirectUris)
        && global::Hyperfluid.Equality.Equal(WebOrigins, other.WebOrigins)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(ClientId));
        hash.Add(global::Hyperfluid.Equality.Hash(Description));
        hash.Add(global::Hyperfluid.Equality.Hash(DisplayName));
        hash.Add(global::Hyperfluid.Equality.Hash(Enabled));
        hash.Add(global::Hyperfluid.Equality.Hash(PublicClient));
        hash.Add(global::Hyperfluid.Equality.Hash(RedirectUris));
        hash.Add(global::Hyperfluid.Equality.Hash(WebOrigins));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

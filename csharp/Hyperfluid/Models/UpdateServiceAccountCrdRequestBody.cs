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
/// Editable Keycloak-client settings. <c>client_id</c> is not among them — the CRD
/// marks it immutable, since changing it would re-point the account's grants.
/// </summary>
public sealed partial record UpdateServiceAccountCrdRequestBody
{
    /// <summary>The <c>description</c> property.</summary>
    [JsonPropertyName("description")]
    public string? Description { get; init; }

    /// <summary>The <c>enabled</c> property.</summary>
    [JsonPropertyName("enabled")]
    public required bool Enabled { get; init; }

    /// <summary>
    /// <c>true</c> switches the client to browser flow: it authenticates without a
    /// secret, and its stored credentials are dropped.
    /// </summary>
    [JsonPropertyName("public_client")]
    public required bool PublicClient { get; init; }

    /// <summary>The <c>redirect_uris</c> property.</summary>
    [JsonPropertyName("redirect_uris")]
    public required IReadOnlyList<string> RedirectUris { get; init; }

    /// <summary>The <c>web_origins</c> property.</summary>
    [JsonPropertyName("web_origins")]
    public required IReadOnlyList<string> WebOrigins { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(UpdateServiceAccountCrdRequestBody? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Description, other.Description)
        && global::Hyperfluid.Equality.Equal(Enabled, other.Enabled)
        && global::Hyperfluid.Equality.Equal(PublicClient, other.PublicClient)
        && global::Hyperfluid.Equality.Equal(RedirectUris, other.RedirectUris)
        && global::Hyperfluid.Equality.Equal(WebOrigins, other.WebOrigins)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Description));
        hash.Add(global::Hyperfluid.Equality.Hash(Enabled));
        hash.Add(global::Hyperfluid.Equality.Hash(PublicClient));
        hash.Add(global::Hyperfluid.Equality.Hash(RedirectUris));
        hash.Add(global::Hyperfluid.Equality.Hash(WebOrigins));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

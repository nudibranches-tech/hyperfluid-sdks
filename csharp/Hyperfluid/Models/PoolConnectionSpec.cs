// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>PoolConnectionSpec</c> object.</summary>
public sealed partial record PoolConnectionSpec
{
    /// <summary>
    /// <c>HyperfluidOrganization</c> only: groups allowed in. Empty = every member.
    /// </summary>
    [JsonPropertyName("allowedGroups")]
    public IReadOnlyList<string>? AllowedGroups { get; init; }

    /// <summary>
    /// Not used by <c>HyperfluidOrganization</c>, whose client the operator manages.
    /// </summary>
    [JsonPropertyName("clientId")]
    public string? ClientId { get; init; }

    /// <summary>
    /// Secret Manager secret of the organization holding the client secret,
    /// resolved by the operator like a container app's env secret reference.
    /// </summary>
    [JsonPropertyName("clientSecretName")]
    public string? ClientSecretName { get; init; }

    /// <summary>
    /// Label of the sign-in button. Absent = the preset's name.
    /// </summary>
    [JsonPropertyName("displayName")]
    public string? DisplayName { get; init; }

    /// <summary>
    /// Required for <c>Oidc</c>; ignored by presets with a fixed issuer.
    /// </summary>
    [JsonPropertyName("issuerUrl")]
    public string? IssuerUrl { get; init; }

    /// <summary>
    /// Stable identifier, part of the callback URL registered at the provider.
    /// </summary>
    [JsonPropertyName("name")]
    public required string Name { get; init; }

    /// <summary>The <c>preset</c> property.</summary>
    [JsonPropertyName("preset")]
    public required ConnectionPreset Preset { get; init; }

    /// <summary>
    /// Space-separated scopes. Absent = the preset's scopes.
    /// </summary>
    [JsonPropertyName("scopes")]
    public string? Scopes { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(PoolConnectionSpec? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(AllowedGroups, other.AllowedGroups)
        && global::Hyperfluid.Equality.Equal(ClientId, other.ClientId)
        && global::Hyperfluid.Equality.Equal(ClientSecretName, other.ClientSecretName)
        && global::Hyperfluid.Equality.Equal(DisplayName, other.DisplayName)
        && global::Hyperfluid.Equality.Equal(IssuerUrl, other.IssuerUrl)
        && global::Hyperfluid.Equality.Equal(Name, other.Name)
        && global::Hyperfluid.Equality.Equal(Preset, other.Preset)
        && global::Hyperfluid.Equality.Equal(Scopes, other.Scopes)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(AllowedGroups));
        hash.Add(global::Hyperfluid.Equality.Hash(ClientId));
        hash.Add(global::Hyperfluid.Equality.Hash(ClientSecretName));
        hash.Add(global::Hyperfluid.Equality.Hash(DisplayName));
        hash.Add(global::Hyperfluid.Equality.Hash(IssuerUrl));
        hash.Add(global::Hyperfluid.Equality.Hash(Name));
        hash.Add(global::Hyperfluid.Equality.Hash(Preset));
        hash.Add(global::Hyperfluid.Equality.Hash(Scopes));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

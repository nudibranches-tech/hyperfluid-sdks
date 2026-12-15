// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>UserPoolPolicy</c> object.</summary>
public sealed partial record UserPoolPolicy
{
    /// <summary>
    /// <c>OrgFeature::UserPoolsEnabled</c>, deployment kill switch included.
    /// </summary>
    [JsonPropertyName("enabled")]
    public required bool Enabled { get; init; }

    /// <summary>The <c>open_sign_up</c> property.</summary>
    [JsonPropertyName("open_sign_up")]
    public required bool OpenSignUp { get; init; }

    /// <summary>The <c>organization_connections</c> property.</summary>
    [JsonPropertyName("organization_connections")]
    public required bool OrganizationConnections { get; init; }

    /// <summary>The <c>social_connections</c> property.</summary>
    [JsonPropertyName("social_connections")]
    public required bool SocialConnections { get; init; }

    /// <summary>The <c>without_mfa</c> property.</summary>
    [JsonPropertyName("without_mfa")]
    public required bool WithoutMfa { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(UserPoolPolicy? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Enabled, other.Enabled)
        && global::Hyperfluid.Equality.Equal(OpenSignUp, other.OpenSignUp)
        && global::Hyperfluid.Equality.Equal(OrganizationConnections, other.OrganizationConnections)
        && global::Hyperfluid.Equality.Equal(SocialConnections, other.SocialConnections)
        && global::Hyperfluid.Equality.Equal(WithoutMfa, other.WithoutMfa)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Enabled));
        hash.Add(global::Hyperfluid.Equality.Hash(OpenSignUp));
        hash.Add(global::Hyperfluid.Equality.Hash(OrganizationConnections));
        hash.Add(global::Hyperfluid.Equality.Hash(SocialConnections));
        hash.Add(global::Hyperfluid.Equality.Hash(WithoutMfa));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

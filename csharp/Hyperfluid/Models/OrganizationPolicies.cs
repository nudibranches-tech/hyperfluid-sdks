// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>OrganizationPolicies</c> object.</summary>
public sealed partial record OrganizationPolicies
{
    /// <summary>The <c>mfa_required</c> property.</summary>
    [JsonPropertyName("mfa_required")]
    public required bool MfaRequired { get; init; }

    /// <summary>
    /// Members at the organization's verified domains must use its connection.
    /// </summary>
    [JsonPropertyName("sso_required")]
    public required bool SsoRequired { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(OrganizationPolicies? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(MfaRequired, other.MfaRequired)
        && global::Hyperfluid.Equality.Equal(SsoRequired, other.SsoRequired)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(MfaRequired));
        hash.Add(global::Hyperfluid.Equality.Hash(SsoRequired));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

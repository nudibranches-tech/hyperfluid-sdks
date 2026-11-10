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
/// An organization's view: what applies to it, and its own rules.
/// </summary>
public sealed partial record OrgCvePolicyView
{
    /// <summary>
    /// The organization's own rules (it can only add to the platform's).
    /// </summary>
    [JsonPropertyName("organization_rules")]
    public required IReadOnlyList<CveRule> OrganizationRules { get; init; }

    /// <summary>The <c>platform</c> property.</summary>
    [JsonPropertyName("platform")]
    public required CvePlatformPolicy Platform { get; init; }

    /// <summary>
    /// Preset + platform custom rules (read-only for the organization).
    /// </summary>
    [JsonPropertyName("platform_rules")]
    public required IReadOnlyList<CveRule> PlatformRules { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(OrgCvePolicyView? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(OrganizationRules, other.OrganizationRules)
        && global::Hyperfluid.Equality.Equal(Platform, other.Platform)
        && global::Hyperfluid.Equality.Equal(PlatformRules, other.PlatformRules)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(OrganizationRules));
        hash.Add(global::Hyperfluid.Equality.Hash(Platform));
        hash.Add(global::Hyperfluid.Equality.Hash(PlatformRules));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

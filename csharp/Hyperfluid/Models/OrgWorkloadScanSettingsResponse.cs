// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>OrgWorkloadScanSettingsResponse</c> object.</summary>
public sealed partial record OrgWorkloadScanSettingsResponse
{
    /// <summary>The <c>effective_hours</c> property.</summary>
    [JsonPropertyName("effective_hours")]
    public required int EffectiveHours { get; init; }

    /// <summary>The <c>org_override_hours</c> property.</summary>
    [JsonPropertyName("org_override_hours")]
    public int? OrgOverrideHours { get; init; }

    /// <summary>The <c>platform_effective_hours</c> property.</summary>
    [JsonPropertyName("platform_effective_hours")]
    public required int PlatformEffectiveHours { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(OrgWorkloadScanSettingsResponse? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(EffectiveHours, other.EffectiveHours)
        && global::Hyperfluid.Equality.Equal(OrgOverrideHours, other.OrgOverrideHours)
        && global::Hyperfluid.Equality.Equal(PlatformEffectiveHours, other.PlatformEffectiveHours)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(EffectiveHours));
        hash.Add(global::Hyperfluid.Equality.Hash(OrgOverrideHours));
        hash.Add(global::Hyperfluid.Equality.Hash(PlatformEffectiveHours));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

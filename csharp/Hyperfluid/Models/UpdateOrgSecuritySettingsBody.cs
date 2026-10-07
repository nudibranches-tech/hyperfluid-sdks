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
/// Request to update organization security settings.
/// </summary>
public sealed partial record UpdateOrgSecuritySettingsBody
{
    /// <summary>The <c>office_hours_enabled</c> property.</summary>
    [JsonPropertyName("office_hours_enabled")]
    public bool? OfficeHoursEnabled { get; init; }

    /// <summary>The <c>office_hours_end_utc</c> property.</summary>
    [JsonPropertyName("office_hours_end_utc")]
    public string? OfficeHoursEndUtc { get; init; }

    /// <summary>The <c>office_hours_start_utc</c> property.</summary>
    [JsonPropertyName("office_hours_start_utc")]
    public string? OfficeHoursStartUtc { get; init; }

    /// <summary>The <c>zero_trust_mode</c> property.</summary>
    [JsonPropertyName("zero_trust_mode")]
    public bool? ZeroTrustMode { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(UpdateOrgSecuritySettingsBody? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(OfficeHoursEnabled, other.OfficeHoursEnabled)
        && global::Hyperfluid.Equality.Equal(OfficeHoursEndUtc, other.OfficeHoursEndUtc)
        && global::Hyperfluid.Equality.Equal(OfficeHoursStartUtc, other.OfficeHoursStartUtc)
        && global::Hyperfluid.Equality.Equal(ZeroTrustMode, other.ZeroTrustMode)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(OfficeHoursEnabled));
        hash.Add(global::Hyperfluid.Equality.Hash(OfficeHoursEndUtc));
        hash.Add(global::Hyperfluid.Equality.Hash(OfficeHoursStartUtc));
        hash.Add(global::Hyperfluid.Equality.Hash(ZeroTrustMode));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

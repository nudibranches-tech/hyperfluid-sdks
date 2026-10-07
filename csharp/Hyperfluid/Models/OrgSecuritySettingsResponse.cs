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
/// Response for organization security settings.
/// </summary>
public sealed partial record OrgSecuritySettingsResponse
{
    /// <summary>The <c>created_at</c> property.</summary>
    [JsonPropertyName("created_at")]
    public required DateTimeOffset CreatedAt { get; init; }

    /// <summary>The <c>office_hours_enabled</c> property.</summary>
    [JsonPropertyName("office_hours_enabled")]
    public required bool OfficeHoursEnabled { get; init; }

    /// <summary>The <c>office_hours_end_utc</c> property.</summary>
    [JsonPropertyName("office_hours_end_utc")]
    public string? OfficeHoursEndUtc { get; init; }

    /// <summary>The <c>office_hours_start_utc</c> property.</summary>
    [JsonPropertyName("office_hours_start_utc")]
    public string? OfficeHoursStartUtc { get; init; }

    /// <summary>The <c>organization_id</c> property.</summary>
    [JsonPropertyName("organization_id")]
    public required Guid OrganizationId { get; init; }

    /// <summary>The <c>updated_at</c> property.</summary>
    [JsonPropertyName("updated_at")]
    public required DateTimeOffset UpdatedAt { get; init; }

    /// <summary>The <c>zero_trust_mode</c> property.</summary>
    [JsonPropertyName("zero_trust_mode")]
    public required bool ZeroTrustMode { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(OrgSecuritySettingsResponse? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(CreatedAt, other.CreatedAt)
        && global::Hyperfluid.Equality.Equal(OfficeHoursEnabled, other.OfficeHoursEnabled)
        && global::Hyperfluid.Equality.Equal(OfficeHoursEndUtc, other.OfficeHoursEndUtc)
        && global::Hyperfluid.Equality.Equal(OfficeHoursStartUtc, other.OfficeHoursStartUtc)
        && global::Hyperfluid.Equality.Equal(OrganizationId, other.OrganizationId)
        && global::Hyperfluid.Equality.Equal(UpdatedAt, other.UpdatedAt)
        && global::Hyperfluid.Equality.Equal(ZeroTrustMode, other.ZeroTrustMode)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(CreatedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(OfficeHoursEnabled));
        hash.Add(global::Hyperfluid.Equality.Hash(OfficeHoursEndUtc));
        hash.Add(global::Hyperfluid.Equality.Hash(OfficeHoursStartUtc));
        hash.Add(global::Hyperfluid.Equality.Hash(OrganizationId));
        hash.Add(global::Hyperfluid.Equality.Hash(UpdatedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(ZeroTrustMode));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

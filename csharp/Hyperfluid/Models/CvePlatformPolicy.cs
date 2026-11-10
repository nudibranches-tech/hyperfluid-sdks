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
/// Platform-wide switches (cockpit).
/// </summary>
public sealed partial record CvePlatformPolicy
{
    /// <summary>
    /// Off: every rule acts at most as <c>warn</c> (global dry run).
    /// </summary>
    [JsonPropertyName("enforcement_enabled")]
    public required bool EnforcementEnabled { get; init; }

    /// <summary>
    /// "No run without scan" for images of a Hyperfluid registry.
    /// </summary>
    [JsonPropertyName("internal_registry_requires_scan")]
    public required bool InternalRegistryRequiresScan { get; init; }

    /// <summary>
    /// Circuit breaker: quarantines applied in the last hour beyond this are
    /// suppressed and the platform is alerted.
    /// </summary>
    [JsonPropertyName("max_enforcements_per_hour")]
    public required int MaxEnforcementsPerHour { get; init; }

    /// <summary>The <c>preset</c> property.</summary>
    [JsonPropertyName("preset")]
    public required CvePolicyPreset Preset { get; init; }

    /// <summary>The <c>updated_at</c> property.</summary>
    [JsonPropertyName("updated_at")]
    public DateTimeOffset? UpdatedAt { get; init; }

    /// <summary>The <c>updated_by</c> property.</summary>
    [JsonPropertyName("updated_by")]
    public string? UpdatedBy { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(CvePlatformPolicy? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(EnforcementEnabled, other.EnforcementEnabled)
        && global::Hyperfluid.Equality.Equal(InternalRegistryRequiresScan, other.InternalRegistryRequiresScan)
        && global::Hyperfluid.Equality.Equal(MaxEnforcementsPerHour, other.MaxEnforcementsPerHour)
        && global::Hyperfluid.Equality.Equal(Preset, other.Preset)
        && global::Hyperfluid.Equality.Equal(UpdatedAt, other.UpdatedAt)
        && global::Hyperfluid.Equality.Equal(UpdatedBy, other.UpdatedBy)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(EnforcementEnabled));
        hash.Add(global::Hyperfluid.Equality.Hash(InternalRegistryRequiresScan));
        hash.Add(global::Hyperfluid.Equality.Hash(MaxEnforcementsPerHour));
        hash.Add(global::Hyperfluid.Equality.Hash(Preset));
        hash.Add(global::Hyperfluid.Equality.Hash(UpdatedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(UpdatedBy));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

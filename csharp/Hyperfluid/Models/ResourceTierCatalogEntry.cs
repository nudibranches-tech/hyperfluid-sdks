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
/// One row of the tier catalog: the resources a new container app gets with this tier, and its
/// bonus.
/// </summary>
public sealed partial record ResourceTierCatalogEntry
{
    /// <summary>
    /// The free burst given away above the sold envelope
    /// (<c>cpu_limit_millis - entitlement_cpu_millis</c>).
    /// </summary>
    [JsonPropertyName("bonus_cpu_millis")]
    public required long BonusCpuMillis { get; init; }

    /// <summary>
    /// The burst ceiling, in millicores: derived from <c>entitlement_cpu_millis</c> by the platform's
    /// settings, with a minimum.
    /// </summary>
    [JsonPropertyName("cpu_limit_millis")]
    public required long CpuLimitMillis { get; init; }

    /// <summary>
    /// What the scheduler reserves, in millicores: the share of <c>entitlement_cpu_millis</c> set by the
    /// platform.
    /// </summary>
    [JsonPropertyName("cpu_request_millis")]
    public required long CpuRequestMillis { get; init; }

    /// <summary>
    /// What the customer buys and is billed for.
    /// </summary>
    [JsonPropertyName("entitlement_cpu_millis")]
    public required long EntitlementCpuMillis { get; init; }

    /// <summary>
    /// Memory request and limit (equal — RAM does not get a burst ceiling).
    /// </summary>
    [JsonPropertyName("memory")]
    public required string Memory { get; init; }

    /// <summary>The <c>tier</c> property.</summary>
    [JsonPropertyName("tier")]
    public required ResourceTier Tier { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(ResourceTierCatalogEntry? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(BonusCpuMillis, other.BonusCpuMillis)
        && global::Hyperfluid.Equality.Equal(CpuLimitMillis, other.CpuLimitMillis)
        && global::Hyperfluid.Equality.Equal(CpuRequestMillis, other.CpuRequestMillis)
        && global::Hyperfluid.Equality.Equal(EntitlementCpuMillis, other.EntitlementCpuMillis)
        && global::Hyperfluid.Equality.Equal(Memory, other.Memory)
        && global::Hyperfluid.Equality.Equal(Tier, other.Tier)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(BonusCpuMillis));
        hash.Add(global::Hyperfluid.Equality.Hash(CpuLimitMillis));
        hash.Add(global::Hyperfluid.Equality.Hash(CpuRequestMillis));
        hash.Add(global::Hyperfluid.Equality.Hash(EntitlementCpuMillis));
        hash.Add(global::Hyperfluid.Equality.Hash(Memory));
        hash.Add(global::Hyperfluid.Equality.Hash(Tier));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

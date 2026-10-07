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
/// One row of the tier catalog: everything <c>ResourceTier::to_resource_requirements</c>
/// would put on a new container app's CRD spec, plus the derived bonus,
/// spelled out for direct display rather than requiring the frontend to
/// parse <c>"312m"</c>-style quantity strings.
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
    /// The burst ceiling: <c>CaasTierConfig::limit_ratio</c> of
    /// <c>entitlement_cpu_millis</c>, floored at <c>CaasTierConfig::limit_floor_millis</c>.
    /// </summary>
    [JsonPropertyName("cpu_limit_millis")]
    public required long CpuLimitMillis { get; init; }

    /// <summary>
    /// What the scheduler actually reserves: <c>CaasTierConfig::reserved_ratio</c>
    /// of <c>entitlement_cpu_millis</c>.
    /// </summary>
    [JsonPropertyName("cpu_request_millis")]
    public required long CpuRequestMillis { get; init; }

    /// <summary>
    /// What the customer buys and is billed for (ADR-0012 <c>× replicas</c>).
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

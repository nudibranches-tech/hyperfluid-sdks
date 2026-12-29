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
/// Explicit CPU + memory for a "custom" flavor — the alternative to <c>resource_tier</c> for a
/// customer whose workload sits between two catalog tiers. Mutually exclusive with <c>resource_tier</c>:
/// a request setting both is refused.
/// </summary>
public sealed partial record CustomResourceInput
{
    /// <summary>
    /// Sold/billed CPU entitlement, in millicores. From 50 to 8000. The request and the limit are
    /// derived from it, as for a tier.
    /// </summary>
    [JsonPropertyName("cpu_millis")]
    public required long CpuMillis { get; init; }

    /// <summary>
    /// Memory, in MiB. From 64 to 8192. Request and limit are both set to this value — memory never
    /// gets a burst ceiling, the same rule every tier follows.
    /// </summary>
    [JsonPropertyName("memory_mib")]
    public required long MemoryMib { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(CustomResourceInput? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(CpuMillis, other.CpuMillis)
        && global::Hyperfluid.Equality.Equal(MemoryMib, other.MemoryMib)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(CpuMillis));
        hash.Add(global::Hyperfluid.Equality.Hash(MemoryMib));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

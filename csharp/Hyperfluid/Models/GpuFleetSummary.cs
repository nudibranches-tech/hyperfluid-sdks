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
/// Fleet-wide GPU aggregates — always visible to any authenticated org member
/// (shared physical infra, ADR-0023 §5).
/// </summary>
public sealed partial record GpuFleetSummary
{
    /// <summary>
    /// GPUs currently claimed by scheduled workloads (Σ per-node <c>allocated</c>).
    /// </summary>
    [JsonPropertyName("allocated")]
    public required int Allocated { get; init; }

    /// <summary>
    /// GPUs free right now (Σ per-node <c>free</c>).
    /// </summary>
    [JsonPropertyName("free")]
    public required int Free { get; init; }

    /// <summary>
    /// Number of GPU nodes in the fleet.
    /// </summary>
    [JsonPropertyName("node_count")]
    public required int NodeCount { get; init; }

    /// <summary>
    /// Distinct GPU product models present (e.g. "AMD_Radeon_AI_PRO_R9700"),
    /// sorted, deduplicated.
    /// </summary>
    [JsonPropertyName("product_models")]
    public required IReadOnlyList<string> ProductModels { get; init; }

    /// <summary>
    /// Number of nodes currently schedulable (Ready &amp; not cordoned/tainted).
    /// </summary>
    [JsonPropertyName("schedulable_count")]
    public required int SchedulableCount { get; init; }

    /// <summary>
    /// Total schedulable GPUs across the fleet (Σ per-node <c>allocatable</c>).
    /// </summary>
    [JsonPropertyName("total")]
    public required int Total { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(GpuFleetSummary? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Allocated, other.Allocated)
        && global::Hyperfluid.Equality.Equal(Free, other.Free)
        && global::Hyperfluid.Equality.Equal(NodeCount, other.NodeCount)
        && global::Hyperfluid.Equality.Equal(ProductModels, other.ProductModels)
        && global::Hyperfluid.Equality.Equal(SchedulableCount, other.SchedulableCount)
        && global::Hyperfluid.Equality.Equal(Total, other.Total)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Allocated));
        hash.Add(global::Hyperfluid.Equality.Hash(Free));
        hash.Add(global::Hyperfluid.Equality.Hash(NodeCount));
        hash.Add(global::Hyperfluid.Equality.Hash(ProductModels));
        hash.Add(global::Hyperfluid.Equality.Hash(SchedulableCount));
        hash.Add(global::Hyperfluid.Equality.Hash(Total));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

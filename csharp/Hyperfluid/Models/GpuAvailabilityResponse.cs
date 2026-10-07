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
/// What the deploy surface needs to decide whether to offer the form at all,
/// and how big a GPU count it may offer (#3710).
/// </summary>
public sealed partial record GpuAvailabilityResponse
{
    /// <summary>
    /// Effective <c>max_gpus</c> for the org; <c>-1</c> = unlimited.
    /// </summary>
    [JsonPropertyName("budget")]
    public required long Budget { get; init; }

    /// <summary>
    /// <c>budget - held</c>, floored at 0; <c>-1</c> when unlimited.
    /// </summary>
    [JsonPropertyName("budget_remaining")]
    public required long BudgetRemaining { get; init; }

    /// <summary>
    /// <c>model_serving_enabled</c> for this org (deployment flag AND entitlement).
    /// <c>false</c> → the surface explains custom models are not enabled here.
    /// </summary>
    [JsonPropertyName("entitled")]
    public required bool Entitled { get; init; }

    /// <summary>
    /// Allocatable GPUs across the whole fleet, cordoned nodes included.
    /// </summary>
    [JsonPropertyName("fleet_allocatable")]
    public required int FleetAllocatable { get; init; }

    /// <summary>
    /// Free GPUs on SCHEDULABLE cluster nodes.
    /// </summary>
    [JsonPropertyName("fleet_free")]
    public required int FleetFree { get; init; }

    /// <summary>
    /// Allocatable GPUs on schedulable nodes — the denominator behind
    /// "0 of 4 available".
    /// </summary>
    [JsonPropertyName("fleet_schedulable_allocatable")]
    public required int FleetSchedulableAllocatable { get; init; }

    /// <summary>
    /// GPUs the org currently holds across every workload kind.
    /// </summary>
    [JsonPropertyName("held")]
    public required long Held { get; init; }

    /// <summary>
    /// The largest GPU count that could be satisfied right now:
    /// <c>min(budget_remaining, fleet_free)</c>. The dialog must never offer more.
    /// </summary>
    [JsonPropertyName("max_grantable")]
    public required int MaxGrantable { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(GpuAvailabilityResponse? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Budget, other.Budget)
        && global::Hyperfluid.Equality.Equal(BudgetRemaining, other.BudgetRemaining)
        && global::Hyperfluid.Equality.Equal(Entitled, other.Entitled)
        && global::Hyperfluid.Equality.Equal(FleetAllocatable, other.FleetAllocatable)
        && global::Hyperfluid.Equality.Equal(FleetFree, other.FleetFree)
        && global::Hyperfluid.Equality.Equal(FleetSchedulableAllocatable, other.FleetSchedulableAllocatable)
        && global::Hyperfluid.Equality.Equal(Held, other.Held)
        && global::Hyperfluid.Equality.Equal(MaxGrantable, other.MaxGrantable)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Budget));
        hash.Add(global::Hyperfluid.Equality.Hash(BudgetRemaining));
        hash.Add(global::Hyperfluid.Equality.Hash(Entitled));
        hash.Add(global::Hyperfluid.Equality.Hash(FleetAllocatable));
        hash.Add(global::Hyperfluid.Equality.Hash(FleetFree));
        hash.Add(global::Hyperfluid.Equality.Hash(FleetSchedulableAllocatable));
        hash.Add(global::Hyperfluid.Equality.Hash(Held));
        hash.Add(global::Hyperfluid.Equality.Hash(MaxGrantable));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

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
/// The placement of a workload.
/// </summary>
public sealed partial record WorkloadPlacementView
{
    /// <summary>The <c>current</c> property.</summary>
    [JsonPropertyName("current")]
    public required WorkloadPlacementGroupRef Current { get; init; }

    /// <summary>The <c>pending</c> property.</summary>
    [JsonPropertyName("pending")]
    public WorkloadPlacementGroupRef? Pending { get; init; }

    /// <summary>
    /// The organization may no longer aim at the current group (its grant
    /// was revoked, D4). The workload keeps running and healing; a new
    /// workload cannot be placed there.
    /// </summary>
    [JsonPropertyName("revoked")]
    public required bool Revoked { get; init; }

    /// <summary>The <c>spread</c> property.</summary>
    [JsonPropertyName("spread")]
    public WorkloadSpreadView? Spread { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(WorkloadPlacementView? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Current, other.Current)
        && global::Hyperfluid.Equality.Equal(Pending, other.Pending)
        && global::Hyperfluid.Equality.Equal(Revoked, other.Revoked)
        && global::Hyperfluid.Equality.Equal(Spread, other.Spread)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Current));
        hash.Add(global::Hyperfluid.Equality.Hash(Pending));
        hash.Add(global::Hyperfluid.Equality.Hash(Revoked));
        hash.Add(global::Hyperfluid.Equality.Hash(Spread));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

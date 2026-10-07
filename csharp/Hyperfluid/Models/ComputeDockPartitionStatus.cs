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
/// Live node counts for one partition, mirrored from the CRD status by the
/// operator. Deliberately typed rather than passed through as raw JSON: this is
/// the only per-partition readiness signal the console and <c>hfctl</c> have.
/// </summary>
public sealed partial record ComputeDockPartitionStatus
{
    /// <summary>
    /// Partition name, matching the dock's CRD spec.
    /// </summary>
    [JsonPropertyName("name")]
    public required string Name { get; init; }

    /// <summary>
    /// Compute nodes currently <c>Ready</c>.
    /// </summary>
    /// <remarks>
    /// The alias is load-bearing: the operator serialises the CRD's
    /// <c>PartitionStatus</c> into the jsonb column, and that type is camelCase. No
    /// <c>serde(default)</c> on purpose — a shape this can no longer read must
    /// surface as "no counts yet", never as a confident <c>0</c>.
    /// </remarks>
    [JsonPropertyName("ready_nodes")]
    public required int ReadyNodes { get; init; }

    /// <summary>
    /// Desired replicas for this partition.
    /// </summary>
    [JsonPropertyName("total_nodes")]
    public required int TotalNodes { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(ComputeDockPartitionStatus? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Name, other.Name)
        && global::Hyperfluid.Equality.Equal(ReadyNodes, other.ReadyNodes)
        && global::Hyperfluid.Equality.Equal(TotalNodes, other.TotalNodes)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Name));
        hash.Add(global::Hyperfluid.Equality.Hash(ReadyNodes));
        hash.Add(global::Hyperfluid.Equality.Hash(TotalNodes));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

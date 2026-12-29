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
/// A compute partition: a set of nodes and its Slurm partition.
/// </summary>
public sealed partial record PartitionInput
{
    /// <summary>
    /// CPU per compute node (e.g. <c>"2"</c>).
    /// </summary>
    [JsonPropertyName("cpu")]
    public string? Cpu { get; init; }

    /// <summary>
    /// Whether this is the cluster's default partition.
    /// </summary>
    [JsonPropertyName("default")]
    public bool? Default { get; init; }

    /// <summary>
    /// GPUs per compute node. Omit for CPU-only partitions.
    /// </summary>
    [JsonPropertyName("gpu")]
    public int? Gpu { get; init; }

    /// <summary>
    /// Memory per compute node (e.g. <c>"4Gi"</c>).
    /// </summary>
    [JsonPropertyName("memory")]
    public string? Memory { get; init; }

    /// <summary>
    /// Partition name (DNS-1123 label, unique within the dock).
    /// </summary>
    [JsonPropertyName("name")]
    public required string Name { get; init; }

    /// <summary>
    /// Maximum compute nodes (also the partition <c>MaxNodes</c> cap).
    /// </summary>
    [JsonPropertyName("node_max")]
    public int? NodeMax { get; init; }

    /// <summary>
    /// Minimum running compute nodes (<c>0</c> = scale-to-zero).
    /// </summary>
    [JsonPropertyName("node_min")]
    public int? NodeMin { get; init; }

    /// <summary>
    /// Maximum wall-clock time for a job (Slurm <c>MaxTime</c>, e.g. <c>"04:00:00"</c>).
    /// </summary>
    [JsonPropertyName("walltime_max")]
    public string? WalltimeMax { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(PartitionInput? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Cpu, other.Cpu)
        && global::Hyperfluid.Equality.Equal(Default, other.Default)
        && global::Hyperfluid.Equality.Equal(Gpu, other.Gpu)
        && global::Hyperfluid.Equality.Equal(Memory, other.Memory)
        && global::Hyperfluid.Equality.Equal(Name, other.Name)
        && global::Hyperfluid.Equality.Equal(NodeMax, other.NodeMax)
        && global::Hyperfluid.Equality.Equal(NodeMin, other.NodeMin)
        && global::Hyperfluid.Equality.Equal(WalltimeMax, other.WalltimeMax)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Cpu));
        hash.Add(global::Hyperfluid.Equality.Hash(Default));
        hash.Add(global::Hyperfluid.Equality.Hash(Gpu));
        hash.Add(global::Hyperfluid.Equality.Hash(Memory));
        hash.Add(global::Hyperfluid.Equality.Hash(Name));
        hash.Add(global::Hyperfluid.Equality.Hash(NodeMax));
        hash.Add(global::Hyperfluid.Equality.Hash(NodeMin));
        hash.Add(global::Hyperfluid.Equality.Hash(WalltimeMax));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

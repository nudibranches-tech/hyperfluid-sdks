// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>ComputeDockCrdPartition</c> object.</summary>
public sealed partial record ComputeDockCrdPartition
{
    /// <summary>The <c>cpu</c> property.</summary>
    [JsonPropertyName("cpu")]
    public required string Cpu { get; init; }

    /// <summary>The <c>default</c> property.</summary>
    [JsonPropertyName("default")]
    public required bool Default { get; init; }

    /// <summary>The <c>gpu</c> property.</summary>
    [JsonPropertyName("gpu")]
    public int? Gpu { get; init; }

    /// <summary>The <c>memory</c> property.</summary>
    [JsonPropertyName("memory")]
    public required string Memory { get; init; }

    /// <summary>The <c>name</c> property.</summary>
    [JsonPropertyName("name")]
    public required string Name { get; init; }

    /// <summary>The <c>node_max</c> property.</summary>
    [JsonPropertyName("node_max")]
    public required int NodeMax { get; init; }

    /// <summary>The <c>node_min</c> property.</summary>
    [JsonPropertyName("node_min")]
    public required int NodeMin { get; init; }

    /// <summary>The <c>walltime_max</c> property.</summary>
    [JsonPropertyName("walltime_max")]
    public string? WalltimeMax { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(ComputeDockCrdPartition? other) =>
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

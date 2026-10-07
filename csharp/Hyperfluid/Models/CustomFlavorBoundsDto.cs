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
/// The envelope a <c>custom</c> flavor must fit in, as quantity strings.
/// </summary>
public sealed partial record CustomFlavorBoundsDto
{
    /// <summary>The <c>cpu_max</c> property.</summary>
    [JsonPropertyName("cpu_max")]
    public required string CpuMax { get; init; }

    /// <summary>The <c>cpu_min</c> property.</summary>
    [JsonPropertyName("cpu_min")]
    public required string CpuMin { get; init; }

    /// <summary>The <c>disk_max</c> property.</summary>
    [JsonPropertyName("disk_max")]
    public required string DiskMax { get; init; }

    /// <summary>The <c>disk_min</c> property.</summary>
    [JsonPropertyName("disk_min")]
    public required string DiskMin { get; init; }

    /// <summary>The <c>memory_max</c> property.</summary>
    [JsonPropertyName("memory_max")]
    public required string MemoryMax { get; init; }

    /// <summary>The <c>memory_min</c> property.</summary>
    [JsonPropertyName("memory_min")]
    public required string MemoryMin { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(CustomFlavorBoundsDto? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(CpuMax, other.CpuMax)
        && global::Hyperfluid.Equality.Equal(CpuMin, other.CpuMin)
        && global::Hyperfluid.Equality.Equal(DiskMax, other.DiskMax)
        && global::Hyperfluid.Equality.Equal(DiskMin, other.DiskMin)
        && global::Hyperfluid.Equality.Equal(MemoryMax, other.MemoryMax)
        && global::Hyperfluid.Equality.Equal(MemoryMin, other.MemoryMin)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(CpuMax));
        hash.Add(global::Hyperfluid.Equality.Hash(CpuMin));
        hash.Add(global::Hyperfluid.Equality.Hash(DiskMax));
        hash.Add(global::Hyperfluid.Equality.Hash(DiskMin));
        hash.Add(global::Hyperfluid.Equality.Hash(MemoryMax));
        hash.Add(global::Hyperfluid.Equality.Hash(MemoryMin));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

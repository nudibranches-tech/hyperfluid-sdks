// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>InstanceUsageDto</c> object.</summary>
public sealed partial record InstanceUsageDto
{
    /// <summary>The <c>cpu_millicores</c> property.</summary>
    [JsonPropertyName("cpu_millicores")]
    public double? CpuMillicores { get; init; }

    /// <summary>The <c>memory_mib</c> property.</summary>
    [JsonPropertyName("memory_mib")]
    public double? MemoryMib { get; init; }

    /// <summary>The <c>name</c> property.</summary>
    [JsonPropertyName("name")]
    public required string Name { get; init; }

    /// <summary>
    /// Container restarts of this instance over the range.
    /// </summary>
    [JsonPropertyName("restarts")]
    public required long Restarts { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(InstanceUsageDto? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(CpuMillicores, other.CpuMillicores)
        && global::Hyperfluid.Equality.Equal(MemoryMib, other.MemoryMib)
        && global::Hyperfluid.Equality.Equal(Name, other.Name)
        && global::Hyperfluid.Equality.Equal(Restarts, other.Restarts)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(CpuMillicores));
        hash.Add(global::Hyperfluid.Equality.Hash(MemoryMib));
        hash.Add(global::Hyperfluid.Equality.Hash(Name));
        hash.Add(global::Hyperfluid.Equality.Hash(Restarts));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

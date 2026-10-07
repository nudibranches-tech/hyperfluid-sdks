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
/// What a flavor resolves to on the pod, as the operator renders it —
/// request = limit on each container, and the data-root PVC size.
/// </summary>
public sealed partial record RunnerResourcesDto
{
    /// <summary>The <c>dind_cpu</c> property.</summary>
    [JsonPropertyName("dind_cpu")]
    public required string DindCpu { get; init; }

    /// <summary>The <c>dind_memory</c> property.</summary>
    [JsonPropertyName("dind_memory")]
    public required string DindMemory { get; init; }

    /// <summary>
    /// Docker data root (the Block-mode OCI store PVC).
    /// </summary>
    [JsonPropertyName("disk")]
    public required string Disk { get; init; }

    /// <summary>The <c>runner_cpu</c> property.</summary>
    [JsonPropertyName("runner_cpu")]
    public required string RunnerCpu { get; init; }

    /// <summary>The <c>runner_memory</c> property.</summary>
    [JsonPropertyName("runner_memory")]
    public required string RunnerMemory { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(RunnerResourcesDto? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(DindCpu, other.DindCpu)
        && global::Hyperfluid.Equality.Equal(DindMemory, other.DindMemory)
        && global::Hyperfluid.Equality.Equal(Disk, other.Disk)
        && global::Hyperfluid.Equality.Equal(RunnerCpu, other.RunnerCpu)
        && global::Hyperfluid.Equality.Equal(RunnerMemory, other.RunnerMemory)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(DindCpu));
        hash.Add(global::Hyperfluid.Equality.Hash(DindMemory));
        hash.Add(global::Hyperfluid.Equality.Hash(Disk));
        hash.Add(global::Hyperfluid.Equality.Hash(RunnerCpu));
        hash.Add(global::Hyperfluid.Equality.Hash(RunnerMemory));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

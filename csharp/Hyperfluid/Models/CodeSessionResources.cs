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
/// The sandbox's live usage against the limits of its size. A field is
/// <c>null</c> when it could not be measured (no metrics-server, a failed exec, no
/// limit set); a CPU of 0 is an idle sandbox.
/// </summary>
public sealed partial record CodeSessionResources
{
    /// <summary>The <c>cpu_limit_millicores</c> property.</summary>
    [JsonPropertyName("cpu_limit_millicores")]
    public long? CpuLimitMillicores { get; init; }

    /// <summary>
    /// CPU used, summed over the pod's containers.
    /// </summary>
    [JsonPropertyName("cpu_millicores")]
    public long? CpuMillicores { get; init; }

    /// <summary>The <c>disk_total_bytes</c> property.</summary>
    [JsonPropertyName("disk_total_bytes")]
    public long? DiskTotalBytes { get; init; }

    /// <summary>
    /// Used and total size of the workspace volume.
    /// </summary>
    [JsonPropertyName("disk_used_bytes")]
    public long? DiskUsedBytes { get; init; }

    /// <summary>
    /// When the sandbox was measured; readings are shared for a few seconds.
    /// </summary>
    [JsonPropertyName("measured_at")]
    public required DateTimeOffset MeasuredAt { get; init; }

    /// <summary>
    /// Memory used, summed over the pod's containers.
    /// </summary>
    [JsonPropertyName("memory_bytes")]
    public long? MemoryBytes { get; init; }

    /// <summary>The <c>memory_limit_bytes</c> property.</summary>
    [JsonPropertyName("memory_limit_bytes")]
    public long? MemoryLimitBytes { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(CodeSessionResources? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(CpuLimitMillicores, other.CpuLimitMillicores)
        && global::Hyperfluid.Equality.Equal(CpuMillicores, other.CpuMillicores)
        && global::Hyperfluid.Equality.Equal(DiskTotalBytes, other.DiskTotalBytes)
        && global::Hyperfluid.Equality.Equal(DiskUsedBytes, other.DiskUsedBytes)
        && global::Hyperfluid.Equality.Equal(MeasuredAt, other.MeasuredAt)
        && global::Hyperfluid.Equality.Equal(MemoryBytes, other.MemoryBytes)
        && global::Hyperfluid.Equality.Equal(MemoryLimitBytes, other.MemoryLimitBytes)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(CpuLimitMillicores));
        hash.Add(global::Hyperfluid.Equality.Hash(CpuMillicores));
        hash.Add(global::Hyperfluid.Equality.Hash(DiskTotalBytes));
        hash.Add(global::Hyperfluid.Equality.Hash(DiskUsedBytes));
        hash.Add(global::Hyperfluid.Equality.Hash(MeasuredAt));
        hash.Add(global::Hyperfluid.Equality.Hash(MemoryBytes));
        hash.Add(global::Hyperfluid.Equality.Hash(MemoryLimitBytes));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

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
/// Live resource usage for a workstation pod. Every field is independently
/// nullable: a <c>null</c> means "couldn't be measured right now" (metrics-server
/// unavailable, exec failed, no limit set), not zero.
/// </summary>
public sealed partial record DevWorkstationMetrics
{
    /// <summary>
    /// Sum of container CPU limits, in millicores. <c>null</c> when no limit is set.
    /// </summary>
    [JsonPropertyName("cpu_limit_millicores")]
    public long? CpuLimitMillicores { get; init; }

    /// <summary>
    /// CPU currently used, in millicores. From the metrics API when available,
    /// otherwise sampled from the container cgroup. <c>null</c> only when both fail.
    /// </summary>
    [JsonPropertyName("cpu_millicores")]
    public long? CpuMillicores { get; init; }

    /// <summary>
    /// Total bytes of the <c>/workspace</c> volume. <c>null</c> when the <c>df</c> exec failed.
    /// </summary>
    [JsonPropertyName("disk_total_bytes")]
    public long? DiskTotalBytes { get; init; }

    /// <summary>
    /// Bytes used on the <c>/workspace</c> volume. <c>null</c> when the <c>df</c> exec failed.
    /// </summary>
    [JsonPropertyName("disk_used_bytes")]
    public long? DiskUsedBytes { get; init; }

    /// <summary>
    /// Memory currently used, in bytes. From the metrics API when available,
    /// otherwise read from the container cgroup. <c>null</c> only when both fail.
    /// </summary>
    [JsonPropertyName("memory_bytes")]
    public long? MemoryBytes { get; init; }

    /// <summary>
    /// Sum of container memory limits, in bytes. <c>null</c> when no limit is set.
    /// </summary>
    [JsonPropertyName("memory_limit_bytes")]
    public long? MemoryLimitBytes { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(DevWorkstationMetrics? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(CpuLimitMillicores, other.CpuLimitMillicores)
        && global::Hyperfluid.Equality.Equal(CpuMillicores, other.CpuMillicores)
        && global::Hyperfluid.Equality.Equal(DiskTotalBytes, other.DiskTotalBytes)
        && global::Hyperfluid.Equality.Equal(DiskUsedBytes, other.DiskUsedBytes)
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
        hash.Add(global::Hyperfluid.Equality.Hash(MemoryBytes));
        hash.Add(global::Hyperfluid.Equality.Hash(MemoryLimitBytes));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

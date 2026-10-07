// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>ContainerAppUsageDto</c> object.</summary>
public sealed partial record ContainerAppUsageDto
{
    /// <summary>The <c>app_id</c> property.</summary>
    [JsonPropertyName("app_id")]
    public required Guid AppId { get; init; }

    /// <summary>
    /// The vCPU sold per instance, in millicores: what a CPU percentage is
    /// read against. The instance may burst a little above it.
    /// </summary>
    [JsonPropertyName("cpu_allocation_millicores")]
    public required int CpuAllocationMillicores { get; init; }

    /// <summary>
    /// CPU in use, in millicores, summed over the app's instances. Every
    /// container of an instance counts, sidecars included, as on the app's
    /// own metrics panels.
    /// </summary>
    [JsonPropertyName("cpu_millicores")]
    public required IReadOnlyList<MetricPointDto> CpuMillicores { get; init; }

    /// <summary>
    /// Instances running at the end of the range, with their latest figures.
    /// </summary>
    [JsonPropertyName("instances")]
    public required IReadOnlyList<InstanceUsageDto> Instances { get; init; }

    /// <summary>
    /// The memory limit of each instance, in MiB. An instance that reaches it
    /// is killed and restarted.
    /// </summary>
    [JsonPropertyName("memory_limit_mib")]
    public required int MemoryLimitMib { get; init; }

    /// <summary>
    /// Memory working set, in MiB, summed over the app's instances (every
    /// container, sidecars included). Read against <c>memory_limit_mib</c>, the
    /// app container's own limit, it slightly overstates how close the app
    /// is to being killed when it runs a sidecar.
    /// </summary>
    [JsonPropertyName("memory_mib")]
    public required IReadOnlyList<MetricPointDto> MemoryMib { get; init; }

    /// <summary>
    /// Container restarts over the range, replaced instances included.
    /// </summary>
    [JsonPropertyName("restarts")]
    public required long Restarts { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(ContainerAppUsageDto? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(AppId, other.AppId)
        && global::Hyperfluid.Equality.Equal(CpuAllocationMillicores, other.CpuAllocationMillicores)
        && global::Hyperfluid.Equality.Equal(CpuMillicores, other.CpuMillicores)
        && global::Hyperfluid.Equality.Equal(Instances, other.Instances)
        && global::Hyperfluid.Equality.Equal(MemoryLimitMib, other.MemoryLimitMib)
        && global::Hyperfluid.Equality.Equal(MemoryMib, other.MemoryMib)
        && global::Hyperfluid.Equality.Equal(Restarts, other.Restarts)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(AppId));
        hash.Add(global::Hyperfluid.Equality.Hash(CpuAllocationMillicores));
        hash.Add(global::Hyperfluid.Equality.Hash(CpuMillicores));
        hash.Add(global::Hyperfluid.Equality.Hash(Instances));
        hash.Add(global::Hyperfluid.Equality.Hash(MemoryLimitMib));
        hash.Add(global::Hyperfluid.Equality.Hash(MemoryMib));
        hash.Add(global::Hyperfluid.Equality.Hash(Restarts));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

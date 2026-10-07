// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>TrinoInternalConfigResponse</c> object.</summary>
public sealed partial record TrinoInternalConfigResponse
{
    /// <summary>The <c>coordinator_cpu</c> property.</summary>
    [JsonPropertyName("coordinator_cpu")]
    public string? CoordinatorCpu { get; init; }

    /// <summary>The <c>coordinator_memory</c> property.</summary>
    [JsonPropertyName("coordinator_memory")]
    public string? CoordinatorMemory { get; init; }

    /// <summary>The <c>hash_partition_count</c> property.</summary>
    [JsonPropertyName("hash_partition_count")]
    public int? HashPartitionCount { get; init; }

    /// <summary>The <c>max_memory_per_node</c> property.</summary>
    [JsonPropertyName("max_memory_per_node")]
    public string? MaxMemoryPerNode { get; init; }

    /// <summary>The <c>query_max_execution_time</c> property.</summary>
    [JsonPropertyName("query_max_execution_time")]
    public string? QueryMaxExecutionTime { get; init; }

    /// <summary>The <c>query_max_memory</c> property.</summary>
    [JsonPropertyName("query_max_memory")]
    public string? QueryMaxMemory { get; init; }

    /// <summary>The <c>task_concurrency</c> property.</summary>
    [JsonPropertyName("task_concurrency")]
    public int? TaskConcurrency { get; init; }

    /// <summary>The <c>worker_auto_scaling</c> property.</summary>
    [JsonPropertyName("worker_auto_scaling")]
    public WorkerAutoScalingResponse? WorkerAutoScaling { get; init; }

    /// <summary>The <c>worker_cpu</c> property.</summary>
    [JsonPropertyName("worker_cpu")]
    public string? WorkerCpu { get; init; }

    /// <summary>The <c>worker_memory</c> property.</summary>
    [JsonPropertyName("worker_memory")]
    public string? WorkerMemory { get; init; }

    /// <summary>The <c>worker_replicas</c> property.</summary>
    [JsonPropertyName("worker_replicas")]
    public required int WorkerReplicas { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(TrinoInternalConfigResponse? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(CoordinatorCpu, other.CoordinatorCpu)
        && global::Hyperfluid.Equality.Equal(CoordinatorMemory, other.CoordinatorMemory)
        && global::Hyperfluid.Equality.Equal(HashPartitionCount, other.HashPartitionCount)
        && global::Hyperfluid.Equality.Equal(MaxMemoryPerNode, other.MaxMemoryPerNode)
        && global::Hyperfluid.Equality.Equal(QueryMaxExecutionTime, other.QueryMaxExecutionTime)
        && global::Hyperfluid.Equality.Equal(QueryMaxMemory, other.QueryMaxMemory)
        && global::Hyperfluid.Equality.Equal(TaskConcurrency, other.TaskConcurrency)
        && global::Hyperfluid.Equality.Equal(WorkerAutoScaling, other.WorkerAutoScaling)
        && global::Hyperfluid.Equality.Equal(WorkerCpu, other.WorkerCpu)
        && global::Hyperfluid.Equality.Equal(WorkerMemory, other.WorkerMemory)
        && global::Hyperfluid.Equality.Equal(WorkerReplicas, other.WorkerReplicas)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(CoordinatorCpu));
        hash.Add(global::Hyperfluid.Equality.Hash(CoordinatorMemory));
        hash.Add(global::Hyperfluid.Equality.Hash(HashPartitionCount));
        hash.Add(global::Hyperfluid.Equality.Hash(MaxMemoryPerNode));
        hash.Add(global::Hyperfluid.Equality.Hash(QueryMaxExecutionTime));
        hash.Add(global::Hyperfluid.Equality.Hash(QueryMaxMemory));
        hash.Add(global::Hyperfluid.Equality.Hash(TaskConcurrency));
        hash.Add(global::Hyperfluid.Equality.Hash(WorkerAutoScaling));
        hash.Add(global::Hyperfluid.Equality.Hash(WorkerCpu));
        hash.Add(global::Hyperfluid.Equality.Hash(WorkerMemory));
        hash.Add(global::Hyperfluid.Equality.Hash(WorkerReplicas));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

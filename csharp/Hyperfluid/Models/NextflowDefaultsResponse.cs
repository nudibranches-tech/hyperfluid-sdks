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
/// Platform defaults an absent environment/run field resolves to at reconcile
/// (ADR-0050 §5) - read straight off <c>hf_lib_domain_nextflow</c>'s constants, so
/// this is the single source of truth the frontend's placeholders follow
/// instead of a hand-copied TypeScript duplicate that can drift.
/// </summary>
public sealed partial record NextflowDefaultsResponse
{
    /// <summary>
    /// Default head CPU (request and limit).
    /// </summary>
    [JsonPropertyName("head_cpu")]
    public required string HeadCpu { get; init; }

    /// <summary>
    /// Default head memory (request and limit).
    /// </summary>
    [JsonPropertyName("head_memory")]
    public required string HeadMemory { get; init; }

    /// <summary>
    /// Ceiling on <c>spec.buckets</c>.
    /// </summary>
    [JsonPropertyName("max_buckets")]
    public required int MaxBuckets { get; init; }

    /// <summary>
    /// Largest accepted environment <c>config</c> text, in bytes.
    /// </summary>
    [JsonPropertyName("max_config_bytes")]
    public required int MaxConfigBytes { get; init; }

    /// <summary>
    /// Largest accepted <c>params</c> document, in bytes.
    /// </summary>
    [JsonPropertyName("max_params_bytes")]
    public required int MaxParamsBytes { get; init; }

    /// <summary>
    /// Longest accepted run name.
    /// </summary>
    [JsonPropertyName("max_run_name_len")]
    public required int MaxRunNameLen { get; init; }

    /// <summary>
    /// Nextflow release the platform runtime image is built on.
    /// </summary>
    [JsonPropertyName("nextflow_version")]
    public required string NextflowVersion { get; init; }

    /// <summary>
    /// Default head wall-clock ceiling of a run, in minutes.
    /// </summary>
    [JsonPropertyName("run_timeout_minutes")]
    public required int RunTimeoutMinutes { get; init; }

    /// <summary>
    /// Default total CPU of the task namespace.
    /// </summary>
    [JsonPropertyName("task_cpu")]
    public required string TaskCpu { get; init; }

    /// <summary>
    /// Default <c>count/pods</c> ceiling of the task namespace.
    /// </summary>
    [JsonPropertyName("task_max_pods")]
    public required int TaskMaxPods { get; init; }

    /// <summary>
    /// Default total memory of the task namespace.
    /// </summary>
    [JsonPropertyName("task_memory")]
    public required string TaskMemory { get; init; }

    /// <summary>
    /// Default size of the shared work volume (a Kubernetes quantity).
    /// </summary>
    [JsonPropertyName("work_volume_size")]
    public required string WorkVolumeSize { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(NextflowDefaultsResponse? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(HeadCpu, other.HeadCpu)
        && global::Hyperfluid.Equality.Equal(HeadMemory, other.HeadMemory)
        && global::Hyperfluid.Equality.Equal(MaxBuckets, other.MaxBuckets)
        && global::Hyperfluid.Equality.Equal(MaxConfigBytes, other.MaxConfigBytes)
        && global::Hyperfluid.Equality.Equal(MaxParamsBytes, other.MaxParamsBytes)
        && global::Hyperfluid.Equality.Equal(MaxRunNameLen, other.MaxRunNameLen)
        && global::Hyperfluid.Equality.Equal(NextflowVersion, other.NextflowVersion)
        && global::Hyperfluid.Equality.Equal(RunTimeoutMinutes, other.RunTimeoutMinutes)
        && global::Hyperfluid.Equality.Equal(TaskCpu, other.TaskCpu)
        && global::Hyperfluid.Equality.Equal(TaskMaxPods, other.TaskMaxPods)
        && global::Hyperfluid.Equality.Equal(TaskMemory, other.TaskMemory)
        && global::Hyperfluid.Equality.Equal(WorkVolumeSize, other.WorkVolumeSize)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(HeadCpu));
        hash.Add(global::Hyperfluid.Equality.Hash(HeadMemory));
        hash.Add(global::Hyperfluid.Equality.Hash(MaxBuckets));
        hash.Add(global::Hyperfluid.Equality.Hash(MaxConfigBytes));
        hash.Add(global::Hyperfluid.Equality.Hash(MaxParamsBytes));
        hash.Add(global::Hyperfluid.Equality.Hash(MaxRunNameLen));
        hash.Add(global::Hyperfluid.Equality.Hash(NextflowVersion));
        hash.Add(global::Hyperfluid.Equality.Hash(RunTimeoutMinutes));
        hash.Add(global::Hyperfluid.Equality.Hash(TaskCpu));
        hash.Add(global::Hyperfluid.Equality.Hash(TaskMaxPods));
        hash.Add(global::Hyperfluid.Equality.Hash(TaskMemory));
        hash.Add(global::Hyperfluid.Equality.Hash(WorkVolumeSize));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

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
/// Runtime state of a Nextflow environment: its granted buckets, its unresolved allowlists.
/// </summary>
public sealed partial record NextflowCrdStatusResponse
{
    /// <summary>The <c>egress</c> property.</summary>
    [JsonPropertyName("egress")]
    public WorkloadEgressStatus? Egress { get; init; }

    /// <summary>The <c>granted_buckets</c> property.</summary>
    [JsonPropertyName("granted_buckets")]
    public required IReadOnlyList<string> GrantedBuckets { get; init; }

    /// <summary>The <c>message</c> property.</summary>
    [JsonPropertyName("message")]
    public string? Message { get; init; }

    /// <summary>
    /// <c>Pending</c> | <c>Provisioning</c> | <c>Ready</c> | <c>Error</c> | <c>Unknown</c>.
    /// </summary>
    [JsonPropertyName("phase")]
    public required string Phase { get; init; }

    /// <summary>The <c>runtime_image</c> property.</summary>
    [JsonPropertyName("runtime_image")]
    public string? RuntimeImage { get; init; }

    /// <summary>
    /// <c>status.observedGeneration == metadata.generation</c>. Without it a spec
    /// the platform has not looked at yet and one it has looked at and cannot
    /// satisfy render identically - mirrors <c>AirflowCrdStatusResponse</c>.
    /// </summary>
    [JsonPropertyName("spec_observed")]
    public required bool SpecObserved { get; init; }

    /// <summary>The <c>task_namespace</c> property.</summary>
    [JsonPropertyName("task_namespace")]
    public string? TaskNamespace { get; init; }

    /// <summary>The <c>work_volume_capacity</c> property.</summary>
    [JsonPropertyName("work_volume_capacity")]
    public string? WorkVolumeCapacity { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(NextflowCrdStatusResponse? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Egress, other.Egress)
        && global::Hyperfluid.Equality.Equal(GrantedBuckets, other.GrantedBuckets)
        && global::Hyperfluid.Equality.Equal(Message, other.Message)
        && global::Hyperfluid.Equality.Equal(Phase, other.Phase)
        && global::Hyperfluid.Equality.Equal(RuntimeImage, other.RuntimeImage)
        && global::Hyperfluid.Equality.Equal(SpecObserved, other.SpecObserved)
        && global::Hyperfluid.Equality.Equal(TaskNamespace, other.TaskNamespace)
        && global::Hyperfluid.Equality.Equal(WorkVolumeCapacity, other.WorkVolumeCapacity)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Egress));
        hash.Add(global::Hyperfluid.Equality.Hash(GrantedBuckets));
        hash.Add(global::Hyperfluid.Equality.Hash(Message));
        hash.Add(global::Hyperfluid.Equality.Hash(Phase));
        hash.Add(global::Hyperfluid.Equality.Hash(RuntimeImage));
        hash.Add(global::Hyperfluid.Equality.Hash(SpecObserved));
        hash.Add(global::Hyperfluid.Equality.Hash(TaskNamespace));
        hash.Add(global::Hyperfluid.Equality.Hash(WorkVolumeCapacity));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

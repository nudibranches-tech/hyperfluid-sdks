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
/// A single scanned container in a <c>WorkloadDetail</c>.
/// </summary>
public sealed partial record ContainerRow
{
    /// <summary>The <c>container</c> property.</summary>
    [JsonPropertyName("container")]
    public required string Container { get; init; }

    /// <summary>The <c>image_digest</c> property.</summary>
    [JsonPropertyName("image_digest")]
    public string? ImageDigest { get; init; }

    /// <summary>The <c>image_ref</c> property.</summary>
    [JsonPropertyName("image_ref")]
    public required string ImageRef { get; init; }

    /// <summary>The <c>init_container</c> property.</summary>
    [JsonPropertyName("init_container")]
    public required bool InitContainer { get; init; }

    /// <summary>
    /// Platform machinery rather than the organization's own container.
    /// Always <c>false</c> in an organization-facing response (those rows are
    /// filtered out, see [<c>Audience</c>]); the cockpit renders it as a badge.
    /// </summary>
    [JsonPropertyName("internal")]
    public required bool Internal { get; init; }

    /// <summary>The <c>last_termination_exit_code</c> property.</summary>
    [JsonPropertyName("last_termination_exit_code")]
    public int? LastTerminationExitCode { get; init; }

    /// <summary>The <c>last_termination_reason</c> property.</summary>
    [JsonPropertyName("last_termination_reason")]
    public string? LastTerminationReason { get; init; }

    /// <summary>The <c>node</c> property.</summary>
    [JsonPropertyName("node")]
    public string? Node { get; init; }

    /// <summary>The <c>pod</c> property.</summary>
    [JsonPropertyName("pod")]
    public required string Pod { get; init; }

    /// <summary>The <c>pod_phase</c> property.</summary>
    [JsonPropertyName("pod_phase")]
    public required string PodPhase { get; init; }

    /// <summary>The <c>pod_reason</c> property.</summary>
    [JsonPropertyName("pod_reason")]
    public string? PodReason { get; init; }

    /// <summary>The <c>ready</c> property.</summary>
    [JsonPropertyName("ready")]
    public required bool Ready { get; init; }

    /// <summary>The <c>restart_count</c> property.</summary>
    [JsonPropertyName("restart_count")]
    public required int RestartCount { get; init; }

    /// <summary>The <c>runtime_class</c> property.</summary>
    [JsonPropertyName("runtime_class")]
    public string? RuntimeClass { get; init; }

    /// <summary>The <c>waiting_reason</c> property.</summary>
    [JsonPropertyName("waiting_reason")]
    public string? WaitingReason { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(ContainerRow? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Container, other.Container)
        && global::Hyperfluid.Equality.Equal(ImageDigest, other.ImageDigest)
        && global::Hyperfluid.Equality.Equal(ImageRef, other.ImageRef)
        && global::Hyperfluid.Equality.Equal(InitContainer, other.InitContainer)
        && global::Hyperfluid.Equality.Equal(Internal, other.Internal)
        && global::Hyperfluid.Equality.Equal(LastTerminationExitCode, other.LastTerminationExitCode)
        && global::Hyperfluid.Equality.Equal(LastTerminationReason, other.LastTerminationReason)
        && global::Hyperfluid.Equality.Equal(Node, other.Node)
        && global::Hyperfluid.Equality.Equal(Pod, other.Pod)
        && global::Hyperfluid.Equality.Equal(PodPhase, other.PodPhase)
        && global::Hyperfluid.Equality.Equal(PodReason, other.PodReason)
        && global::Hyperfluid.Equality.Equal(Ready, other.Ready)
        && global::Hyperfluid.Equality.Equal(RestartCount, other.RestartCount)
        && global::Hyperfluid.Equality.Equal(RuntimeClass, other.RuntimeClass)
        && global::Hyperfluid.Equality.Equal(WaitingReason, other.WaitingReason)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Container));
        hash.Add(global::Hyperfluid.Equality.Hash(ImageDigest));
        hash.Add(global::Hyperfluid.Equality.Hash(ImageRef));
        hash.Add(global::Hyperfluid.Equality.Hash(InitContainer));
        hash.Add(global::Hyperfluid.Equality.Hash(Internal));
        hash.Add(global::Hyperfluid.Equality.Hash(LastTerminationExitCode));
        hash.Add(global::Hyperfluid.Equality.Hash(LastTerminationReason));
        hash.Add(global::Hyperfluid.Equality.Hash(Node));
        hash.Add(global::Hyperfluid.Equality.Hash(Pod));
        hash.Add(global::Hyperfluid.Equality.Hash(PodPhase));
        hash.Add(global::Hyperfluid.Equality.Hash(PodReason));
        hash.Add(global::Hyperfluid.Equality.Hash(Ready));
        hash.Add(global::Hyperfluid.Equality.Hash(RestartCount));
        hash.Add(global::Hyperfluid.Equality.Hash(RuntimeClass));
        hash.Add(global::Hyperfluid.Equality.Hash(WaitingReason));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

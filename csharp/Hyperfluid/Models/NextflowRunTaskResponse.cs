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
/// One task pod of a <c>NextflowRun</c> - a pod <c>nf-k8s</c> created for one process
/// invocation, labelled with the run (ADR-0050 §3).
/// </summary>
public sealed partial record NextflowRunTaskResponse
{
    /// <summary>
    /// Exit status of the task's container, once it has terminated.
    /// </summary>
    [JsonPropertyName("exit_code")]
    public int? ExitCode { get; init; }

    /// <summary>The <c>finished_at</c> property.</summary>
    [JsonPropertyName("finished_at")]
    public DateTimeOffset? FinishedAt { get; init; }

    /// <summary>
    /// Termination message, same fallback as <c>reason</c> (for <c>Unschedulable</c>,
    /// the scheduler's own message), capped at [<c>MAX_TASK_MESSAGE_BYTES</c>].
    /// </summary>
    [JsonPropertyName("message")]
    public string? Message { get; init; }

    /// <summary>The <c>name</c> property.</summary>
    [JsonPropertyName("name")]
    public required string Name { get; init; }

    /// <summary>The <c>node</c> property.</summary>
    [JsonPropertyName("node")]
    public string? Node { get; init; }

    /// <summary>
    /// Pod phase, or <c>Terminating</c> while a deletion is pending.
    /// </summary>
    [JsonPropertyName("phase")]
    public required string Phase { get; init; }

    /// <summary>
    /// <c>nextflow.io/processName</c>, when the pod carries it.
    /// </summary>
    [JsonPropertyName("process")]
    public string? Process { get; init; }

    /// <summary>
    /// Brief termination reason (<c>OOMKilled</c>, <c>Error</c>, …) from the
    /// container's own terminated state, or - when the container never ran
    /// at all - from the pod's own status (<c>DeadlineExceeded</c>, <c>Evicted</c>).
    /// A Pending pod the scheduler cannot place reports <c>Unschedulable</c>.
    /// </summary>
    [JsonPropertyName("reason")]
    public string? Reason { get; init; }

    /// <summary>The <c>started_at</c> property.</summary>
    [JsonPropertyName("started_at")]
    public DateTimeOffset? StartedAt { get; init; }

    /// <summary>
    /// <c>nextflow.io/taskName</c>, when the pod carries it.
    /// </summary>
    [JsonPropertyName("task_name")]
    public string? TaskName { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(NextflowRunTaskResponse? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(ExitCode, other.ExitCode)
        && global::Hyperfluid.Equality.Equal(FinishedAt, other.FinishedAt)
        && global::Hyperfluid.Equality.Equal(Message, other.Message)
        && global::Hyperfluid.Equality.Equal(Name, other.Name)
        && global::Hyperfluid.Equality.Equal(Node, other.Node)
        && global::Hyperfluid.Equality.Equal(Phase, other.Phase)
        && global::Hyperfluid.Equality.Equal(Process, other.Process)
        && global::Hyperfluid.Equality.Equal(Reason, other.Reason)
        && global::Hyperfluid.Equality.Equal(StartedAt, other.StartedAt)
        && global::Hyperfluid.Equality.Equal(TaskName, other.TaskName)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(ExitCode));
        hash.Add(global::Hyperfluid.Equality.Hash(FinishedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(Message));
        hash.Add(global::Hyperfluid.Equality.Hash(Name));
        hash.Add(global::Hyperfluid.Equality.Hash(Node));
        hash.Add(global::Hyperfluid.Equality.Hash(Phase));
        hash.Add(global::Hyperfluid.Equality.Hash(Process));
        hash.Add(global::Hyperfluid.Equality.Hash(Reason));
        hash.Add(global::Hyperfluid.Equality.Hash(StartedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(TaskName));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

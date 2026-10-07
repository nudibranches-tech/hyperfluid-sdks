// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>PipelineRun</c> object.</summary>
public sealed partial record PipelineRun
{
    /// <summary>The <c>average_step_duration_millis</c> property.</summary>
    [JsonPropertyName("average_step_duration_millis")]
    public required long AverageStepDurationMillis { get; init; }

    /// <summary>The <c>created_at</c> property.</summary>
    [JsonPropertyName("created_at")]
    public required DateTimeOffset CreatedAt { get; init; }

    /// <summary>The <c>failures</c> property.</summary>
    [JsonPropertyName("failures")]
    public required long Failures { get; init; }

    /// <summary>The <c>files_processed</c> property.</summary>
    [JsonPropertyName("files_processed")]
    public required long FilesProcessed { get; init; }

    /// <summary>The <c>files_scanned</c> property.</summary>
    [JsonPropertyName("files_scanned")]
    public required long FilesScanned { get; init; }

    /// <summary>
    /// The run still says <c>Running</c> but stopped sending heartbeats long enough
    /// ago that the console has given its in-flight references to someone
    /// else.
    /// </summary>
    /// <remarks>
    /// <para>
    /// Nothing ever flips such a row to a terminal status — a pod killed
    /// outright simply stops beating — so without this a dead run is
    /// indistinguishable from a working one. Computed on read, so it is true
    /// of rows written long before this field existed. Always <c>false</c> for a
    /// run that is not <c>Running</c>.
    /// </para>
    /// <para>
    /// Optional on the wire: a client built from this spec must still be able
    /// to read a console that predates the field, which is the normal state
    /// during a rolling deploy, or whenever someone's CLI is newer than their
    /// cluster. Absent means "no opinion", which reads the same as <c>false</c>.
    /// </para>
    /// </remarks>
    [JsonPropertyName("heartbeat_lost")]
    public bool? HeartbeatLost { get; init; }

    /// <summary>The <c>id</c> property.</summary>
    [JsonPropertyName("id")]
    public required Guid Id { get; init; }

    /// <summary>The <c>last_heartbeat_at</c> property.</summary>
    [JsonPropertyName("last_heartbeat_at")]
    public required DateTimeOffset LastHeartbeatAt { get; init; }

    /// <summary>The <c>organization_id</c> property.</summary>
    [JsonPropertyName("organization_id")]
    public required Guid OrganizationId { get; init; }

    /// <summary>The <c>pipeline_id</c> property.</summary>
    [JsonPropertyName("pipeline_id")]
    public required Guid PipelineId { get; init; }

    /// <summary>
    /// Name of the pod that executed the run, reported by the executor via the
    /// downward API. Scopes the run's log query to that pod's collected stream
    /// (ADR-0020); <c>None</c> falls back to the console-written stream.
    /// </summary>
    [JsonPropertyName("pod_name")]
    public string? PodName { get; init; }

    /// <summary>The <c>run_duration_millis</c> property.</summary>
    [JsonPropertyName("run_duration_millis")]
    public required long RunDurationMillis { get; init; }

    /// <summary>The <c>status</c> property.</summary>
    [JsonPropertyName("status")]
    public required PipelineRunStatus Status { get; init; }

    /// <summary>The <c>updated_at</c> property.</summary>
    [JsonPropertyName("updated_at")]
    public required DateTimeOffset UpdatedAt { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(PipelineRun? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(AverageStepDurationMillis, other.AverageStepDurationMillis)
        && global::Hyperfluid.Equality.Equal(CreatedAt, other.CreatedAt)
        && global::Hyperfluid.Equality.Equal(Failures, other.Failures)
        && global::Hyperfluid.Equality.Equal(FilesProcessed, other.FilesProcessed)
        && global::Hyperfluid.Equality.Equal(FilesScanned, other.FilesScanned)
        && global::Hyperfluid.Equality.Equal(HeartbeatLost, other.HeartbeatLost)
        && global::Hyperfluid.Equality.Equal(Id, other.Id)
        && global::Hyperfluid.Equality.Equal(LastHeartbeatAt, other.LastHeartbeatAt)
        && global::Hyperfluid.Equality.Equal(OrganizationId, other.OrganizationId)
        && global::Hyperfluid.Equality.Equal(PipelineId, other.PipelineId)
        && global::Hyperfluid.Equality.Equal(PodName, other.PodName)
        && global::Hyperfluid.Equality.Equal(RunDurationMillis, other.RunDurationMillis)
        && global::Hyperfluid.Equality.Equal(Status, other.Status)
        && global::Hyperfluid.Equality.Equal(UpdatedAt, other.UpdatedAt)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(AverageStepDurationMillis));
        hash.Add(global::Hyperfluid.Equality.Hash(CreatedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(Failures));
        hash.Add(global::Hyperfluid.Equality.Hash(FilesProcessed));
        hash.Add(global::Hyperfluid.Equality.Hash(FilesScanned));
        hash.Add(global::Hyperfluid.Equality.Hash(HeartbeatLost));
        hash.Add(global::Hyperfluid.Equality.Hash(Id));
        hash.Add(global::Hyperfluid.Equality.Hash(LastHeartbeatAt));
        hash.Add(global::Hyperfluid.Equality.Hash(OrganizationId));
        hash.Add(global::Hyperfluid.Equality.Hash(PipelineId));
        hash.Add(global::Hyperfluid.Equality.Hash(PodName));
        hash.Add(global::Hyperfluid.Equality.Hash(RunDurationMillis));
        hash.Add(global::Hyperfluid.Equality.Hash(Status));
        hash.Add(global::Hyperfluid.Equality.Hash(UpdatedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

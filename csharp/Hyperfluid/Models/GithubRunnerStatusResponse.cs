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
/// Lifecycle status of the pool.
/// </summary>
public sealed partial record GithubRunnerStatusResponse
{
    /// <summary>
    /// Total live runner pods (idle + busy).
    /// </summary>
    [JsonPropertyName("current_runners")]
    public required int CurrentRunners { get; init; }

    /// <summary>The <c>egress</c> property.</summary>
    [JsonPropertyName("egress")]
    public WorkloadEgressStatus? Egress { get; init; }

    /// <summary>
    /// Runners in a failed state.
    /// </summary>
    [JsonPropertyName("failed_runners")]
    public required int FailedRunners { get; init; }

    /// <summary>
    /// Human-readable status message (last error or transition reason).
    /// </summary>
    [JsonPropertyName("message")]
    public string? Message { get; init; }

    /// <summary>
    /// Runners still starting up.
    /// </summary>
    [JsonPropertyName("pending_runners")]
    public required int PendingRunners { get; init; }

    /// <summary>
    /// <c>"Pending"</c>, <c>"Provisioning"</c>, <c>"Running"</c>, <c>"Failed"</c>; <c>null</c> until the platform has
    /// reported it.
    /// </summary>
    [JsonPropertyName("phase")]
    public string? Phase { get; init; }

    /// <summary>
    /// The scale-set name this pool is registered under with GitHub — the exact value a workflow
    /// must put in <c>runs-on:</c>. Either the pool's <c>runs_on</c> or, when that is unset, the name the
    /// platform derives (it is namespace-scoped, so two harbors of one org can both run a pool
    /// called <c>ci</c>). <c>null</c> until the platform has published it.
    /// </summary>
    [JsonPropertyName("runner_scale_set_name")]
    public string? RunnerScaleSetName { get; init; }

    /// <summary>
    /// Runners currently executing a job.
    /// </summary>
    [JsonPropertyName("running_runners")]
    public required int RunningRunners { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(GithubRunnerStatusResponse? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(CurrentRunners, other.CurrentRunners)
        && global::Hyperfluid.Equality.Equal(Egress, other.Egress)
        && global::Hyperfluid.Equality.Equal(FailedRunners, other.FailedRunners)
        && global::Hyperfluid.Equality.Equal(Message, other.Message)
        && global::Hyperfluid.Equality.Equal(PendingRunners, other.PendingRunners)
        && global::Hyperfluid.Equality.Equal(Phase, other.Phase)
        && global::Hyperfluid.Equality.Equal(RunnerScaleSetName, other.RunnerScaleSetName)
        && global::Hyperfluid.Equality.Equal(RunningRunners, other.RunningRunners)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(CurrentRunners));
        hash.Add(global::Hyperfluid.Equality.Hash(Egress));
        hash.Add(global::Hyperfluid.Equality.Hash(FailedRunners));
        hash.Add(global::Hyperfluid.Equality.Hash(Message));
        hash.Add(global::Hyperfluid.Equality.Hash(PendingRunners));
        hash.Add(global::Hyperfluid.Equality.Hash(Phase));
        hash.Add(global::Hyperfluid.Equality.Hash(RunnerScaleSetName));
        hash.Add(global::Hyperfluid.Equality.Hash(RunningRunners));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

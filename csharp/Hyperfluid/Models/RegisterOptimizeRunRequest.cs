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
/// The runner claiming a run before it starts working.
/// </summary>
/// <remarks>
/// <c>run_id</c> is present for a manual trigger (the console created the row so the
/// UI could show it immediately) and absent for a scheduled one, where the row
/// is created here — which is why a cron run appears in the history at all.
/// </remarks>
public sealed partial record RegisterOptimizeRunRequest
{
    /// <summary>The <c>job_name</c> property.</summary>
    [JsonPropertyName("job_name")]
    public string? JobName { get; init; }

    /// <summary>The <c>namespace</c> property.</summary>
    [JsonPropertyName("namespace")]
    public string? Namespace { get; init; }

    /// <summary>The <c>pod_name</c> property.</summary>
    [JsonPropertyName("pod_name")]
    public string? PodName { get; init; }

    /// <summary>The <c>run_id</c> property.</summary>
    [JsonPropertyName("run_id")]
    public Guid? RunId { get; init; }

    /// <summary>The <c>trigger_source</c> property.</summary>
    [JsonPropertyName("trigger_source")]
    public string? TriggerSource { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(RegisterOptimizeRunRequest? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(JobName, other.JobName)
        && global::Hyperfluid.Equality.Equal(Namespace, other.Namespace)
        && global::Hyperfluid.Equality.Equal(PodName, other.PodName)
        && global::Hyperfluid.Equality.Equal(RunId, other.RunId)
        && global::Hyperfluid.Equality.Equal(TriggerSource, other.TriggerSource)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(JobName));
        hash.Add(global::Hyperfluid.Equality.Hash(Namespace));
        hash.Add(global::Hyperfluid.Equality.Hash(PodName));
        hash.Add(global::Hyperfluid.Equality.Hash(RunId));
        hash.Add(global::Hyperfluid.Equality.Hash(TriggerSource));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

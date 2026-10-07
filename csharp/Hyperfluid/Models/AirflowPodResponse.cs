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
/// One pod of an Airflow environment — a platform component in the Harbor
/// namespace, or a KubernetesExecutor task pod in the environment's task
/// namespace.
/// </summary>
public sealed partial record AirflowPodResponse
{
    /// <summary>
    /// <c>api-server</c> | <c>scheduler</c> | <c>dag-processor</c> | <c>triggerer</c> |
    /// <c>db-migrate</c> | <c>task</c>.
    /// </summary>
    [JsonPropertyName("component")]
    public required string Component { get; init; }

    /// <summary>The <c>name</c> property.</summary>
    [JsonPropertyName("name")]
    public required string Name { get; init; }

    /// <summary>
    /// Namespace the pod runs in (components: the Harbor workload namespace;
    /// tasks: the environment's task namespace).
    /// </summary>
    [JsonPropertyName("namespace")]
    public required string Namespace { get; init; }

    /// <summary>
    /// Pod phase, or <c>Terminating</c> while a deletion is pending.
    /// </summary>
    [JsonPropertyName("phase")]
    public required string Phase { get; init; }

    /// <summary>The <c>ready</c> property.</summary>
    [JsonPropertyName("ready")]
    public required bool Ready { get; init; }

    /// <summary>The <c>restarts</c> property.</summary>
    [JsonPropertyName("restarts")]
    public required int Restarts { get; init; }

    /// <summary>The <c>started_at</c> property.</summary>
    [JsonPropertyName("started_at")]
    public string? StartedAt { get; init; }

    /// <summary>
    /// Why a non-ready pod is unhealthy — <c>"&lt;reason&gt;: &lt;message&gt;"</c> (e.g.
    /// <c>CrashLoopBackOff: back-off 5m0s restarting failed container…</c>). <c>None</c>
    /// when ready.
    /// </summary>
    [JsonPropertyName("status_detail")]
    public string? StatusDetail { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(AirflowPodResponse? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Component, other.Component)
        && global::Hyperfluid.Equality.Equal(Name, other.Name)
        && global::Hyperfluid.Equality.Equal(Namespace, other.Namespace)
        && global::Hyperfluid.Equality.Equal(Phase, other.Phase)
        && global::Hyperfluid.Equality.Equal(Ready, other.Ready)
        && global::Hyperfluid.Equality.Equal(Restarts, other.Restarts)
        && global::Hyperfluid.Equality.Equal(StartedAt, other.StartedAt)
        && global::Hyperfluid.Equality.Equal(StatusDetail, other.StatusDetail)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Component));
        hash.Add(global::Hyperfluid.Equality.Hash(Name));
        hash.Add(global::Hyperfluid.Equality.Hash(Namespace));
        hash.Add(global::Hyperfluid.Equality.Hash(Phase));
        hash.Add(global::Hyperfluid.Equality.Hash(Ready));
        hash.Add(global::Hyperfluid.Equality.Hash(Restarts));
        hash.Add(global::Hyperfluid.Equality.Hash(StartedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(StatusDetail));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

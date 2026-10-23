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
/// Horizontal autoscaling of a ContainerApp, reconciled into a KEDA
/// <c>ScaledObject</c>.
/// </summary>
/// <remarks>
/// Every target is optional and resolved by the operator, never written here:
/// an app that names no metric scales on CPU at
/// <c>DEFAULT_TARGET_CPU_UTILIZATION</c>, and <c>minReplicas: 0</c> without an HTTP
/// target scales on <c>DEFAULT_TARGET_HTTP_CONCURRENCY</c>.
/// </remarks>
public sealed partial record AutoscalingSpec
{
    /// <summary>
    /// Most replicas the autoscaler may run. The quota reserves this many.
    /// </summary>
    [JsonPropertyName("maxReplicas")]
    public required int MaxReplicas { get; init; }

    /// <summary>
    /// Fewest replicas kept running. Absent means 1. <c>0</c> lets the app scale to
    /// zero when it receives no HTTP traffic: its routes then go through the
    /// KEDA HTTP interceptor, which holds the first request while a replica
    /// starts.
    /// </summary>
    [JsonPropertyName("minReplicas")]
    public int? MinReplicas { get; init; }

    /// <summary>
    /// Seconds without traffic before an app with <c>minReplicas: 0</c> is scaled to
    /// zero. Absent means KEDA's default, 300.
    /// </summary>
    [JsonPropertyName("scaleToZeroAfterSeconds")]
    public int? ScaleToZeroAfterSeconds { get; init; }

    /// <summary>
    /// Target average CPU use per replica, in percent of the vCPU sold to the
    /// app (<c>resources.entitlement.cpu</c>).
    /// </summary>
    [JsonPropertyName("targetCpuUtilization")]
    public int? TargetCpuUtilization { get; init; }

    /// <summary>
    /// Target concurrent HTTP requests per replica. Setting it routes the
    /// app's traffic through the KEDA HTTP interceptor, which counts them.
    /// </summary>
    [JsonPropertyName("targetHttpConcurrency")]
    public int? TargetHttpConcurrency { get; init; }

    /// <summary>
    /// Target average memory use per replica, in percent of the memory sold to
    /// the app (<c>resources.requests.memory</c>).
    /// </summary>
    [JsonPropertyName("targetMemoryUtilization")]
    public int? TargetMemoryUtilization { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(AutoscalingSpec? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(MaxReplicas, other.MaxReplicas)
        && global::Hyperfluid.Equality.Equal(MinReplicas, other.MinReplicas)
        && global::Hyperfluid.Equality.Equal(ScaleToZeroAfterSeconds, other.ScaleToZeroAfterSeconds)
        && global::Hyperfluid.Equality.Equal(TargetCpuUtilization, other.TargetCpuUtilization)
        && global::Hyperfluid.Equality.Equal(TargetHttpConcurrency, other.TargetHttpConcurrency)
        && global::Hyperfluid.Equality.Equal(TargetMemoryUtilization, other.TargetMemoryUtilization)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(MaxReplicas));
        hash.Add(global::Hyperfluid.Equality.Hash(MinReplicas));
        hash.Add(global::Hyperfluid.Equality.Hash(ScaleToZeroAfterSeconds));
        hash.Add(global::Hyperfluid.Equality.Hash(TargetCpuUtilization));
        hash.Add(global::Hyperfluid.Equality.Hash(TargetHttpConcurrency));
        hash.Add(global::Hyperfluid.Equality.Hash(TargetMemoryUtilization));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

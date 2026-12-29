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
/// Lifecycle status of the Forgejo runner, derived from <c>ForgejoRunnerStatus</c>.
/// </summary>
public sealed partial record ForgejoRunnerStatusResponse
{
    /// <summary>The <c>egress</c> property.</summary>
    [JsonPropertyName("egress")]
    public WorkloadEgressStatus? Egress { get; init; }

    /// <summary>
    /// Human-readable status message (last error or transition reason).
    /// </summary>
    [JsonPropertyName("message")]
    public string? Message { get; init; }

    /// <summary>
    /// Name of the Pod currently managed by the platform.  <c>null</c> before the
    /// Pod is created or after it is deleted.
    /// </summary>
    [JsonPropertyName("observed_pod")]
    public string? ObservedPod { get; init; }

    /// <summary>
    /// Current lifecycle phase string (<c>"Pending"</c>, <c>"Provisioning"</c>, <c>"Registering"</c>, <c>"Running"</c>,
    /// <c>"Failed"</c>). <c>null</c> until the platform has reported it.
    /// </summary>
    [JsonPropertyName("phase")]
    public string? Phase { get; init; }

    /// <summary>
    /// Whether the runner has successfully registered with its Forgejo instance.
    /// </summary>
    [JsonPropertyName("registered")]
    public required bool Registered { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(ForgejoRunnerStatusResponse? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Egress, other.Egress)
        && global::Hyperfluid.Equality.Equal(Message, other.Message)
        && global::Hyperfluid.Equality.Equal(ObservedPod, other.ObservedPod)
        && global::Hyperfluid.Equality.Equal(Phase, other.Phase)
        && global::Hyperfluid.Equality.Equal(Registered, other.Registered)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Egress));
        hash.Add(global::Hyperfluid.Equality.Hash(Message));
        hash.Add(global::Hyperfluid.Equality.Hash(ObservedPod));
        hash.Add(global::Hyperfluid.Equality.Hash(Phase));
        hash.Add(global::Hyperfluid.Equality.Hash(Registered));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

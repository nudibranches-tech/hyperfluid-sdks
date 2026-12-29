// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>HfRabbitMqCrdSpecResponse</c> object.</summary>
public sealed partial record HfRabbitMqCrdSpecResponse
{
    /// <summary>The <c>egress</c> property.</summary>
    [JsonPropertyName("egress")]
    public WorkloadEgress? Egress { get; init; }

    /// <summary>The <c>egress_status</c> property.</summary>
    [JsonPropertyName("egress_status")]
    public WorkloadEgressStatus? EgressStatus { get; init; }

    /// <summary>
    /// The image the broker runs: the platform's image, or the pinned <c>spec.image</c> until the broker
    /// has started. Absent before that when no image is pinned.
    /// </summary>
    [JsonPropertyName("image")]
    public string? Image { get; init; }

    /// <summary>The <c>plugins</c> property.</summary>
    [JsonPropertyName("plugins")]
    public required IReadOnlyList<RabbitMqPlugin> Plugins { get; init; }

    /// <summary>
    /// Nodes that are ready.
    /// </summary>
    [JsonPropertyName("ready_replicas")]
    public int? ReadyReplicas { get; init; }

    /// <summary>
    /// Pinned node count; absent when the broker tracks the platform default.
    /// </summary>
    [JsonPropertyName("replicas")]
    public int? Replicas { get; init; }

    /// <summary>The <c>resources</c> property.</summary>
    [JsonPropertyName("resources")]
    public ResourceRequirementsSpec? Resources { get; init; }

    /// <summary>
    /// Pinned volume size; absent when the broker tracks the platform default.
    /// </summary>
    [JsonPropertyName("storage")]
    public string? Storage { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(HfRabbitMqCrdSpecResponse? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Egress, other.Egress)
        && global::Hyperfluid.Equality.Equal(EgressStatus, other.EgressStatus)
        && global::Hyperfluid.Equality.Equal(Image, other.Image)
        && global::Hyperfluid.Equality.Equal(Plugins, other.Plugins)
        && global::Hyperfluid.Equality.Equal(ReadyReplicas, other.ReadyReplicas)
        && global::Hyperfluid.Equality.Equal(Replicas, other.Replicas)
        && global::Hyperfluid.Equality.Equal(Resources, other.Resources)
        && global::Hyperfluid.Equality.Equal(Storage, other.Storage)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Egress));
        hash.Add(global::Hyperfluid.Equality.Hash(EgressStatus));
        hash.Add(global::Hyperfluid.Equality.Hash(Image));
        hash.Add(global::Hyperfluid.Equality.Hash(Plugins));
        hash.Add(global::Hyperfluid.Equality.Hash(ReadyReplicas));
        hash.Add(global::Hyperfluid.Equality.Hash(Replicas));
        hash.Add(global::Hyperfluid.Equality.Hash(Resources));
        hash.Add(global::Hyperfluid.Equality.Hash(Storage));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

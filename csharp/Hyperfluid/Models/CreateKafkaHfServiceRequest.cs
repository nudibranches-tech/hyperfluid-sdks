// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>CreateKafkaHFServiceRequest</c> object.</summary>
public sealed partial record CreateKafkaHfServiceRequest
{
    /// <summary>The <c>broker_replicas</c> property.</summary>
    [JsonPropertyName("broker_replicas")]
    public int? BrokerReplicas { get; init; }

    /// <summary>The <c>cpu_limit</c> property.</summary>
    [JsonPropertyName("cpu_limit")]
    public string? CpuLimit { get; init; }

    /// <summary>The <c>cpu_request</c> property.</summary>
    [JsonPropertyName("cpu_request")]
    public string? CpuRequest { get; init; }

    /// <summary>The <c>description</c> property.</summary>
    [JsonPropertyName("description")]
    public string? Description { get; init; }

    /// <summary>The <c>memory_limit</c> property.</summary>
    [JsonPropertyName("memory_limit")]
    public string? MemoryLimit { get; init; }

    /// <summary>The <c>memory_request</c> property.</summary>
    [JsonPropertyName("memory_request")]
    public string? MemoryRequest { get; init; }

    /// <summary>The <c>min_insync_replicas</c> property.</summary>
    [JsonPropertyName("min_insync_replicas")]
    public int? MinInsyncReplicas { get; init; }

    /// <summary>The <c>name</c> property.</summary>
    [JsonPropertyName("name")]
    public required string Name { get; init; }

    /// <summary>The <c>replication_factor</c> property.</summary>
    [JsonPropertyName("replication_factor")]
    public int? ReplicationFactor { get; init; }

    /// <summary>The <c>schema_registry_enabled</c> property.</summary>
    [JsonPropertyName("schema_registry_enabled")]
    public bool? SchemaRegistryEnabled { get; init; }

    /// <summary>The <c>storage_size_gb</c> property.</summary>
    [JsonPropertyName("storage_size_gb")]
    public int? StorageSizeGb { get; init; }

    /// <summary>
    /// Volume backend (a <c>VolumeBackend</c> id, from
    /// <c>GET /organizations/{id}/volume-backends?product=Kafka</c>) the brokers'
    /// volumes sit on. Absent, the platform resolves the default when the
    /// cluster is reconciled and nothing is stored in the KafkaHFService spec.
    /// <c>403</c> when the backend is not granted to the environment, <c>422</c> when it
    /// is not ready or cannot serve a <c>ReadWriteOnce</c> filesystem volume.
    /// </summary>
    [JsonPropertyName("volume_backend")]
    public string? VolumeBackend { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(CreateKafkaHfServiceRequest? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(BrokerReplicas, other.BrokerReplicas)
        && global::Hyperfluid.Equality.Equal(CpuLimit, other.CpuLimit)
        && global::Hyperfluid.Equality.Equal(CpuRequest, other.CpuRequest)
        && global::Hyperfluid.Equality.Equal(Description, other.Description)
        && global::Hyperfluid.Equality.Equal(MemoryLimit, other.MemoryLimit)
        && global::Hyperfluid.Equality.Equal(MemoryRequest, other.MemoryRequest)
        && global::Hyperfluid.Equality.Equal(MinInsyncReplicas, other.MinInsyncReplicas)
        && global::Hyperfluid.Equality.Equal(Name, other.Name)
        && global::Hyperfluid.Equality.Equal(ReplicationFactor, other.ReplicationFactor)
        && global::Hyperfluid.Equality.Equal(SchemaRegistryEnabled, other.SchemaRegistryEnabled)
        && global::Hyperfluid.Equality.Equal(StorageSizeGb, other.StorageSizeGb)
        && global::Hyperfluid.Equality.Equal(VolumeBackend, other.VolumeBackend)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(BrokerReplicas));
        hash.Add(global::Hyperfluid.Equality.Hash(CpuLimit));
        hash.Add(global::Hyperfluid.Equality.Hash(CpuRequest));
        hash.Add(global::Hyperfluid.Equality.Hash(Description));
        hash.Add(global::Hyperfluid.Equality.Hash(MemoryLimit));
        hash.Add(global::Hyperfluid.Equality.Hash(MemoryRequest));
        hash.Add(global::Hyperfluid.Equality.Hash(MinInsyncReplicas));
        hash.Add(global::Hyperfluid.Equality.Hash(Name));
        hash.Add(global::Hyperfluid.Equality.Hash(ReplicationFactor));
        hash.Add(global::Hyperfluid.Equality.Hash(SchemaRegistryEnabled));
        hash.Add(global::Hyperfluid.Equality.Hash(StorageSizeGb));
        hash.Add(global::Hyperfluid.Equality.Hash(VolumeBackend));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

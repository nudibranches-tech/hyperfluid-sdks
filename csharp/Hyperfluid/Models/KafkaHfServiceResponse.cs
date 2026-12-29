// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>KafkaHFServiceResponse</c> object.</summary>
public sealed partial record KafkaHfServiceResponse
{
    /// <summary>The <c>authorization</c> property.</summary>
    [JsonPropertyName("authorization")]
    public required KafkaAuthorizationModeDto Authorization { get; init; }

    /// <summary>The <c>bootstrap_servers</c> property.</summary>
    [JsonPropertyName("bootstrap_servers")]
    public string? BootstrapServers { get; init; }

    /// <summary>
    /// The broker count the platform resolves for the cluster (the request's value, else the
    /// <c>size</c> preset's, else the legacy one).
    /// </summary>
    [JsonPropertyName("broker_replicas")]
    public required int BrokerReplicas { get; init; }

    /// <summary>
    /// The cluster has not refreshed its access rules for over 2 minutes; past 15 minutes it denies
    /// everything. Filled on the detail <c>GET</c> only; <c>false</c> on lists.
    /// </summary>
    [JsonPropertyName("bundle_stale")]
    public bool? BundleStale { get; init; }

    /// <summary>
    /// Whether the cluster CA certificate is published (<c>GET .../cluster-ca</c> answers 200).
    /// Filled on the detail <c>GET</c> only; <c>false</c> on lists.
    /// </summary>
    [JsonPropertyName("cluster_ca_available")]
    public bool? ClusterCaAvailable { get; init; }

    /// <summary>The <c>consumer_lag_metrics</c> property.</summary>
    [JsonPropertyName("consumer_lag_metrics")]
    public bool? ConsumerLagMetrics { get; init; }

    /// <summary>The <c>cpu_limit</c> property.</summary>
    [JsonPropertyName("cpu_limit")]
    public string? CpuLimit { get; init; }

    /// <summary>The <c>cpu_request</c> property.</summary>
    [JsonPropertyName("cpu_request")]
    public string? CpuRequest { get; init; }

    /// <summary>The <c>created_at</c> property.</summary>
    [JsonPropertyName("created_at")]
    public required DateTimeOffset CreatedAt { get; init; }

    /// <summary>The <c>cruise_control</c> property.</summary>
    [JsonPropertyName("cruise_control")]
    public bool? CruiseControl { get; init; }

    /// <summary>The <c>description</c> property.</summary>
    [JsonPropertyName("description")]
    public required string Description { get; init; }

    /// <summary>The <c>effective_volume_backend</c> property.</summary>
    [JsonPropertyName("effective_volume_backend")]
    public EffectiveVolumeBackend? EffectiveVolumeBackend { get; init; }

    /// <summary>The <c>egress</c> property.</summary>
    [JsonPropertyName("egress")]
    public WorkloadEgress? Egress { get; init; }

    /// <summary>The <c>egress_status</c> property.</summary>
    [JsonPropertyName("egress_status")]
    public WorkloadEgressStatus? EgressStatus { get; init; }

    /// <summary>
    /// The sizing fields the cluster sets explicitly, on top of <c>size</c> (or without one): any of
    /// <c>broker_replicas</c>, <c>storage_size_gb</c>, <c>replication_factor</c>, <c>min_insync_replicas</c>,
    /// <c>cpu_request</c>, <c>cpu_limit</c>, <c>memory_request</c>, <c>memory_limit</c>. An override wins over the
    /// preset, so a cluster with <c>size</c> and a non-empty list is not the preset's size: the
    /// console shows it as custom. Choosing a preset clears them.
    /// </summary>
    [JsonPropertyName("explicit_sizing")]
    public IReadOnlyList<string>? ExplicitSizing { get; init; }

    /// <summary>The <c>external_access_mode</c> property.</summary>
    [JsonPropertyName("external_access_mode")]
    public KafkaExternalAccessModeDto? ExternalAccessMode { get; init; }

    /// <summary>The <c>external_bootstrap_servers</c> property.</summary>
    [JsonPropertyName("external_bootstrap_servers")]
    public string? ExternalBootstrapServers { get; init; }

    /// <summary>The <c>external_listener</c> property.</summary>
    [JsonPropertyName("external_listener")]
    public KafkaExternalListenerDto? ExternalListener { get; init; }

    /// <summary>The <c>harbor_id</c> property.</summary>
    [JsonPropertyName("harbor_id")]
    public required Guid HarborId { get; init; }

    /// <summary>The <c>id</c> property.</summary>
    [JsonPropertyName("id")]
    public required Guid Id { get; init; }

    /// <summary>The <c>internal_bootstrap_servers</c> property.</summary>
    [JsonPropertyName("internal_bootstrap_servers")]
    public string? InternalBootstrapServers { get; init; }

    /// <summary>The <c>keycloak_client_id</c> property.</summary>
    [JsonPropertyName("keycloak_client_id")]
    public string? KeycloakClientId { get; init; }

    /// <summary>The <c>memory_limit</c> property.</summary>
    [JsonPropertyName("memory_limit")]
    public string? MemoryLimit { get; init; }

    /// <summary>The <c>memory_request</c> property.</summary>
    [JsonPropertyName("memory_request")]
    public string? MemoryRequest { get; init; }

    /// <summary>
    /// Resolved like <c>broker_replicas</c>.
    /// </summary>
    [JsonPropertyName("min_insync_replicas")]
    public required int MinInsyncReplicas { get; init; }

    /// <summary>The <c>name</c> property.</summary>
    [JsonPropertyName("name")]
    public required string Name { get; init; }

    /// <summary>
    /// Whether the brokers still run on the legacy <c>brokers</c> node pool. Filled on the detail
    /// <c>GET</c> only; <c>false</c> on lists.
    /// </summary>
    [JsonPropertyName("node_pool_legacy")]
    public bool? NodePoolLegacy { get; init; }

    /// <summary>The <c>node_pool_migration</c> property.</summary>
    [JsonPropertyName("node_pool_migration")]
    public KafkaNodePoolMigrationResponse? NodePoolMigration { get; init; }

    /// <summary>The <c>opa_uri</c> property.</summary>
    [JsonPropertyName("opa_uri")]
    public string? OpaUri { get; init; }

    /// <summary>The <c>refreshed_at</c> property.</summary>
    [JsonPropertyName("refreshed_at")]
    public DateTimeOffset? RefreshedAt { get; init; }

    /// <summary>
    /// Resolved like <c>broker_replicas</c>.
    /// </summary>
    [JsonPropertyName("replication_factor")]
    public required int ReplicationFactor { get; init; }

    /// <summary>
    /// Resolved like <c>broker_replicas</c> (absent: on).
    /// </summary>
    [JsonPropertyName("schema_registry_enabled")]
    public required bool SchemaRegistryEnabled { get; init; }

    /// <summary>The <c>schema_registry_url</c> property.</summary>
    [JsonPropertyName("schema_registry_url")]
    public string? SchemaRegistryUrl { get; init; }

    /// <summary>The <c>size</c> property.</summary>
    [JsonPropertyName("size")]
    public KafkaSizePresetDto? Size { get; init; }

    /// <summary>The <c>slug</c> property.</summary>
    [JsonPropertyName("slug")]
    public required string Slug { get; init; }

    /// <summary>The <c>status</c> property.</summary>
    [JsonPropertyName("status")]
    public required string Status { get; init; }

    /// <summary>
    /// Resolved like <c>broker_replicas</c>.
    /// </summary>
    [JsonPropertyName("storage_size_gb")]
    public required int StorageSizeGb { get; init; }

    /// <summary>The <c>tiered_storage</c> property.</summary>
    [JsonPropertyName("tiered_storage")]
    public bool? TieredStorage { get; init; }

    /// <summary>The <c>token_issuer_endpoint</c> property.</summary>
    [JsonPropertyName("token_issuer_endpoint")]
    public string? TokenIssuerEndpoint { get; init; }

    /// <summary>The <c>updated_at</c> property.</summary>
    [JsonPropertyName("updated_at")]
    public required DateTimeOffset UpdatedAt { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(KafkaHfServiceResponse? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Authorization, other.Authorization)
        && global::Hyperfluid.Equality.Equal(BootstrapServers, other.BootstrapServers)
        && global::Hyperfluid.Equality.Equal(BrokerReplicas, other.BrokerReplicas)
        && global::Hyperfluid.Equality.Equal(BundleStale, other.BundleStale)
        && global::Hyperfluid.Equality.Equal(ClusterCaAvailable, other.ClusterCaAvailable)
        && global::Hyperfluid.Equality.Equal(ConsumerLagMetrics, other.ConsumerLagMetrics)
        && global::Hyperfluid.Equality.Equal(CpuLimit, other.CpuLimit)
        && global::Hyperfluid.Equality.Equal(CpuRequest, other.CpuRequest)
        && global::Hyperfluid.Equality.Equal(CreatedAt, other.CreatedAt)
        && global::Hyperfluid.Equality.Equal(CruiseControl, other.CruiseControl)
        && global::Hyperfluid.Equality.Equal(Description, other.Description)
        && global::Hyperfluid.Equality.Equal(EffectiveVolumeBackend, other.EffectiveVolumeBackend)
        && global::Hyperfluid.Equality.Equal(Egress, other.Egress)
        && global::Hyperfluid.Equality.Equal(EgressStatus, other.EgressStatus)
        && global::Hyperfluid.Equality.Equal(ExplicitSizing, other.ExplicitSizing)
        && global::Hyperfluid.Equality.Equal(ExternalAccessMode, other.ExternalAccessMode)
        && global::Hyperfluid.Equality.Equal(ExternalBootstrapServers, other.ExternalBootstrapServers)
        && global::Hyperfluid.Equality.Equal(ExternalListener, other.ExternalListener)
        && global::Hyperfluid.Equality.Equal(HarborId, other.HarborId)
        && global::Hyperfluid.Equality.Equal(Id, other.Id)
        && global::Hyperfluid.Equality.Equal(InternalBootstrapServers, other.InternalBootstrapServers)
        && global::Hyperfluid.Equality.Equal(KeycloakClientId, other.KeycloakClientId)
        && global::Hyperfluid.Equality.Equal(MemoryLimit, other.MemoryLimit)
        && global::Hyperfluid.Equality.Equal(MemoryRequest, other.MemoryRequest)
        && global::Hyperfluid.Equality.Equal(MinInsyncReplicas, other.MinInsyncReplicas)
        && global::Hyperfluid.Equality.Equal(Name, other.Name)
        && global::Hyperfluid.Equality.Equal(NodePoolLegacy, other.NodePoolLegacy)
        && global::Hyperfluid.Equality.Equal(NodePoolMigration, other.NodePoolMigration)
        && global::Hyperfluid.Equality.Equal(OpaUri, other.OpaUri)
        && global::Hyperfluid.Equality.Equal(RefreshedAt, other.RefreshedAt)
        && global::Hyperfluid.Equality.Equal(ReplicationFactor, other.ReplicationFactor)
        && global::Hyperfluid.Equality.Equal(SchemaRegistryEnabled, other.SchemaRegistryEnabled)
        && global::Hyperfluid.Equality.Equal(SchemaRegistryUrl, other.SchemaRegistryUrl)
        && global::Hyperfluid.Equality.Equal(Size, other.Size)
        && global::Hyperfluid.Equality.Equal(Slug, other.Slug)
        && global::Hyperfluid.Equality.Equal(Status, other.Status)
        && global::Hyperfluid.Equality.Equal(StorageSizeGb, other.StorageSizeGb)
        && global::Hyperfluid.Equality.Equal(TieredStorage, other.TieredStorage)
        && global::Hyperfluid.Equality.Equal(TokenIssuerEndpoint, other.TokenIssuerEndpoint)
        && global::Hyperfluid.Equality.Equal(UpdatedAt, other.UpdatedAt)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Authorization));
        hash.Add(global::Hyperfluid.Equality.Hash(BootstrapServers));
        hash.Add(global::Hyperfluid.Equality.Hash(BrokerReplicas));
        hash.Add(global::Hyperfluid.Equality.Hash(BundleStale));
        hash.Add(global::Hyperfluid.Equality.Hash(ClusterCaAvailable));
        hash.Add(global::Hyperfluid.Equality.Hash(ConsumerLagMetrics));
        hash.Add(global::Hyperfluid.Equality.Hash(CpuLimit));
        hash.Add(global::Hyperfluid.Equality.Hash(CpuRequest));
        hash.Add(global::Hyperfluid.Equality.Hash(CreatedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(CruiseControl));
        hash.Add(global::Hyperfluid.Equality.Hash(Description));
        hash.Add(global::Hyperfluid.Equality.Hash(EffectiveVolumeBackend));
        hash.Add(global::Hyperfluid.Equality.Hash(Egress));
        hash.Add(global::Hyperfluid.Equality.Hash(EgressStatus));
        hash.Add(global::Hyperfluid.Equality.Hash(ExplicitSizing));
        hash.Add(global::Hyperfluid.Equality.Hash(ExternalAccessMode));
        hash.Add(global::Hyperfluid.Equality.Hash(ExternalBootstrapServers));
        hash.Add(global::Hyperfluid.Equality.Hash(ExternalListener));
        hash.Add(global::Hyperfluid.Equality.Hash(HarborId));
        hash.Add(global::Hyperfluid.Equality.Hash(Id));
        hash.Add(global::Hyperfluid.Equality.Hash(InternalBootstrapServers));
        hash.Add(global::Hyperfluid.Equality.Hash(KeycloakClientId));
        hash.Add(global::Hyperfluid.Equality.Hash(MemoryLimit));
        hash.Add(global::Hyperfluid.Equality.Hash(MemoryRequest));
        hash.Add(global::Hyperfluid.Equality.Hash(MinInsyncReplicas));
        hash.Add(global::Hyperfluid.Equality.Hash(Name));
        hash.Add(global::Hyperfluid.Equality.Hash(NodePoolLegacy));
        hash.Add(global::Hyperfluid.Equality.Hash(NodePoolMigration));
        hash.Add(global::Hyperfluid.Equality.Hash(OpaUri));
        hash.Add(global::Hyperfluid.Equality.Hash(RefreshedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(ReplicationFactor));
        hash.Add(global::Hyperfluid.Equality.Hash(SchemaRegistryEnabled));
        hash.Add(global::Hyperfluid.Equality.Hash(SchemaRegistryUrl));
        hash.Add(global::Hyperfluid.Equality.Hash(Size));
        hash.Add(global::Hyperfluid.Equality.Hash(Slug));
        hash.Add(global::Hyperfluid.Equality.Hash(Status));
        hash.Add(global::Hyperfluid.Equality.Hash(StorageSizeGb));
        hash.Add(global::Hyperfluid.Equality.Hash(TieredStorage));
        hash.Add(global::Hyperfluid.Equality.Hash(TokenIssuerEndpoint));
        hash.Add(global::Hyperfluid.Equality.Hash(UpdatedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

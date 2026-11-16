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
/// Request body for <c>POST /api/v1/harbors/{harbor_id}/sql-engine/enable</c>.
/// </summary>
/// <remarks>
/// Creates a TrinoInternal DataDock CRD and (optionally) a demo Iceberg
/// catalog + backing HFBucket in one declarative shot. Returns immediately;
/// the operator reconciles all three CRDs in dependency order without any
/// synchronous wait from the console.
/// </remarks>
public sealed partial record EnableSqlEngineRequest
{
    /// <summary>
    /// Name of the HFBucket to create/reuse for the Iceberg warehouse
    /// (only used when <c>seed_demo_catalog = true</c>). Defaults to the
    /// environment's own <c>"&lt;environment slug&gt;-demo-iceberg"</c>, under the
    /// organization prefix on an <c>s3</c> zone.
    /// </summary>
    [JsonPropertyName("bucket_name")]
    public string? BucketName { get; init; }

    /// <summary>
    /// Name of the Iceberg catalog to create (only used when
    /// <c>seed_demo_catalog = true</c>). Defaults to <c>"demo_iceberg"</c>.
    /// </summary>
    [JsonPropertyName("catalog_name")]
    public string? CatalogName { get; init; }

    /// <summary>
    /// Whether the operator publishes an internet-facing Ingress in front of
    /// the new cluster's Trino coordinator.
    /// </summary>
    /// <remarks>
    /// Absent (the default) leaves <c>spec.config.expose_to_internet</c> out of the
    /// DataDock CR entirely, so the operator resolves the platform default —
    /// exposed — at reconcile time and the resolved value is never frozen into
    /// the spec (CLAUDE.md). <c>false</c> creates the cluster private: Trino is
    /// reachable in-cluster only (Bifrost, Petite Requête, pipelines), with no
    /// public route ever published, which is why this belongs on the create
    /// call rather than a follow-up <c>PUT .../internet-exposure</c> that would race
    /// the first reconcile. Flippable afterwards from that same endpoint.
    /// </remarks>
    [JsonPropertyName("expose_to_internet")]
    public bool? ExposeToInternet { get; init; }

    /// <summary>
    /// Display name for the Trino cluster.
    /// </summary>
    [JsonPropertyName("name")]
    public required string Name { get; init; }

    /// <summary>
    /// When true, also creates a demo HFBucket and an Iceberg TrinoCatalog
    /// with medallion scaffold enabled. Both are idempotent (409 = already
    /// exists is treated as success). Defaults to false.
    /// </summary>
    [JsonPropertyName("seed_demo_catalog")]
    public bool? SeedDemoCatalog { get; init; }

    /// <summary>
    /// K8s-safe slug (lowercase alphanumeric + hyphens). Used as the DataDock
    /// CRD name and as the <c>data_dock_ref</c> in the TrinoCatalog.
    /// </summary>
    [JsonPropertyName("slug")]
    public required string Slug { get; init; }

    /// <summary>
    /// Volume backend (a <c>VolumeBackend</c> id, from
    /// <c>GET /organizations/{id}/volume-backends?product=Trino</c>) the cluster's
    /// Trino volume sits on. Absent, the platform resolves the default when
    /// the cluster is reconciled and nothing is stored in the DataDock spec.
    /// <c>403</c> when the backend is not granted to the environment, <c>422</c> when
    /// it is not ready or cannot serve a <c>ReadWriteOnce</c> filesystem volume.
    /// </summary>
    [JsonPropertyName("volume_backend")]
    public string? VolumeBackend { get; init; }

    /// <summary>
    /// Number of Trino worker replicas. Clamped to ≥1. Defaults to 2.
    /// </summary>
    [JsonPropertyName("worker_replicas")]
    public int? WorkerReplicas { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(EnableSqlEngineRequest? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(BucketName, other.BucketName)
        && global::Hyperfluid.Equality.Equal(CatalogName, other.CatalogName)
        && global::Hyperfluid.Equality.Equal(ExposeToInternet, other.ExposeToInternet)
        && global::Hyperfluid.Equality.Equal(Name, other.Name)
        && global::Hyperfluid.Equality.Equal(SeedDemoCatalog, other.SeedDemoCatalog)
        && global::Hyperfluid.Equality.Equal(Slug, other.Slug)
        && global::Hyperfluid.Equality.Equal(VolumeBackend, other.VolumeBackend)
        && global::Hyperfluid.Equality.Equal(WorkerReplicas, other.WorkerReplicas)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(BucketName));
        hash.Add(global::Hyperfluid.Equality.Hash(CatalogName));
        hash.Add(global::Hyperfluid.Equality.Hash(ExposeToInternet));
        hash.Add(global::Hyperfluid.Equality.Hash(Name));
        hash.Add(global::Hyperfluid.Equality.Hash(SeedDemoCatalog));
        hash.Add(global::Hyperfluid.Equality.Hash(Slug));
        hash.Add(global::Hyperfluid.Equality.Hash(VolumeBackend));
        hash.Add(global::Hyperfluid.Equality.Hash(WorkerReplicas));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

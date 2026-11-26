// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>CreateComputeDockCrdRequestBody</c> object.</summary>
public sealed partial record CreateComputeDockCrdRequestBody
{
    /// <summary>
    /// Whether to run <c>slurmdbd</c> accounting (<c>sacct</c> history). Off by default,
    /// and only honoured on a cluster whose operator is configured with an
    /// accounting database (ADR-0040).
    /// </summary>
    [JsonPropertyName("accounting_enabled")]
    public bool? AccountingEnabled { get; init; }

    /// <summary>The <c>auto_suspend</c> property.</summary>
    [JsonPropertyName("auto_suspend")]
    public AutoSuspendInput? AutoSuspend { get; init; }

    /// <summary>
    /// Optional description (DB-only, not stored in the CRD).
    /// </summary>
    [JsonPropertyName("description")]
    public string? Description { get; init; }

    /// <summary>
    /// When false, the operator suspends the cluster. Defaults to true.
    /// </summary>
    [JsonPropertyName("enabled")]
    public bool? Enabled { get; init; }

    /// <summary>The <c>engine</c> property.</summary>
    [JsonPropertyName("engine")]
    public ComputeEngineInput? Engine { get; init; }

    /// <summary>
    /// Shared <c>/home</c> volume size (K8s <c>Quantity</c>, e.g. <c>"20Gi"</c>).
    /// </summary>
    [JsonPropertyName("home_size")]
    public string? HomeSize { get; init; }

    /// <summary>
    /// RWX StorageClass for <c>/home</c>. Falls back to the operator default.
    /// Under the <c>Enforced</c> volume catalogue the class must belong to a
    /// backend granted to the environment (else 422); prefer <c>volume_backend</c>.
    /// Mutually exclusive with <c>volume_backend</c>.
    /// </summary>
    [JsonPropertyName("home_storage_class")]
    public string? HomeStorageClass { get; init; }

    /// <summary>
    /// Whether to run an SSH login node. Defaults to true.
    /// </summary>
    [JsonPropertyName("login_enabled")]
    public bool? LoginEnabled { get; init; }

    /// <summary>
    /// Number of load-balanced login replicas.
    /// </summary>
    [JsonPropertyName("login_replicas")]
    public int? LoginReplicas { get; init; }

    /// <summary>
    /// Must be a valid slug: lowercase letters, digits, and hyphens only; cannot
    /// start or end with a hyphen.
    /// </summary>
    [JsonPropertyName("name")]
    public required string Name { get; init; }

    /// <summary>
    /// Let jobs run inside their own OCI image via Pyxis/enroot
    /// (<c>srun --container-image=...</c>). Off by default (ADR-0041).
    /// </summary>
    [JsonPropertyName("oci_jobs")]
    public bool? OciJobs { get; init; }

    /// <summary>
    /// Compute partitions. At least one is required.
    /// </summary>
    [JsonPropertyName("partitions")]
    public required IReadOnlyList<PartitionInput> Partitions { get; init; }

    /// <summary>
    /// Whether to run <c>slurmrestd</c> (REST submission). Defaults to true.
    /// </summary>
    [JsonPropertyName("rest_api_enabled")]
    public bool? RestApiEnabled { get; init; }

    /// <summary>
    /// Number of <c>slurmrestd</c> replicas.
    /// </summary>
    [JsonPropertyName("rest_api_replicas")]
    public int? RestApiReplicas { get; init; }

    /// <summary>
    /// User-defined tags (DB-only, not stored in the CRD).
    /// </summary>
    [JsonPropertyName("tags")]
    public IReadOnlyList<string>? Tags { get; init; }

    /// <summary>
    /// Slinky image tag shared by all Slurm components. When omitted the
    /// operator uses its configured default.
    /// </summary>
    [JsonPropertyName("version")]
    public string? Version { get; init; }

    /// <summary>
    /// Volume backend (a <c>VolumeBackend</c> id, from
    /// <c>GET /organizations/{id}/volume-backends?product=ComputeDockHome</c>) for
    /// <c>/home</c>, which needs <c>ReadWriteMany</c>. Absent, the platform resolves
    /// the default when the dock is reconciled and nothing is stored. Mutually
    /// exclusive with <c>home_storage_class</c>; <c>403</c> when the backend is not
    /// granted to the environment, <c>422</c> when it is not ready or is not
    /// <c>ReadWriteMany</c>.
    /// </summary>
    [JsonPropertyName("volume_backend")]
    public string? VolumeBackend { get; init; }

    /// <summary>The <c>volume_backup</c> property.</summary>
    [JsonPropertyName("volume_backup")]
    public VolumeBackupInput? VolumeBackup { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(CreateComputeDockCrdRequestBody? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(AccountingEnabled, other.AccountingEnabled)
        && global::Hyperfluid.Equality.Equal(AutoSuspend, other.AutoSuspend)
        && global::Hyperfluid.Equality.Equal(Description, other.Description)
        && global::Hyperfluid.Equality.Equal(Enabled, other.Enabled)
        && global::Hyperfluid.Equality.Equal(Engine, other.Engine)
        && global::Hyperfluid.Equality.Equal(HomeSize, other.HomeSize)
        && global::Hyperfluid.Equality.Equal(HomeStorageClass, other.HomeStorageClass)
        && global::Hyperfluid.Equality.Equal(LoginEnabled, other.LoginEnabled)
        && global::Hyperfluid.Equality.Equal(LoginReplicas, other.LoginReplicas)
        && global::Hyperfluid.Equality.Equal(Name, other.Name)
        && global::Hyperfluid.Equality.Equal(OciJobs, other.OciJobs)
        && global::Hyperfluid.Equality.Equal(Partitions, other.Partitions)
        && global::Hyperfluid.Equality.Equal(RestApiEnabled, other.RestApiEnabled)
        && global::Hyperfluid.Equality.Equal(RestApiReplicas, other.RestApiReplicas)
        && global::Hyperfluid.Equality.Equal(Tags, other.Tags)
        && global::Hyperfluid.Equality.Equal(Version, other.Version)
        && global::Hyperfluid.Equality.Equal(VolumeBackend, other.VolumeBackend)
        && global::Hyperfluid.Equality.Equal(VolumeBackup, other.VolumeBackup)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(AccountingEnabled));
        hash.Add(global::Hyperfluid.Equality.Hash(AutoSuspend));
        hash.Add(global::Hyperfluid.Equality.Hash(Description));
        hash.Add(global::Hyperfluid.Equality.Hash(Enabled));
        hash.Add(global::Hyperfluid.Equality.Hash(Engine));
        hash.Add(global::Hyperfluid.Equality.Hash(HomeSize));
        hash.Add(global::Hyperfluid.Equality.Hash(HomeStorageClass));
        hash.Add(global::Hyperfluid.Equality.Hash(LoginEnabled));
        hash.Add(global::Hyperfluid.Equality.Hash(LoginReplicas));
        hash.Add(global::Hyperfluid.Equality.Hash(Name));
        hash.Add(global::Hyperfluid.Equality.Hash(OciJobs));
        hash.Add(global::Hyperfluid.Equality.Hash(Partitions));
        hash.Add(global::Hyperfluid.Equality.Hash(RestApiEnabled));
        hash.Add(global::Hyperfluid.Equality.Hash(RestApiReplicas));
        hash.Add(global::Hyperfluid.Equality.Hash(Tags));
        hash.Add(global::Hyperfluid.Equality.Hash(Version));
        hash.Add(global::Hyperfluid.Equality.Hash(VolumeBackend));
        hash.Add(global::Hyperfluid.Equality.Hash(VolumeBackup));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

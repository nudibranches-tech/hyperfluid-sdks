// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>ManagedPostgresqlCrdSpecResponse</c> object.</summary>
public sealed partial record ManagedPostgresqlCrdSpecResponse
{
    /// <summary>The <c>backup_retention</c> property.</summary>
    [JsonPropertyName("backup_retention")]
    public string? BackupRetention { get; init; }

    /// <summary>The <c>backup_schedule</c> property.</summary>
    [JsonPropertyName("backup_schedule")]
    public string? BackupSchedule { get; init; }

    /// <summary>The <c>cpu_limit</c> property.</summary>
    [JsonPropertyName("cpu_limit")]
    public string? CpuLimit { get; init; }

    /// <summary>The <c>cpu_request</c> property.</summary>
    [JsonPropertyName("cpu_request")]
    public string? CpuRequest { get; init; }

    /// <summary>The <c>effective_volume_backend</c> property.</summary>
    [JsonPropertyName("effective_volume_backend")]
    public EffectiveVolumeBackend? EffectiveVolumeBackend { get; init; }

    /// <summary>The <c>egress</c> property.</summary>
    [JsonPropertyName("egress")]
    public WorkloadEgress? Egress { get; init; }

    /// <summary>The <c>egress_status</c> property.</summary>
    [JsonPropertyName("egress_status")]
    public WorkloadEgressStatus? EgressStatus { get; init; }

    /// <summary>The <c>enable_superuser_access</c> property.</summary>
    [JsonPropertyName("enable_superuser_access")]
    public required bool EnableSuperuserAccess { get; init; }

    /// <summary>The <c>engine</c> property.</summary>
    [JsonPropertyName("engine")]
    public required string Engine { get; init; }

    /// <summary>The <c>expose_to_internet</c> property.</summary>
    [JsonPropertyName("expose_to_internet")]
    public required bool ExposeToInternet { get; init; }

    /// <summary>The <c>has_backup</c> property.</summary>
    [JsonPropertyName("has_backup")]
    public required bool HasBackup { get; init; }

    /// <summary>
    /// Whether the database archives somewhere: its <c>spec.backupTarget</c>, or
    /// the target the platform placed it on. Without one, no backup can run.
    /// </summary>
    [JsonPropertyName("has_backup_target")]
    public required bool HasBackupTarget { get; init; }

    /// <summary>The <c>has_pooler</c> property.</summary>
    [JsonPropertyName("has_pooler")]
    public required bool HasPooler { get; init; }

    /// <summary>The <c>instances</c> property.</summary>
    [JsonPropertyName("instances")]
    public required int Instances { get; init; }

    /// <summary>The <c>memory_limit</c> property.</summary>
    [JsonPropertyName("memory_limit")]
    public string? MemoryLimit { get; init; }

    /// <summary>The <c>memory_request</c> property.</summary>
    [JsonPropertyName("memory_request")]
    public string? MemoryRequest { get; init; }

    /// <summary>
    /// The placement group the owner chose, <c>spec.placementGroup</c>.
    /// Absent: the database takes the defaults (where it runs is in the
    /// instance's <c>placement</c>).
    /// </summary>
    [JsonPropertyName("placement_group")]
    public string? PlacementGroup { get; init; }

    /// <summary>
    /// The platform chooses its backup target (<c>spec.backupPlacement:
    /// platform</c>), whether or not it has placed it on one yet.
    /// </summary>
    [JsonPropertyName("platform_placed")]
    public required bool PlatformPlaced { get; init; }

    /// <summary>
    /// <c>spec.portForward</c> is on, so principals holding
    /// <c>managed_postgresql:port_forward</c> on this database may open
    /// <c>hfctl port-forward</c> tunnels to its PostgreSQL port. <c>false</c> when the
    /// owner never set it. Absent (an older console) reads as off.
    /// </summary>
    [JsonPropertyName("port_forward")]
    public bool? PortForward { get; init; }

    /// <summary>
    /// Whether the effective <c>managed_postgresql_port_forward</c> security rule
    /// lets the flag take effect for this organization (it folds in the
    /// platform-wide <c>port_forward</c> rule and the availability). Off means
    /// port forwarding is disabled by the platform administrator, whatever
    /// <c>port_forward</c> says. Read-only, never accepted as input. An older
    /// console does not send it.
    /// </summary>
    [JsonPropertyName("port_forward_allowed")]
    public bool? PortForwardAllowed { get; init; }

    /// <summary>The <c>storage_class</c> property.</summary>
    [JsonPropertyName("storage_class")]
    public string? StorageClass { get; init; }

    /// <summary>The <c>storage_size</c> property.</summary>
    [JsonPropertyName("storage_size")]
    public required string StorageSize { get; init; }

    /// <summary>The <c>version</c> property.</summary>
    [JsonPropertyName("version")]
    public required string Version { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(ManagedPostgresqlCrdSpecResponse? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(BackupRetention, other.BackupRetention)
        && global::Hyperfluid.Equality.Equal(BackupSchedule, other.BackupSchedule)
        && global::Hyperfluid.Equality.Equal(CpuLimit, other.CpuLimit)
        && global::Hyperfluid.Equality.Equal(CpuRequest, other.CpuRequest)
        && global::Hyperfluid.Equality.Equal(EffectiveVolumeBackend, other.EffectiveVolumeBackend)
        && global::Hyperfluid.Equality.Equal(Egress, other.Egress)
        && global::Hyperfluid.Equality.Equal(EgressStatus, other.EgressStatus)
        && global::Hyperfluid.Equality.Equal(EnableSuperuserAccess, other.EnableSuperuserAccess)
        && global::Hyperfluid.Equality.Equal(Engine, other.Engine)
        && global::Hyperfluid.Equality.Equal(ExposeToInternet, other.ExposeToInternet)
        && global::Hyperfluid.Equality.Equal(HasBackup, other.HasBackup)
        && global::Hyperfluid.Equality.Equal(HasBackupTarget, other.HasBackupTarget)
        && global::Hyperfluid.Equality.Equal(HasPooler, other.HasPooler)
        && global::Hyperfluid.Equality.Equal(Instances, other.Instances)
        && global::Hyperfluid.Equality.Equal(MemoryLimit, other.MemoryLimit)
        && global::Hyperfluid.Equality.Equal(MemoryRequest, other.MemoryRequest)
        && global::Hyperfluid.Equality.Equal(PlacementGroup, other.PlacementGroup)
        && global::Hyperfluid.Equality.Equal(PlatformPlaced, other.PlatformPlaced)
        && global::Hyperfluid.Equality.Equal(PortForward, other.PortForward)
        && global::Hyperfluid.Equality.Equal(PortForwardAllowed, other.PortForwardAllowed)
        && global::Hyperfluid.Equality.Equal(StorageClass, other.StorageClass)
        && global::Hyperfluid.Equality.Equal(StorageSize, other.StorageSize)
        && global::Hyperfluid.Equality.Equal(Version, other.Version)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(BackupRetention));
        hash.Add(global::Hyperfluid.Equality.Hash(BackupSchedule));
        hash.Add(global::Hyperfluid.Equality.Hash(CpuLimit));
        hash.Add(global::Hyperfluid.Equality.Hash(CpuRequest));
        hash.Add(global::Hyperfluid.Equality.Hash(EffectiveVolumeBackend));
        hash.Add(global::Hyperfluid.Equality.Hash(Egress));
        hash.Add(global::Hyperfluid.Equality.Hash(EgressStatus));
        hash.Add(global::Hyperfluid.Equality.Hash(EnableSuperuserAccess));
        hash.Add(global::Hyperfluid.Equality.Hash(Engine));
        hash.Add(global::Hyperfluid.Equality.Hash(ExposeToInternet));
        hash.Add(global::Hyperfluid.Equality.Hash(HasBackup));
        hash.Add(global::Hyperfluid.Equality.Hash(HasBackupTarget));
        hash.Add(global::Hyperfluid.Equality.Hash(HasPooler));
        hash.Add(global::Hyperfluid.Equality.Hash(Instances));
        hash.Add(global::Hyperfluid.Equality.Hash(MemoryLimit));
        hash.Add(global::Hyperfluid.Equality.Hash(MemoryRequest));
        hash.Add(global::Hyperfluid.Equality.Hash(PlacementGroup));
        hash.Add(global::Hyperfluid.Equality.Hash(PlatformPlaced));
        hash.Add(global::Hyperfluid.Equality.Hash(PortForward));
        hash.Add(global::Hyperfluid.Equality.Hash(PortForwardAllowed));
        hash.Add(global::Hyperfluid.Equality.Hash(StorageClass));
        hash.Add(global::Hyperfluid.Equality.Hash(StorageSize));
        hash.Add(global::Hyperfluid.Equality.Hash(Version));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

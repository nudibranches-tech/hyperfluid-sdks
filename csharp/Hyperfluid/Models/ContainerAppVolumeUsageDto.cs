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
/// One persistent volume of a container app with its current fill.
/// </summary>
public sealed partial record ContainerAppVolumeUsageDto
{
    /// <summary>The <c>backup</c> property.</summary>
    [JsonPropertyName("backup")]
    public VolumeBackupCoverageResponse? Backup { get; init; }

    /// <summary>
    /// The filesystem's capacity in bytes — a little under <c>size</c>, the
    /// filesystem keeps its own overhead. <c>null</c> without a recent sample.
    /// </summary>
    [JsonPropertyName("capacity_bytes")]
    public long? CapacityBytes { get; init; }

    /// <summary>
    /// The <c>PersistentVolumeClaim</c> backing it (<c>&lt;app&gt;-&lt;name&gt;</c>).
    /// </summary>
    [JsonPropertyName("claim_name")]
    public required string ClaimName { get; init; }

    /// <summary>
    /// The class the volume is actually on: the class the operator recorded
    /// for it (<c>status.volumes</c>), else the cluster default's name when the
    /// volume took it, else <c>storage_class</c>. <c>null</c> when none is known.
    /// </summary>
    [JsonPropertyName("effective_storage_class")]
    public string? EffectiveStorageClass { get; init; }

    /// <summary>The <c>effective_volume_backend</c> property.</summary>
    [JsonPropertyName("effective_volume_backend")]
    public EffectiveVolumeBackend? EffectiveVolumeBackend { get; init; }

    /// <summary>
    /// Absolute mount path inside the container.
    /// </summary>
    [JsonPropertyName("mount_path")]
    public required string MountPath { get; init; }

    /// <summary>
    /// <c>spec.persistence[*].name</c> — the volume's logical name within the app.
    /// </summary>
    [JsonPropertyName("name")]
    public required string Name { get; init; }

    /// <summary>
    /// Requested size, the K8s quantity the app was created with (e.g. <c>10Gi</c>).
    /// </summary>
    [JsonPropertyName("size")]
    public required string Size { get; init; }

    /// <summary>
    /// StorageClass the claim was provisioned from; <c>null</c> when the cluster
    /// default applies.
    /// </summary>
    [JsonPropertyName("storage_class")]
    public string? StorageClass { get; init; }

    /// <summary>
    /// <c>used / capacity</c> in percent; <c>null</c> when either side is unknown.
    /// </summary>
    [JsonPropertyName("usage_percent")]
    public double? UsagePercent { get; init; }

    /// <summary>
    /// Bytes in use on the volume's filesystem. <c>null</c> without a recent
    /// sample — the kubelet only reports a volume while a pod has it mounted.
    /// </summary>
    [JsonPropertyName("used_bytes")]
    public long? UsedBytes { get; init; }

    /// <summary>
    /// The <c>VolumeBackend</c> <c>effective_storage_class</c> belongs to, when the
    /// platform's volume catalogue links it. <c>null</c> when the class is not
    /// linked to a backend.
    /// </summary>
    [JsonPropertyName("volume_backend")]
    public string? VolumeBackend { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(ContainerAppVolumeUsageDto? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Backup, other.Backup)
        && global::Hyperfluid.Equality.Equal(CapacityBytes, other.CapacityBytes)
        && global::Hyperfluid.Equality.Equal(ClaimName, other.ClaimName)
        && global::Hyperfluid.Equality.Equal(EffectiveStorageClass, other.EffectiveStorageClass)
        && global::Hyperfluid.Equality.Equal(EffectiveVolumeBackend, other.EffectiveVolumeBackend)
        && global::Hyperfluid.Equality.Equal(MountPath, other.MountPath)
        && global::Hyperfluid.Equality.Equal(Name, other.Name)
        && global::Hyperfluid.Equality.Equal(Size, other.Size)
        && global::Hyperfluid.Equality.Equal(StorageClass, other.StorageClass)
        && global::Hyperfluid.Equality.Equal(UsagePercent, other.UsagePercent)
        && global::Hyperfluid.Equality.Equal(UsedBytes, other.UsedBytes)
        && global::Hyperfluid.Equality.Equal(VolumeBackend, other.VolumeBackend)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Backup));
        hash.Add(global::Hyperfluid.Equality.Hash(CapacityBytes));
        hash.Add(global::Hyperfluid.Equality.Hash(ClaimName));
        hash.Add(global::Hyperfluid.Equality.Hash(EffectiveStorageClass));
        hash.Add(global::Hyperfluid.Equality.Hash(EffectiveVolumeBackend));
        hash.Add(global::Hyperfluid.Equality.Hash(MountPath));
        hash.Add(global::Hyperfluid.Equality.Hash(Name));
        hash.Add(global::Hyperfluid.Equality.Hash(Size));
        hash.Add(global::Hyperfluid.Equality.Hash(StorageClass));
        hash.Add(global::Hyperfluid.Equality.Hash(UsagePercent));
        hash.Add(global::Hyperfluid.Equality.Hash(UsedBytes));
        hash.Add(global::Hyperfluid.Equality.Hash(VolumeBackend));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

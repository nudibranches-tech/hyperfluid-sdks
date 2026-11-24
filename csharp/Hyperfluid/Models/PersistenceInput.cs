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
/// One persistent volume attached to the container.
/// </summary>
/// <remarks>
/// Lifecycle is coupled to the <c>ContainerApp</c> — deleting the app deletes the
/// PVC, which in turn releases the PV per its StorageClass <c>reclaimPolicy</c>.
/// <c>size</c>, <c>storageClass</c> and <c>access</c> are immutable after creation (volume
/// expansion is out of scope for v1).
/// </remarks>
public sealed partial record PersistenceInput
{
    /// <summary>The <c>access</c> property.</summary>
    [JsonPropertyName("access")]
    public PersistenceAccess? Access { get; init; }

    /// <summary>
    /// Absolute filesystem path inside the container, e.g. <c>/data</c>.
    /// </summary>
    [JsonPropertyName("mount_path")]
    public required string MountPath { get; init; }

    /// <summary>
    /// Logical name within the <c>ContainerApp</c>. Must be a DNS-1123 label
    /// fragment (lowercase letters, digits, hyphens; 1-50 chars; cannot start
    /// or end with a hyphen).
    /// </summary>
    [JsonPropertyName("name")]
    public required string Name { get; init; }

    /// <summary>
    /// A restore point (<c>GET /volume-backups</c>) of an app's volume to create this volume from.
    /// The restore is started before the app and holds the volume until it is done, so the app
    /// starts on the restored data. Needs <c>volume_backup:restore</c>; <c>400</c> when the volume is
    /// smaller than the point (<c>restore_size_bytes</c>) or <c>perReplica</c>, <c>409</c> when the point is
    /// not complete. Not stored in the app.
    /// </summary>
    [JsonPropertyName("restore_from")]
    public string? RestoreFrom { get; init; }

    /// <summary>
    /// K8s storage quantity, e.g. <c>"10Gi"</c>, <c>"500Mi"</c>.
    /// </summary>
    [JsonPropertyName("size")]
    public required string Size { get; init; }

    /// <summary>
    /// StorageClass name. When omitted, the cluster default is used. Under
    /// the <c>Enforced</c> volume catalogue the class must belong to a backend
    /// granted to the environment (else 422); prefer <c>volume_backend</c>.
    /// Mutually exclusive with <c>volume_backend</c>.
    /// </summary>
    [JsonPropertyName("storage_class")]
    public string? StorageClass { get; init; }

    /// <summary>
    /// Volume backend (a <c>VolumeBackend</c> id, from
    /// <c>GET /organizations/{id}/volume-backends</c>) to place the volume on.
    /// Omitted, the platform resolves the default at reconcile time and
    /// nothing is stored. Mutually exclusive with <c>storage_class</c>; <c>403</c> when
    /// the backend is not granted to the environment, <c>422</c> when it is not
    /// ready or does not serve this volume's access mode.
    /// </summary>
    [JsonPropertyName("volume_backend")]
    public string? VolumeBackend { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(PersistenceInput? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Access, other.Access)
        && global::Hyperfluid.Equality.Equal(MountPath, other.MountPath)
        && global::Hyperfluid.Equality.Equal(Name, other.Name)
        && global::Hyperfluid.Equality.Equal(RestoreFrom, other.RestoreFrom)
        && global::Hyperfluid.Equality.Equal(Size, other.Size)
        && global::Hyperfluid.Equality.Equal(StorageClass, other.StorageClass)
        && global::Hyperfluid.Equality.Equal(VolumeBackend, other.VolumeBackend)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Access));
        hash.Add(global::Hyperfluid.Equality.Hash(MountPath));
        hash.Add(global::Hyperfluid.Equality.Hash(Name));
        hash.Add(global::Hyperfluid.Equality.Hash(RestoreFrom));
        hash.Add(global::Hyperfluid.Equality.Hash(Size));
        hash.Add(global::Hyperfluid.Equality.Hash(StorageClass));
        hash.Add(global::Hyperfluid.Equality.Hash(VolumeBackend));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

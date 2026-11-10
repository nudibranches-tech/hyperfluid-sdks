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
/// The environment's shared work volume (ADR-0050 §2). Omitted fields resolve
/// to the platform defaults.
/// </summary>
public sealed partial record NextflowStorageRequest
{
    /// <summary>
    /// Requested size of the work volume, as a Kubernetes quantity (<c>500Gi</c>).
    /// May grow; a PATCH that would shrink it is refused with a 400.
    /// </summary>
    [JsonPropertyName("size")]
    public string? Size { get; init; }

    /// <summary>
    /// <c>ReadWriteMany</c> StorageClass. Immutable once bound: a PATCH that would
    /// change it away from an already-set value is refused with a 400.
    /// </summary>
    [JsonPropertyName("storage_class_name")]
    public string? StorageClassName { get; init; }

    /// <summary>
    /// Volume backend (a <c>VolumeBackend</c> id, from
    /// <c>GET /organizations/{id}/volume-backends?product=NextflowWork</c>) for the
    /// work volume, which needs <c>ReadWriteMany</c>. Omitted, the platform
    /// resolves the default at reconcile time and nothing is stored. Mutually
    /// exclusive with <c>storage_class_name</c>; <c>403</c> when the backend is not
    /// granted to the environment, <c>422</c> when it is not ready or is not
    /// <c>ReadWriteMany</c>. Never returned: reads show the effective backend.
    /// </summary>
    [JsonPropertyName("volume_backend")]
    public string? VolumeBackend { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(NextflowStorageRequest? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Size, other.Size)
        && global::Hyperfluid.Equality.Equal(StorageClassName, other.StorageClassName)
        && global::Hyperfluid.Equality.Equal(VolumeBackend, other.VolumeBackend)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Size));
        hash.Add(global::Hyperfluid.Equality.Hash(StorageClassName));
        hash.Add(global::Hyperfluid.Equality.Hash(VolumeBackend));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

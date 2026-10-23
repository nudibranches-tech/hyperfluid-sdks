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
    /// K8s storage quantity, e.g. <c>"10Gi"</c>, <c>"500Mi"</c>.
    /// </summary>
    [JsonPropertyName("size")]
    public required string Size { get; init; }

    /// <summary>
    /// StorageClass name. When omitted, the cluster default is used.
    /// </summary>
    [JsonPropertyName("storage_class")]
    public string? StorageClass { get; init; }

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
        && global::Hyperfluid.Equality.Equal(Size, other.Size)
        && global::Hyperfluid.Equality.Equal(StorageClass, other.StorageClass)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Access));
        hash.Add(global::Hyperfluid.Equality.Hash(MountPath));
        hash.Add(global::Hyperfluid.Equality.Hash(Name));
        hash.Add(global::Hyperfluid.Equality.Hash(Size));
        hash.Add(global::Hyperfluid.Equality.Hash(StorageClass));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

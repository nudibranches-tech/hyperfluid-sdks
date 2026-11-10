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
/// Granular volume limits of an organization: on a plan
/// (<c>quota_profiles.storage_limits</c>) and, merged per key on top of it, in the
/// org's <c>custom_limits.storage_limits</c>. GiB values, <c>-1</c> = unlimited.
/// </summary>
/// <remarks>
/// Backend keys are backend ids (DNS-1123 labels). A key naming no backend of
/// this cluster is inert: a plan is platform-wide. Product keys are the D5
/// product names; only [<c>VolumeProduct::COUNTED</c>] products are accepted.
/// </remarks>
public sealed partial record StorageLimits
{
    /// <summary>
    /// GiB per backend id, every counted product together.
    /// </summary>
    [JsonPropertyName("by_backend")]
    public IReadOnlyDictionary<string, long>? ByBackend { get; init; }

    /// <summary>
    /// GiB per product on one backend: <c>{ backend: { product: GiB } }</c>.
    /// </summary>
    [JsonPropertyName("by_backend_product")]
    public IReadOnlyDictionary<string, IReadOnlyDictionary<string, long>>? ByBackendProduct { get; init; }

    /// <summary>
    /// GiB per product, every backend together.
    /// </summary>
    [JsonPropertyName("by_product")]
    public IReadOnlyDictionary<string, long>? ByProduct { get; init; }

    /// <summary>
    /// Largest single volume, in GiB (no instance/replica multiplier).
    /// </summary>
    [JsonPropertyName("max_volume_gb")]
    public long? MaxVolumeGb { get; init; }

    /// <summary>
    /// Number of volumes (each instance, broker or per-replica claim counts).
    /// </summary>
    [JsonPropertyName("max_volumes")]
    public long? MaxVolumes { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(StorageLimits? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(ByBackend, other.ByBackend)
        && global::Hyperfluid.Equality.Equal(ByBackendProduct, other.ByBackendProduct)
        && global::Hyperfluid.Equality.Equal(ByProduct, other.ByProduct)
        && global::Hyperfluid.Equality.Equal(MaxVolumeGb, other.MaxVolumeGb)
        && global::Hyperfluid.Equality.Equal(MaxVolumes, other.MaxVolumes)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(ByBackend));
        hash.Add(global::Hyperfluid.Equality.Hash(ByBackendProduct));
        hash.Add(global::Hyperfluid.Equality.Hash(ByProduct));
        hash.Add(global::Hyperfluid.Equality.Hash(MaxVolumeGb));
        hash.Add(global::Hyperfluid.Equality.Hash(MaxVolumes));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

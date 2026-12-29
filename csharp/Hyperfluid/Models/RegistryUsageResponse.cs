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
/// The per-harbor registry usage / quota read model.
/// </summary>
public sealed partial record RegistryUsageResponse
{
    /// <summary>
    /// Best-effort total size in bytes (<c>Σ config + layers</c> over visible tags).
    /// **Approximate** — see <c>byte_usage_pending</c>.
    /// </summary>
    [JsonPropertyName("approximate_size_bytes")]
    public required long ApproximateSizeBytes { get; init; }

    /// <summary>
    /// <c>true</c> while byte-level usage is approximate: it is summed from the manifests the caller can
    /// see, and a layer shared by two projects counts twice. Show the size as approximate while
    /// this is <c>true</c>.
    /// </summary>
    [JsonPropertyName("byte_usage_pending")]
    public required bool ByteUsagePending { get; init; }

    /// <summary>
    /// The quota enforced on the registry's storage, in bytes, whether set on
    /// the registry or inherited. <c>null</c> when none is enforced, or when it
    /// could not be read.
    /// </summary>
    [JsonPropertyName("effective_quota_bytes")]
    public long? EffectiveQuotaBytes { get; init; }

    /// <summary>
    /// Per-project rollup.
    /// </summary>
    [JsonPropertyName("projects")]
    public required IReadOnlyList<RegistryProjectUsageResponse> Projects { get; init; }

    /// <summary>
    /// The quota set on this registry, in GB. <c>null</c> means it inherits one:
    /// <c>effective_quota_bytes</c> says which quota applies either way.
    /// </summary>
    [JsonPropertyName("quota_limit_gb")]
    public int? QuotaLimitGb { get; init; }

    /// <summary>
    /// The quota is reached: pushes are refused until storage is freed or the
    /// quota is raised.
    /// </summary>
    [JsonPropertyName("quota_reached")]
    public bool? QuotaReached { get; init; }

    /// <summary>
    /// Total repositories the caller can see (all projects of the environment).
    /// </summary>
    [JsonPropertyName("repository_count")]
    public required long RepositoryCount { get; init; }

    /// <summary>
    /// What the registry's storage holds, in bytes, everything included (images
    /// deleted but not yet garbage-collected too). This is what the quota is
    /// checked against, measured every 15 minutes. <c>null</c> when there is no
    /// recent measure.
    /// </summary>
    [JsonPropertyName("storage_used_bytes")]
    public long? StorageUsedBytes { get; init; }

    /// <summary>
    /// Total tags across those repositories.
    /// </summary>
    [JsonPropertyName("tag_count")]
    public required long TagCount { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(RegistryUsageResponse? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(ApproximateSizeBytes, other.ApproximateSizeBytes)
        && global::Hyperfluid.Equality.Equal(ByteUsagePending, other.ByteUsagePending)
        && global::Hyperfluid.Equality.Equal(EffectiveQuotaBytes, other.EffectiveQuotaBytes)
        && global::Hyperfluid.Equality.Equal(Projects, other.Projects)
        && global::Hyperfluid.Equality.Equal(QuotaLimitGb, other.QuotaLimitGb)
        && global::Hyperfluid.Equality.Equal(QuotaReached, other.QuotaReached)
        && global::Hyperfluid.Equality.Equal(RepositoryCount, other.RepositoryCount)
        && global::Hyperfluid.Equality.Equal(StorageUsedBytes, other.StorageUsedBytes)
        && global::Hyperfluid.Equality.Equal(TagCount, other.TagCount)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(ApproximateSizeBytes));
        hash.Add(global::Hyperfluid.Equality.Hash(ByteUsagePending));
        hash.Add(global::Hyperfluid.Equality.Hash(EffectiveQuotaBytes));
        hash.Add(global::Hyperfluid.Equality.Hash(Projects));
        hash.Add(global::Hyperfluid.Equality.Hash(QuotaLimitGb));
        hash.Add(global::Hyperfluid.Equality.Hash(QuotaReached));
        hash.Add(global::Hyperfluid.Equality.Hash(RepositoryCount));
        hash.Add(global::Hyperfluid.Equality.Hash(StorageUsedBytes));
        hash.Add(global::Hyperfluid.Equality.Hash(TagCount));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

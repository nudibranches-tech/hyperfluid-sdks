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
/// The per-harbor registry usage / quota read model (ADR-0014 #2303).
/// </summary>
/// <remarks>
/// Returns the **exact per-harbor quota limit** (from the Registry CR
/// <c>spec.storage_quota_gb</c>; <c>null</c> ⇒ inherits the org <c>OrgStorage</c> quota), plus
/// repository / tag **counts** and a **best-effort** size sum derived from the
/// manifests the caller can pull. **Byte-level per-project usage accounting is
/// DEFERRED to #2300** (push-time blob accounting in the broker); until then
/// <c>byte_usage_pending = true</c> flags every size field as approximate and not
/// authoritative — the UI (#2307) must label it as such.
/// </remarks>
public sealed partial record RegistryUsageResponse
{
    /// <summary>
    /// Best-effort total size in bytes (<c>Σ config + layers</c> over visible tags).
    /// **Approximate** — see <c>byte_usage_pending</c>.
    /// </summary>
    [JsonPropertyName("approximate_size_bytes")]
    public required long ApproximateSizeBytes { get; init; }

    /// <summary>
    /// <c>true</c> in v1: byte-level usage is best-effort (summed from manifests the
    /// caller can see, blobs double-counted across projects à la Harbor) and
    /// **authoritative per-project byte accounting is pending #2300**. The UI
    /// must surface size as approximate while this is <c>true</c>.
    /// </summary>
    [JsonPropertyName("byte_usage_pending")]
    public required bool ByteUsagePending { get; init; }

    /// <summary>
    /// Per-project rollup.
    /// </summary>
    [JsonPropertyName("projects")]
    public required IReadOnlyList<RegistryProjectUsageResponse> Projects { get; init; }

    /// <summary>
    /// Per-org storage quota in GB (exact, via the Ceph tenant <c>max_size</c>).
    /// <c>null</c> means the registry inherits the org's <c>OrgStorage</c> quota (the
    /// effective limit is resolved by the operator and not on the CR spec).
    /// </summary>
    [JsonPropertyName("quota_limit_gb")]
    public int? QuotaLimitGb { get; init; }

    /// <summary>
    /// Total repositories the caller can see (all projects, gated by org role).
    /// </summary>
    [JsonPropertyName("repository_count")]
    public required long RepositoryCount { get; init; }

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
        && global::Hyperfluid.Equality.Equal(Projects, other.Projects)
        && global::Hyperfluid.Equality.Equal(QuotaLimitGb, other.QuotaLimitGb)
        && global::Hyperfluid.Equality.Equal(RepositoryCount, other.RepositoryCount)
        && global::Hyperfluid.Equality.Equal(TagCount, other.TagCount)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(ApproximateSizeBytes));
        hash.Add(global::Hyperfluid.Equality.Hash(ByteUsagePending));
        hash.Add(global::Hyperfluid.Equality.Hash(Projects));
        hash.Add(global::Hyperfluid.Equality.Hash(QuotaLimitGb));
        hash.Add(global::Hyperfluid.Equality.Hash(RepositoryCount));
        hash.Add(global::Hyperfluid.Equality.Hash(TagCount));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

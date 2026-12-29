// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>PatchOrgStorageRequest</c> object.</summary>
public sealed partial record PatchOrgStorageRequest
{
    /// <summary>
    /// New default per-bucket quota in GB. Applied to *new* buckets.
    /// </summary>
    [JsonPropertyName("default_per_bucket_quota_gb")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<int?>))]
    public MaybeUnset<int?> DefaultPerBucketQuotaGb { get; init; }

    /// <summary>
    /// Org-wide kill switch. <c>true</c> denies all mutating S3 ops across the org
    /// until flipped back. Reads stay unaffected.
    /// </summary>
    [JsonPropertyName("freeze_writes")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<bool?>))]
    public MaybeUnset<bool?> FreezeWrites { get; init; }

    /// <summary>
    /// Object storage gateway replicas.
    /// </summary>
    [JsonPropertyName("rgw_instances")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<int?>))]
    public MaybeUnset<int?> RgwInstances { get; init; }

    /// <summary>
    /// Org-wide soft cap in GB. Advisory; sum-of-tenant quotas should fit.
    /// </summary>
    [JsonPropertyName("storage_quota_gb")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<int?>))]
    public MaybeUnset<int?> StorageQuotaGb { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(PatchOrgStorageRequest? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(DefaultPerBucketQuotaGb, other.DefaultPerBucketQuotaGb)
        && global::Hyperfluid.Equality.Equal(FreezeWrites, other.FreezeWrites)
        && global::Hyperfluid.Equality.Equal(RgwInstances, other.RgwInstances)
        && global::Hyperfluid.Equality.Equal(StorageQuotaGb, other.StorageQuotaGb)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(DefaultPerBucketQuotaGb));
        hash.Add(global::Hyperfluid.Equality.Hash(FreezeWrites));
        hash.Add(global::Hyperfluid.Equality.Hash(RgwInstances));
        hash.Add(global::Hyperfluid.Equality.Hash(StorageQuotaGb));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

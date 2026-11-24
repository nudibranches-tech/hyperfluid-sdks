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
/// Audit payload of a bucket creation: who created it, where, and with what.
/// Tag keys are recorded, never their values.
/// </summary>
public sealed partial record BucketCreatedLog
{
    /// <summary>
    /// <c>user:&lt;user id&gt;</c> or <c>sa:&lt;client id&gt;</c>.
    /// </summary>
    [JsonPropertyName("actor")]
    public required string Actor { get; init; }

    /// <summary>The <c>bucket</c> property.</summary>
    [JsonPropertyName("bucket")]
    public required string Bucket { get; init; }

    /// <summary>The <c>harbor</c> property.</summary>
    [JsonPropertyName("harbor")]
    public required string Harbor { get; init; }

    /// <summary>The <c>lifecycle_rule_ids</c> property.</summary>
    [JsonPropertyName("lifecycle_rule_ids")]
    public IReadOnlyList<string>? LifecycleRuleIds { get; init; }

    /// <summary>The <c>object_lock</c> property.</summary>
    [JsonPropertyName("object_lock")]
    public required bool ObjectLock { get; init; }

    /// <summary>
    /// <c>GOVERNANCE</c> or <c>COMPLIANCE</c>, when a default retention was set.
    /// </summary>
    [JsonPropertyName("object_lock_mode")]
    public string? ObjectLockMode { get; init; }

    /// <summary>The <c>object_lock_retention_days</c> property.</summary>
    [JsonPropertyName("object_lock_retention_days")]
    public int? ObjectLockRetentionDays { get; init; }

    /// <summary>The <c>object_lock_retention_years</c> property.</summary>
    [JsonPropertyName("object_lock_retention_years")]
    public int? ObjectLockRetentionYears { get; init; }

    /// <summary>
    /// <c>console</c> (REST) or <c>s3</c> (s0's delegated <c>CreateBucket</c>).
    /// </summary>
    [JsonPropertyName("origin")]
    public required string Origin { get; init; }

    /// <summary>The <c>quota_gb</c> property.</summary>
    [JsonPropertyName("quota_gb")]
    public int? QuotaGb { get; init; }

    /// <summary>
    /// What every grant on the bucket names: <c>&lt;environment slug&gt;/&lt;object
    /// name&gt;</c>; named <c>resource_id</c> so the audit-log API's filter reaches it.
    /// </summary>
    [JsonPropertyName("resource_id")]
    public required string ResourceId { get; init; }

    /// <summary>The <c>sensitivity</c> property.</summary>
    [JsonPropertyName("sensitivity")]
    public string? Sensitivity { get; init; }

    /// <summary>The <c>tag_keys</c> property.</summary>
    [JsonPropertyName("tag_keys")]
    public IReadOnlyList<string>? TagKeys { get; init; }

    /// <summary>The <c>versioning_enabled</c> property.</summary>
    [JsonPropertyName("versioning_enabled")]
    public required bool VersioningEnabled { get; init; }

    /// <summary>The <c>zone_id</c> property.</summary>
    [JsonPropertyName("zone_id")]
    public required string ZoneId { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(BucketCreatedLog? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Actor, other.Actor)
        && global::Hyperfluid.Equality.Equal(Bucket, other.Bucket)
        && global::Hyperfluid.Equality.Equal(Harbor, other.Harbor)
        && global::Hyperfluid.Equality.Equal(LifecycleRuleIds, other.LifecycleRuleIds)
        && global::Hyperfluid.Equality.Equal(ObjectLock, other.ObjectLock)
        && global::Hyperfluid.Equality.Equal(ObjectLockMode, other.ObjectLockMode)
        && global::Hyperfluid.Equality.Equal(ObjectLockRetentionDays, other.ObjectLockRetentionDays)
        && global::Hyperfluid.Equality.Equal(ObjectLockRetentionYears, other.ObjectLockRetentionYears)
        && global::Hyperfluid.Equality.Equal(Origin, other.Origin)
        && global::Hyperfluid.Equality.Equal(QuotaGb, other.QuotaGb)
        && global::Hyperfluid.Equality.Equal(ResourceId, other.ResourceId)
        && global::Hyperfluid.Equality.Equal(Sensitivity, other.Sensitivity)
        && global::Hyperfluid.Equality.Equal(TagKeys, other.TagKeys)
        && global::Hyperfluid.Equality.Equal(VersioningEnabled, other.VersioningEnabled)
        && global::Hyperfluid.Equality.Equal(ZoneId, other.ZoneId)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Actor));
        hash.Add(global::Hyperfluid.Equality.Hash(Bucket));
        hash.Add(global::Hyperfluid.Equality.Hash(Harbor));
        hash.Add(global::Hyperfluid.Equality.Hash(LifecycleRuleIds));
        hash.Add(global::Hyperfluid.Equality.Hash(ObjectLock));
        hash.Add(global::Hyperfluid.Equality.Hash(ObjectLockMode));
        hash.Add(global::Hyperfluid.Equality.Hash(ObjectLockRetentionDays));
        hash.Add(global::Hyperfluid.Equality.Hash(ObjectLockRetentionYears));
        hash.Add(global::Hyperfluid.Equality.Hash(Origin));
        hash.Add(global::Hyperfluid.Equality.Hash(QuotaGb));
        hash.Add(global::Hyperfluid.Equality.Hash(ResourceId));
        hash.Add(global::Hyperfluid.Equality.Hash(Sensitivity));
        hash.Add(global::Hyperfluid.Equality.Hash(TagKeys));
        hash.Add(global::Hyperfluid.Equality.Hash(VersioningEnabled));
        hash.Add(global::Hyperfluid.Equality.Hash(ZoneId));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

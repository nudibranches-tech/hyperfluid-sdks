// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>HFBucketDetail</c> object.</summary>
public sealed partial record HfBucketDetail
{
    /// <summary>
    /// The bucket is under Object Lock and the platform backs up its backend
    /// (<c>Managed</c> coverage), but that copy keeps neither the retention, the
    /// legal holds nor the previous versions: a restore would not be locked
    /// as the bucket is. False for a bucket the platform does not back up.
    /// </summary>
    [JsonPropertyName("backup_lock_metadata_not_preserved")]
    public bool? BackupLockMetadataNotPreserved { get; init; }

    /// <summary>
    /// Tenant-prefixed bucket name materialized by the operator on RGW
    /// (i.e. <c>.status.bucket_name</c>). Equals <c>name</c> for non-prefixed
    /// deployments; surfaced separately so the UI can show what the
    /// underlying object store actually sees. <c>None</c> while the operator
    /// has not yet stamped the status field.
    /// </summary>
    [JsonPropertyName("bucket_name")]
    public string? BucketName { get; init; }

    /// <summary>The <c>config_applied</c> property.</summary>
    [JsonPropertyName("config_applied")]
    public required ConfigAppliedView ConfigApplied { get; init; }

    /// <summary>The <c>created_at</c> property.</summary>
    [JsonPropertyName("created_at")]
    public required string CreatedAt { get; init; }

    /// <summary>
    /// True once the bucket is being deleted (the HFBucket has a
    /// <c>deletionTimestamp</c>) and the operator's finalizer has not let it go
    /// yet: whatever <c>ready</c> says, the bucket is on its way out.
    /// </summary>
    [JsonPropertyName("deleting")]
    public bool? Deleting { get; init; }

    /// <summary>
    /// External HTTPS S3 endpoint URL clients use to reach this bucket.
    /// </summary>
    [JsonPropertyName("endpoint")]
    public string? Endpoint { get; init; }

    /// <summary>
    /// True when writes are administratively frozen on this bucket.
    /// </summary>
    [JsonPropertyName("freeze_writes")]
    public required bool FreezeWrites { get; init; }

    /// <summary>The <c>harbor_name</c> property.</summary>
    [JsonPropertyName("harbor_name")]
    public required string HarborName { get; init; }

    /// <summary>The <c>name</c> property.</summary>
    [JsonPropertyName("name")]
    public required string Name { get; init; }

    /// <summary>
    /// Object count from the same reading. <c>None</c> likewise.
    /// </summary>
    [JsonPropertyName("object_count")]
    public long? ObjectCount { get; init; }

    /// <summary>
    /// Effective per-bucket quota in GB actually enforced on RGW: an explicit
    /// <c>spec.quotaGb</c> override if set, otherwise the org-wide default. <c>None</c>
    /// means no quota is enforced (genuinely unlimited).
    /// </summary>
    [JsonPropertyName("quota_gb")]
    public int? QuotaGb { get; init; }

    /// <summary>
    /// True when <c>quota_gb</c> reflects the org-wide default rather than an
    /// explicit per-bucket override (the bucket has no <c>spec.quotaGb</c> and
    /// inherits <c>OrgStorage.defaultPerBucketQuotaGb</c>). Lets the UI show the
    /// inherited value without pinning it as an override on save.
    /// </summary>
    [JsonPropertyName("quota_is_default")]
    public required bool QuotaIsDefault { get; init; }

    /// <summary>
    /// True when the bucket's grant on its backend is gone (ADR-0048 D4, the
    /// HFBucket's <c>GrantRevoked</c> condition): the bucket is kept and readable,
    /// but writes are refused and nothing new is created on it.
    /// </summary>
    [JsonPropertyName("read_only")]
    public bool? ReadOnly { get; init; }

    /// <summary>
    /// Why the bucket is read-only: the <c>GrantRevoked</c> condition's message,
    /// in the operator's words (it names CRD fields). Secondary detail: a
    /// tenant-facing UI words <c>read_only_reason_code</c> instead.
    /// </summary>
    [JsonPropertyName("read_only_reason")]
    public string? ReadOnlyReason { get; init; }

    /// <summary>
    /// The <c>GrantRevoked</c> condition's reason, a stable code for why the
    /// bucket is read-only: <c>NoGrant</c>, <c>HarborNotGranted</c>, <c>DuplicateGrant</c>,
    /// <c>BackendNotFound</c>, <c>PlatformBackend</c>, <c>SharedIsolationNotAccepted</c>
    /// (the operator's <c>GrantRefusal</c> reasons), or <c>GrantRevoked</c> when it
    /// gave none.
    /// </summary>
    [JsonPropertyName("read_only_reason_code")]
    public string? ReadOnlyReasonCode { get; init; }

    /// <summary>The <c>ready</c> property.</summary>
    [JsonPropertyName("ready")]
    public required bool Ready { get; init; }

    /// <summary>
    /// The <c>Ready</c> condition's reason (<c>BucketProvisioned</c>, <c>NotGranted</c>,
    /// <c>Conflict</c>, <c>BackendNotReady</c>, ...), so a caller can tell a refused
    /// bucket from one still provisioning.
    /// </summary>
    [JsonPropertyName("ready_reason")]
    public string? ReadyReason { get; init; }

    /// <summary>
    /// S3-protocol region clients must sign with. This is the RGW zonegroup
    /// <c>api_name</c> the backend signs SigV4 against (<c>"default"</c>), **not** a
    /// physical location — surfaced so SDKs can be configured correctly.
    /// </summary>
    [JsonPropertyName("region")]
    public required string Region { get; init; }

    /// <summary>
    /// True when this bucket's zone runs an S3 gateway, i.e. when a session
    /// could actually be minted for it. Resolved with the SAME predicate the
    /// session endpoint enforces, so the console cannot offer a credential the
    /// server would refuse — nor hide one it would grant.
    /// </summary>
    [JsonPropertyName("s3_gateway_enabled")]
    public required bool S3GatewayEnabled { get; init; }

    /// <summary>
    /// Bytes the bucket holds on its backend, unfinished multipart uploads
    /// and noncurrent versions included, as the platform's usage sweep last
    /// read it (every 15 minutes). <c>None</c> until the bucket has a reading less
    /// than an hour old.
    /// </summary>
    [JsonPropertyName("size_bytes")]
    public long? SizeBytes { get; init; }

    /// <summary>The <c>source</c> property.</summary>
    [JsonPropertyName("source")]
    public ResourceOrigin? Source { get; init; }

    /// <summary>The <c>status_message</c> property.</summary>
    [JsonPropertyName("status_message")]
    public string? StatusMessage { get; init; }

    /// <summary>The <c>tags</c> property.</summary>
    [JsonPropertyName("tags")]
    public required BucketTagsView Tags { get; init; }

    /// <summary>
    /// Storage zone the bucket lives in (<c>"default"</c> for the primary).
    /// </summary>
    [JsonPropertyName("zone_id")]
    public required string ZoneId { get; init; }

    /// <summary>
    /// The zone's display name, from the backend catalogue — present even
    /// while the zone is not granted (and so absent from the zone list).
    /// <c>None</c> when no backend serves the zone any more.
    /// </summary>
    [JsonPropertyName("zone_name")]
    public string? ZoneName { get; init; }

    /// <summary>
    /// The zone backend's free-form tier label (<c>spec.tier</c>), from the same
    /// catalogue; <c>None</c> when it has none or no backend serves the zone.
    /// </summary>
    [JsonPropertyName("zone_tier")]
    public string? ZoneTier { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(HfBucketDetail? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(BackupLockMetadataNotPreserved, other.BackupLockMetadataNotPreserved)
        && global::Hyperfluid.Equality.Equal(BucketName, other.BucketName)
        && global::Hyperfluid.Equality.Equal(ConfigApplied, other.ConfigApplied)
        && global::Hyperfluid.Equality.Equal(CreatedAt, other.CreatedAt)
        && global::Hyperfluid.Equality.Equal(Deleting, other.Deleting)
        && global::Hyperfluid.Equality.Equal(Endpoint, other.Endpoint)
        && global::Hyperfluid.Equality.Equal(FreezeWrites, other.FreezeWrites)
        && global::Hyperfluid.Equality.Equal(HarborName, other.HarborName)
        && global::Hyperfluid.Equality.Equal(Name, other.Name)
        && global::Hyperfluid.Equality.Equal(ObjectCount, other.ObjectCount)
        && global::Hyperfluid.Equality.Equal(QuotaGb, other.QuotaGb)
        && global::Hyperfluid.Equality.Equal(QuotaIsDefault, other.QuotaIsDefault)
        && global::Hyperfluid.Equality.Equal(ReadOnly, other.ReadOnly)
        && global::Hyperfluid.Equality.Equal(ReadOnlyReason, other.ReadOnlyReason)
        && global::Hyperfluid.Equality.Equal(ReadOnlyReasonCode, other.ReadOnlyReasonCode)
        && global::Hyperfluid.Equality.Equal(Ready, other.Ready)
        && global::Hyperfluid.Equality.Equal(ReadyReason, other.ReadyReason)
        && global::Hyperfluid.Equality.Equal(Region, other.Region)
        && global::Hyperfluid.Equality.Equal(S3GatewayEnabled, other.S3GatewayEnabled)
        && global::Hyperfluid.Equality.Equal(SizeBytes, other.SizeBytes)
        && global::Hyperfluid.Equality.Equal(Source, other.Source)
        && global::Hyperfluid.Equality.Equal(StatusMessage, other.StatusMessage)
        && global::Hyperfluid.Equality.Equal(Tags, other.Tags)
        && global::Hyperfluid.Equality.Equal(ZoneId, other.ZoneId)
        && global::Hyperfluid.Equality.Equal(ZoneName, other.ZoneName)
        && global::Hyperfluid.Equality.Equal(ZoneTier, other.ZoneTier)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(BackupLockMetadataNotPreserved));
        hash.Add(global::Hyperfluid.Equality.Hash(BucketName));
        hash.Add(global::Hyperfluid.Equality.Hash(ConfigApplied));
        hash.Add(global::Hyperfluid.Equality.Hash(CreatedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(Deleting));
        hash.Add(global::Hyperfluid.Equality.Hash(Endpoint));
        hash.Add(global::Hyperfluid.Equality.Hash(FreezeWrites));
        hash.Add(global::Hyperfluid.Equality.Hash(HarborName));
        hash.Add(global::Hyperfluid.Equality.Hash(Name));
        hash.Add(global::Hyperfluid.Equality.Hash(ObjectCount));
        hash.Add(global::Hyperfluid.Equality.Hash(QuotaGb));
        hash.Add(global::Hyperfluid.Equality.Hash(QuotaIsDefault));
        hash.Add(global::Hyperfluid.Equality.Hash(ReadOnly));
        hash.Add(global::Hyperfluid.Equality.Hash(ReadOnlyReason));
        hash.Add(global::Hyperfluid.Equality.Hash(ReadOnlyReasonCode));
        hash.Add(global::Hyperfluid.Equality.Hash(Ready));
        hash.Add(global::Hyperfluid.Equality.Hash(ReadyReason));
        hash.Add(global::Hyperfluid.Equality.Hash(Region));
        hash.Add(global::Hyperfluid.Equality.Hash(S3GatewayEnabled));
        hash.Add(global::Hyperfluid.Equality.Hash(SizeBytes));
        hash.Add(global::Hyperfluid.Equality.Hash(Source));
        hash.Add(global::Hyperfluid.Equality.Hash(StatusMessage));
        hash.Add(global::Hyperfluid.Equality.Hash(Tags));
        hash.Add(global::Hyperfluid.Equality.Hash(ZoneId));
        hash.Add(global::Hyperfluid.Equality.Hash(ZoneName));
        hash.Add(global::Hyperfluid.Equality.Hash(ZoneTier));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

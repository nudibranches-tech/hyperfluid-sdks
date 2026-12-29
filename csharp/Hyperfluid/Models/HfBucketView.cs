// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>HFBucketView</c> object.</summary>
public sealed partial record HfBucketView
{
    /// <summary>
    /// RFC 3339 timestamp of when the bucket was created.
    /// </summary>
    [JsonPropertyName("created_at")]
    public string? CreatedAt { get; init; }

    /// <summary>
    /// True once the bucket is being deleted and is not gone yet: whatever <c>ready</c> says, the bucket
    /// is on its way out.
    /// </summary>
    [JsonPropertyName("deleting")]
    public bool? Deleting { get; init; }

    /// <summary>The <c>harbor_name</c> property.</summary>
    [JsonPropertyName("harbor_name")]
    public required string HarborName { get; init; }

    /// <summary>The <c>name</c> property.</summary>
    [JsonPropertyName("name")]
    public required string Name { get; init; }

    /// <summary>The <c>namespace</c> property.</summary>
    [JsonPropertyName("namespace")]
    public required string Namespace { get; init; }

    /// <summary>
    /// Object count from the same reading. Absent likewise.
    /// </summary>
    [JsonPropertyName("object_count")]
    public long? ObjectCount { get; init; }

    /// <summary>
    /// The quota applied to the bucket, in GB: its own, otherwise its storage
    /// zone's default, capped by the organization's grant on that zone. Absent
    /// when there is none, or when the zone's default could not be read.
    /// </summary>
    [JsonPropertyName("quota_gb")]
    public int? QuotaGb { get; init; }

    /// <summary>
    /// True when the bucket's grant on its backend is gone: the bucket is kept and readable,
    /// but writes are refused and nothing new is created on it.
    /// </summary>
    [JsonPropertyName("read_only")]
    public bool? ReadOnly { get; init; }

    /// <summary>
    /// Why the bucket is read-only, in the platform's words. For a message shown to users, use
    /// <c>read_only_reason_code</c> instead.
    /// </summary>
    [JsonPropertyName("read_only_reason")]
    public string? ReadOnlyReason { get; init; }

    /// <summary>
    /// The <c>GrantRevoked</c> condition's reason, a stable code for why the
    /// bucket is read-only: <c>NoGrant</c>, <c>HarborNotGranted</c>, <c>DuplicateGrant</c>,
    /// <c>BackendNotFound</c>, <c>PlatformBackend</c>, <c>SharedIsolationNotAccepted</c>
    /// (the platform's <c>GrantRefusal</c> reasons), or <c>GrantRevoked</c> when it
    /// gave none.
    /// </summary>
    [JsonPropertyName("read_only_reason_code")]
    public string? ReadOnlyReasonCode { get; init; }

    /// <summary>
    /// True when the platform has marked the bucket as Ready in <c>.status</c>.
    /// </summary>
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
    /// Bytes the bucket holds on its backend, unfinished multipart uploads
    /// and noncurrent versions included, as the platform's usage sweep last
    /// read it (every 15 minutes). Absent until the bucket has a reading less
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
    public BucketTagsView? Tags { get; init; }

    /// <summary>
    /// Storage zone the bucket lives in (<c>"default"</c> for the primary).
    /// </summary>
    [JsonPropertyName("zone_id")]
    public required string ZoneId { get; init; }

    /// <summary>
    /// The zone's display name, from the backend catalogue — present even
    /// while the zone is not granted (and so absent from the zone list).
    /// Absent when no backend serves the zone any more.
    /// </summary>
    [JsonPropertyName("zone_name")]
    public string? ZoneName { get; init; }

    /// <summary>
    /// The zone backend's free-form tier label (<c>spec.tier</c>), from the same
    /// catalogue; absent when it has none or no backend serves the zone.
    /// </summary>
    [JsonPropertyName("zone_tier")]
    public string? ZoneTier { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(HfBucketView? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(CreatedAt, other.CreatedAt)
        && global::Hyperfluid.Equality.Equal(Deleting, other.Deleting)
        && global::Hyperfluid.Equality.Equal(HarborName, other.HarborName)
        && global::Hyperfluid.Equality.Equal(Name, other.Name)
        && global::Hyperfluid.Equality.Equal(Namespace, other.Namespace)
        && global::Hyperfluid.Equality.Equal(ObjectCount, other.ObjectCount)
        && global::Hyperfluid.Equality.Equal(QuotaGb, other.QuotaGb)
        && global::Hyperfluid.Equality.Equal(ReadOnly, other.ReadOnly)
        && global::Hyperfluid.Equality.Equal(ReadOnlyReason, other.ReadOnlyReason)
        && global::Hyperfluid.Equality.Equal(ReadOnlyReasonCode, other.ReadOnlyReasonCode)
        && global::Hyperfluid.Equality.Equal(Ready, other.Ready)
        && global::Hyperfluid.Equality.Equal(ReadyReason, other.ReadyReason)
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
        hash.Add(global::Hyperfluid.Equality.Hash(CreatedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(Deleting));
        hash.Add(global::Hyperfluid.Equality.Hash(HarborName));
        hash.Add(global::Hyperfluid.Equality.Hash(Name));
        hash.Add(global::Hyperfluid.Equality.Hash(Namespace));
        hash.Add(global::Hyperfluid.Equality.Hash(ObjectCount));
        hash.Add(global::Hyperfluid.Equality.Hash(QuotaGb));
        hash.Add(global::Hyperfluid.Equality.Hash(ReadOnly));
        hash.Add(global::Hyperfluid.Equality.Hash(ReadOnlyReason));
        hash.Add(global::Hyperfluid.Equality.Hash(ReadOnlyReasonCode));
        hash.Add(global::Hyperfluid.Equality.Hash(Ready));
        hash.Add(global::Hyperfluid.Equality.Hash(ReadyReason));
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

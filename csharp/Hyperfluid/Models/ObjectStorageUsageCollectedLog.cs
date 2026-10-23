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
/// Audit payload for one usage sweep over one organization's buckets on one
/// backend. It names who read (the collector's principal), where (the
/// backend and its driver), how much (buckets read, and those whose read
/// failed) and when; never a bucket's content, key or credential.
/// </summary>
public sealed partial record ObjectStorageUsageCollectedLog
{
    /// <summary>
    /// The <c>ObjectStorageBackend</c> (the zone id) the buckets live on.
    /// </summary>
    [JsonPropertyName("backend")]
    public required string Backend { get; init; }

    /// <summary>
    /// Buckets whose read failed (nothing recorded for them this sweep).
    /// </summary>
    [JsonPropertyName("buckets_failed")]
    public required int BucketsFailed { get; init; }

    /// <summary>
    /// Buckets whose usage was read and recorded.
    /// </summary>
    [JsonPropertyName("buckets_read")]
    public required int BucketsRead { get; init; }

    /// <summary>
    /// <c>cephRgw</c> or <c>s3</c>.
    /// </summary>
    [JsonPropertyName("driver")]
    public required string Driver { get; init; }

    /// <summary>The <c>finished_at</c> property.</summary>
    [JsonPropertyName("finished_at")]
    public required DateTimeOffset FinishedAt { get; init; }

    /// <summary>
    /// Always [<c>OBJECT_STORAGE_USAGE_COLLECTOR_PRINCIPAL</c>].
    /// </summary>
    [JsonPropertyName("principal")]
    public required string Principal { get; init; }

    /// <summary>The <c>started_at</c> property.</summary>
    [JsonPropertyName("started_at")]
    public required DateTimeOffset StartedAt { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(ObjectStorageUsageCollectedLog? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Backend, other.Backend)
        && global::Hyperfluid.Equality.Equal(BucketsFailed, other.BucketsFailed)
        && global::Hyperfluid.Equality.Equal(BucketsRead, other.BucketsRead)
        && global::Hyperfluid.Equality.Equal(Driver, other.Driver)
        && global::Hyperfluid.Equality.Equal(FinishedAt, other.FinishedAt)
        && global::Hyperfluid.Equality.Equal(Principal, other.Principal)
        && global::Hyperfluid.Equality.Equal(StartedAt, other.StartedAt)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Backend));
        hash.Add(global::Hyperfluid.Equality.Hash(BucketsFailed));
        hash.Add(global::Hyperfluid.Equality.Hash(BucketsRead));
        hash.Add(global::Hyperfluid.Equality.Hash(Driver));
        hash.Add(global::Hyperfluid.Equality.Hash(FinishedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(Principal));
        hash.Add(global::Hyperfluid.Equality.Hash(StartedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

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
/// Audit payload for one bucket of one replication run: who read (the
/// Replication Manager's principal), which bucket, what reached the backup
/// target and when; never an object key, its content or a credential.
/// </summary>
public sealed partial record ObjectStorageReplicatedLog
{
    /// <summary>
    /// <c>&lt;namespace&gt;/&lt;HFBucket name&gt;</c>, or the audit lakehouse bucket's name.
    /// </summary>
    [JsonPropertyName("bucket")]
    public required string Bucket { get; init; }

    /// <summary>The <c>bytes_copied</c> property.</summary>
    [JsonPropertyName("bytes_copied")]
    public required long BytesCopied { get; init; }

    /// <summary>
    /// Every step ran without a failure before the run's deadline.
    /// </summary>
    [JsonPropertyName("complete")]
    public required bool Complete { get; init; }

    /// <summary>
    /// The copy holds every object written before this, when <c>complete</c>.
    /// </summary>
    [JsonPropertyName("consistent_as_of")]
    public DateTimeOffset? ConsistentAsOf { get; init; }

    /// <summary>The <c>delete_markers</c> property.</summary>
    [JsonPropertyName("delete_markers")]
    public required long DeleteMarkers { get; init; }

    /// <summary>
    /// A failure was a 403: something denies the principal this bucket.
    /// </summary>
    [JsonPropertyName("denied")]
    public required bool Denied { get; init; }

    /// <summary>The <c>failures</c> property.</summary>
    [JsonPropertyName("failures")]
    public required long Failures { get; init; }

    /// <summary>The <c>finished_at</c> property.</summary>
    [JsonPropertyName("finished_at")]
    public required DateTimeOffset FinishedAt { get; init; }

    /// <summary>The <c>objects_copied</c> property.</summary>
    [JsonPropertyName("objects_copied")]
    public required long ObjectsCopied { get; init; }

    /// <summary>
    /// Always [<c>OBJECT_REPLICATION_PRINCIPAL</c>].
    /// </summary>
    [JsonPropertyName("principal")]
    public required string Principal { get; init; }

    /// <summary>
    /// The run's Job name.
    /// </summary>
    [JsonPropertyName("run")]
    public required string Run { get; init; }

    /// <summary>The <c>started_at</c> property.</summary>
    [JsonPropertyName("started_at")]
    public required DateTimeOffset StartedAt { get; init; }

    /// <summary>The <c>zone</c> property.</summary>
    [JsonPropertyName("zone")]
    public string? Zone { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(ObjectStorageReplicatedLog? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Bucket, other.Bucket)
        && global::Hyperfluid.Equality.Equal(BytesCopied, other.BytesCopied)
        && global::Hyperfluid.Equality.Equal(Complete, other.Complete)
        && global::Hyperfluid.Equality.Equal(ConsistentAsOf, other.ConsistentAsOf)
        && global::Hyperfluid.Equality.Equal(DeleteMarkers, other.DeleteMarkers)
        && global::Hyperfluid.Equality.Equal(Denied, other.Denied)
        && global::Hyperfluid.Equality.Equal(Failures, other.Failures)
        && global::Hyperfluid.Equality.Equal(FinishedAt, other.FinishedAt)
        && global::Hyperfluid.Equality.Equal(ObjectsCopied, other.ObjectsCopied)
        && global::Hyperfluid.Equality.Equal(Principal, other.Principal)
        && global::Hyperfluid.Equality.Equal(Run, other.Run)
        && global::Hyperfluid.Equality.Equal(StartedAt, other.StartedAt)
        && global::Hyperfluid.Equality.Equal(Zone, other.Zone)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Bucket));
        hash.Add(global::Hyperfluid.Equality.Hash(BytesCopied));
        hash.Add(global::Hyperfluid.Equality.Hash(Complete));
        hash.Add(global::Hyperfluid.Equality.Hash(ConsistentAsOf));
        hash.Add(global::Hyperfluid.Equality.Hash(DeleteMarkers));
        hash.Add(global::Hyperfluid.Equality.Hash(Denied));
        hash.Add(global::Hyperfluid.Equality.Hash(Failures));
        hash.Add(global::Hyperfluid.Equality.Hash(FinishedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(ObjectsCopied));
        hash.Add(global::Hyperfluid.Equality.Hash(Principal));
        hash.Add(global::Hyperfluid.Equality.Hash(Run));
        hash.Add(global::Hyperfluid.Equality.Hash(StartedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(Zone));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

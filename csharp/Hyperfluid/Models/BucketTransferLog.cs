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
/// A copy or a move of selected objects. It counts them, and never lists their keys.
/// </summary>
public sealed partial record BucketTransferLog
{
    /// <summary>
    /// The principal behind the operation as <c>&lt;kind&gt;:&lt;console id&gt;</c>, as
    /// <c>ArchiveTransferLog.actor</c>.
    /// </summary>
    [JsonPropertyName("actor")]
    public required string Actor { get; init; }

    /// <summary>
    /// The bucket the objects are read from.
    /// </summary>
    [JsonPropertyName("bucket_name")]
    public required string BucketName { get; init; }

    /// <summary>The <c>destination_bucket_name</c> property.</summary>
    [JsonPropertyName("destination_bucket_name")]
    public required string DestinationBucketName { get; init; }

    /// <summary>
    /// The folder they are written under; <c>""</c> for the root of the bucket.
    /// </summary>
    [JsonPropertyName("destination_prefix")]
    public required string DestinationPrefix { get; init; }

    /// <summary>
    /// The objects and folders the principal selected.
    /// </summary>
    [JsonPropertyName("entry_count")]
    public required long EntryCount { get; init; }

    /// <summary>
    /// Why it failed, or what a completed one left undone.
    /// </summary>
    [JsonPropertyName("error_code")]
    public string? ErrorCode { get; init; }

    /// <summary>The <c>harbor_id</c> property.</summary>
    [JsonPropertyName("harbor_id")]
    public required Guid HarborId { get; init; }

    /// <summary>
    /// The counts below are set once the operation ended.
    /// </summary>
    [JsonPropertyName("objects_copied")]
    public long? ObjectsCopied { get; init; }

    /// <summary>The <c>objects_skipped</c> property.</summary>
    [JsonPropertyName("objects_skipped")]
    public long? ObjectsSkipped { get; init; }

    /// <summary>
    /// The objects a copy or a move wrote without the storage confirming it. Their
    /// originals were kept, and they count in none of the above.
    /// </summary>
    [JsonPropertyName("objects_unconfirmed")]
    public long? ObjectsUnconfirmed { get; init; }

    /// <summary>
    /// <c>fail</c>, <c>skip</c> or <c>overwrite</c>.
    /// </summary>
    [JsonPropertyName("on_conflict")]
    public required string OnConflict { get; init; }

    /// <summary>The <c>operation_id</c> property.</summary>
    [JsonPropertyName("operation_id")]
    public required Guid OperationId { get; init; }

    /// <summary>The <c>organization_id</c> property.</summary>
    [JsonPropertyName("organization_id")]
    public required Guid OrganizationId { get; init; }

    /// <summary>The <c>result</c> property.</summary>
    [JsonPropertyName("result")]
    public required BucketTransferResult Result { get; init; }

    /// <summary>The <c>sources_deleted</c> property.</summary>
    [JsonPropertyName("sources_deleted")]
    public long? SourcesDeleted { get; init; }

    /// <summary>The <c>sources_kept</c> property.</summary>
    [JsonPropertyName("sources_kept")]
    public long? SourcesKept { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(BucketTransferLog? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Actor, other.Actor)
        && global::Hyperfluid.Equality.Equal(BucketName, other.BucketName)
        && global::Hyperfluid.Equality.Equal(DestinationBucketName, other.DestinationBucketName)
        && global::Hyperfluid.Equality.Equal(DestinationPrefix, other.DestinationPrefix)
        && global::Hyperfluid.Equality.Equal(EntryCount, other.EntryCount)
        && global::Hyperfluid.Equality.Equal(ErrorCode, other.ErrorCode)
        && global::Hyperfluid.Equality.Equal(HarborId, other.HarborId)
        && global::Hyperfluid.Equality.Equal(ObjectsCopied, other.ObjectsCopied)
        && global::Hyperfluid.Equality.Equal(ObjectsSkipped, other.ObjectsSkipped)
        && global::Hyperfluid.Equality.Equal(ObjectsUnconfirmed, other.ObjectsUnconfirmed)
        && global::Hyperfluid.Equality.Equal(OnConflict, other.OnConflict)
        && global::Hyperfluid.Equality.Equal(OperationId, other.OperationId)
        && global::Hyperfluid.Equality.Equal(OrganizationId, other.OrganizationId)
        && global::Hyperfluid.Equality.Equal(Result, other.Result)
        && global::Hyperfluid.Equality.Equal(SourcesDeleted, other.SourcesDeleted)
        && global::Hyperfluid.Equality.Equal(SourcesKept, other.SourcesKept)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Actor));
        hash.Add(global::Hyperfluid.Equality.Hash(BucketName));
        hash.Add(global::Hyperfluid.Equality.Hash(DestinationBucketName));
        hash.Add(global::Hyperfluid.Equality.Hash(DestinationPrefix));
        hash.Add(global::Hyperfluid.Equality.Hash(EntryCount));
        hash.Add(global::Hyperfluid.Equality.Hash(ErrorCode));
        hash.Add(global::Hyperfluid.Equality.Hash(HarborId));
        hash.Add(global::Hyperfluid.Equality.Hash(ObjectsCopied));
        hash.Add(global::Hyperfluid.Equality.Hash(ObjectsSkipped));
        hash.Add(global::Hyperfluid.Equality.Hash(ObjectsUnconfirmed));
        hash.Add(global::Hyperfluid.Equality.Hash(OnConflict));
        hash.Add(global::Hyperfluid.Equality.Hash(OperationId));
        hash.Add(global::Hyperfluid.Equality.Hash(OrganizationId));
        hash.Add(global::Hyperfluid.Equality.Hash(Result));
        hash.Add(global::Hyperfluid.Equality.Hash(SourcesDeleted));
        hash.Add(global::Hyperfluid.Equality.Hash(SourcesKept));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

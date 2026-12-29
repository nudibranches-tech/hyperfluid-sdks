// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>BucketArchiveOperation</c> object.</summary>
public sealed partial record BucketArchiveOperation
{
    /// <summary>
    /// The bucket the operation acts on: export source / import target.
    /// </summary>
    [JsonPropertyName("bucket_name")]
    public required string BucketName { get; init; }

    /// <summary>
    /// The source bytes the running attempt has read.
    /// </summary>
    [JsonPropertyName("bytes_done")]
    public required long BytesDone { get; init; }

    /// <summary>
    /// The source bytes the running attempt will read, once its listing is done.
    /// </summary>
    [JsonPropertyName("bytes_total")]
    public long? BytesTotal { get; init; }

    /// <summary>The <c>completed_at</c> property.</summary>
    [JsonPropertyName("completed_at")]
    public DateTimeOffset? CompletedAt { get; init; }

    /// <summary>The <c>created_at</c> property.</summary>
    [JsonPropertyName("created_at")]
    public required DateTimeOffset CreatedAt { get; init; }

    /// <summary>The <c>deduping_strategy</c> property.</summary>
    [JsonPropertyName("deduping_strategy")]
    public DedupingStrategy? DedupingStrategy { get; init; }

    /// <summary>
    /// The staging bucket holding the archive object: export destination / import source.
    /// For a copy or a move, the bucket the objects are written into.
    /// </summary>
    [JsonPropertyName("destination_bucket_name")]
    public required string DestinationBucketName { get; init; }

    /// <summary>
    /// Whether the archive object lives in the environment's transit bucket.
    /// </summary>
    [JsonPropertyName("destination_is_transit")]
    public required bool DestinationIsTransit { get; init; }

    /// <summary>
    /// Stable machine-readable failure code, for clients to translate. On a
    /// <c>completed</c> export it is a warning about the archive, which can be
    /// downloaded: files were deleted meanwhile and are not in it, or it is
    /// too large to be imported back. On a <c>completed</c> move, originals were
    /// not deleted; on a <c>completed</c> copy or move, selected objects were
    /// deleted before they were copied.
    /// </summary>
    [JsonPropertyName("error_code")]
    public string? ErrorCode { get; init; }

    /// <summary>The <c>error_message</c> property.</summary>
    [JsonPropertyName("error_message")]
    public string? ErrorMessage { get; init; }

    /// <summary>
    /// When a transit export's download window closes.
    /// </summary>
    [JsonPropertyName("expires_at")]
    public DateTimeOffset? ExpiresAt { get; init; }

    /// <summary>
    /// The name of the archive file; <c>copy</c> or <c>move</c> for a copy or a move,
    /// which has none
    /// </summary>
    [JsonPropertyName("file_name")]
    public required string FileName { get; init; }

    /// <summary>
    /// The path of the archive file
    /// </summary>
    [JsonPropertyName("file_path")]
    public string? FilePath { get; init; }

    /// <summary>
    /// The size of the archive file
    /// </summary>
    [JsonPropertyName("file_size")]
    public long? FileSize { get; init; }

    /// <summary>The <c>file_type</c> property.</summary>
    [JsonPropertyName("file_type")]
    public required ArchiveFileType FileType { get; init; }

    /// <summary>
    /// The Harbor owning both the operated bucket and the staging bucket.
    /// </summary>
    [JsonPropertyName("harbor_id")]
    public required Guid HarborId { get; init; }

    /// <summary>The <c>id</c> property.</summary>
    [JsonPropertyName("id")]
    public required Guid Id { get; init; }

    /// <summary>
    /// The objects the running attempt has written.
    /// </summary>
    [JsonPropertyName("objects_done")]
    public required long ObjectsDone { get; init; }

    /// <summary>
    /// The objects the running attempt will write, once its listing is done.
    /// </summary>
    [JsonPropertyName("objects_total")]
    public long? ObjectsTotal { get; init; }

    /// <summary>The <c>operation_type</c> property.</summary>
    [JsonPropertyName("operation_type")]
    public required ArchiveOperationType OperationType { get; init; }

    /// <summary>The <c>organization_id</c> property.</summary>
    [JsonPropertyName("organization_id")]
    public required Guid OrganizationId { get; init; }

    /// <summary>
    /// If the operation is an import, the prefix to add to all files when extracting the archive
    /// If the operation is an export, the prefix to filter which files to include in the export (only files matching this prefix will be exported)
    /// </summary>
    [JsonPropertyName("prefix")]
    public string? Prefix { get; init; }

    /// <summary>The <c>selection</c> property.</summary>
    [JsonPropertyName("selection")]
    public ArchiveSelection? Selection { get; init; }

    /// <summary>The <c>status</c> property.</summary>
    [JsonPropertyName("status")]
    public required ArchiveOperationStatus Status { get; init; }

    /// <summary>
    /// Whether to strip the prefix from file paths when creating the archive (export only)
    /// </summary>
    [JsonPropertyName("strip_prefix")]
    public required bool StripPrefix { get; init; }

    /// <summary>The <c>transfer</c> property.</summary>
    [JsonPropertyName("transfer")]
    public BucketTransfer? Transfer { get; init; }

    /// <summary>The <c>updated_at</c> property.</summary>
    [JsonPropertyName("updated_at")]
    public required DateTimeOffset UpdatedAt { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(BucketArchiveOperation? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(BucketName, other.BucketName)
        && global::Hyperfluid.Equality.Equal(BytesDone, other.BytesDone)
        && global::Hyperfluid.Equality.Equal(BytesTotal, other.BytesTotal)
        && global::Hyperfluid.Equality.Equal(CompletedAt, other.CompletedAt)
        && global::Hyperfluid.Equality.Equal(CreatedAt, other.CreatedAt)
        && global::Hyperfluid.Equality.Equal(DedupingStrategy, other.DedupingStrategy)
        && global::Hyperfluid.Equality.Equal(DestinationBucketName, other.DestinationBucketName)
        && global::Hyperfluid.Equality.Equal(DestinationIsTransit, other.DestinationIsTransit)
        && global::Hyperfluid.Equality.Equal(ErrorCode, other.ErrorCode)
        && global::Hyperfluid.Equality.Equal(ErrorMessage, other.ErrorMessage)
        && global::Hyperfluid.Equality.Equal(ExpiresAt, other.ExpiresAt)
        && global::Hyperfluid.Equality.Equal(FileName, other.FileName)
        && global::Hyperfluid.Equality.Equal(FilePath, other.FilePath)
        && global::Hyperfluid.Equality.Equal(FileSize, other.FileSize)
        && global::Hyperfluid.Equality.Equal(FileType, other.FileType)
        && global::Hyperfluid.Equality.Equal(HarborId, other.HarborId)
        && global::Hyperfluid.Equality.Equal(Id, other.Id)
        && global::Hyperfluid.Equality.Equal(ObjectsDone, other.ObjectsDone)
        && global::Hyperfluid.Equality.Equal(ObjectsTotal, other.ObjectsTotal)
        && global::Hyperfluid.Equality.Equal(OperationType, other.OperationType)
        && global::Hyperfluid.Equality.Equal(OrganizationId, other.OrganizationId)
        && global::Hyperfluid.Equality.Equal(Prefix, other.Prefix)
        && global::Hyperfluid.Equality.Equal(Selection, other.Selection)
        && global::Hyperfluid.Equality.Equal(Status, other.Status)
        && global::Hyperfluid.Equality.Equal(StripPrefix, other.StripPrefix)
        && global::Hyperfluid.Equality.Equal(Transfer, other.Transfer)
        && global::Hyperfluid.Equality.Equal(UpdatedAt, other.UpdatedAt)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(BucketName));
        hash.Add(global::Hyperfluid.Equality.Hash(BytesDone));
        hash.Add(global::Hyperfluid.Equality.Hash(BytesTotal));
        hash.Add(global::Hyperfluid.Equality.Hash(CompletedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(CreatedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(DedupingStrategy));
        hash.Add(global::Hyperfluid.Equality.Hash(DestinationBucketName));
        hash.Add(global::Hyperfluid.Equality.Hash(DestinationIsTransit));
        hash.Add(global::Hyperfluid.Equality.Hash(ErrorCode));
        hash.Add(global::Hyperfluid.Equality.Hash(ErrorMessage));
        hash.Add(global::Hyperfluid.Equality.Hash(ExpiresAt));
        hash.Add(global::Hyperfluid.Equality.Hash(FileName));
        hash.Add(global::Hyperfluid.Equality.Hash(FilePath));
        hash.Add(global::Hyperfluid.Equality.Hash(FileSize));
        hash.Add(global::Hyperfluid.Equality.Hash(FileType));
        hash.Add(global::Hyperfluid.Equality.Hash(HarborId));
        hash.Add(global::Hyperfluid.Equality.Hash(Id));
        hash.Add(global::Hyperfluid.Equality.Hash(ObjectsDone));
        hash.Add(global::Hyperfluid.Equality.Hash(ObjectsTotal));
        hash.Add(global::Hyperfluid.Equality.Hash(OperationType));
        hash.Add(global::Hyperfluid.Equality.Hash(OrganizationId));
        hash.Add(global::Hyperfluid.Equality.Hash(Prefix));
        hash.Add(global::Hyperfluid.Equality.Hash(Selection));
        hash.Add(global::Hyperfluid.Equality.Hash(Status));
        hash.Add(global::Hyperfluid.Equality.Hash(StripPrefix));
        hash.Add(global::Hyperfluid.Equality.Hash(Transfer));
        hash.Add(global::Hyperfluid.Equality.Hash(UpdatedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>ArchiveImportRequest</c> object.</summary>
public sealed partial record ArchiveImportRequest
{
    /// <summary>The <c>deduping_strategy</c> property.</summary>
    [JsonPropertyName("deduping_strategy")]
    public DedupingStrategy? DedupingStrategy { get; init; }

    /// <summary>
    /// Staging bucket the archive was uploaded to (from prepare); absent for a
    /// transit upload.
    /// </summary>
    [JsonPropertyName("destination_bucket_name")]
    public string? DestinationBucketName { get; init; }

    /// <summary>
    /// Full path to the uploaded archive (from the prepare response).
    /// </summary>
    [JsonPropertyName("file_path")]
    public required string FilePath { get; init; }

    /// <summary>
    /// Optional prefix files are extracted under in the target bucket.
    /// </summary>
    [JsonPropertyName("prefix")]
    public string? Prefix { get; init; }

    /// <summary>
    /// The transit upload reservation prepare returned; required for transit.
    /// </summary>
    [JsonPropertyName("upload_operation_id")]
    public Guid? UploadOperationId { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(ArchiveImportRequest? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(DedupingStrategy, other.DedupingStrategy)
        && global::Hyperfluid.Equality.Equal(DestinationBucketName, other.DestinationBucketName)
        && global::Hyperfluid.Equality.Equal(FilePath, other.FilePath)
        && global::Hyperfluid.Equality.Equal(Prefix, other.Prefix)
        && global::Hyperfluid.Equality.Equal(UploadOperationId, other.UploadOperationId)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(DedupingStrategy));
        hash.Add(global::Hyperfluid.Equality.Hash(DestinationBucketName));
        hash.Add(global::Hyperfluid.Equality.Hash(FilePath));
        hash.Add(global::Hyperfluid.Equality.Hash(Prefix));
        hash.Add(global::Hyperfluid.Equality.Hash(UploadOperationId));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

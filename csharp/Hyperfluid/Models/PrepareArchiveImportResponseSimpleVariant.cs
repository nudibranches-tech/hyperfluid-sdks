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
/// Simple single PUT upload for files below the multipart threshold.
/// </summary>
public sealed partial record PrepareArchiveImportResponseSimpleVariant
{
    /// <summary>
    /// The explicit staging bucket; absent for a transit upload.
    /// </summary>
    [JsonPropertyName("bucket")]
    public string? Bucket { get; init; }

    /// <summary>The <c>file_path</c> property.</summary>
    [JsonPropertyName("file_path")]
    public required string FilePath { get; init; }

    /// <summary>
    /// The transit upload reservation <c>archive-import</c> names.
    /// </summary>
    [JsonPropertyName("upload_operation_id")]
    public Guid? UploadOperationId { get; init; }

    /// <summary>The <c>upload_type</c> property.</summary>
    [JsonPropertyName("upload_type")]
    public string UploadType { get; init; } = "simple";

    /// <summary>The <c>upload_url</c> property.</summary>
    [JsonPropertyName("upload_url")]
    public required string UploadUrl { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(PrepareArchiveImportResponseSimpleVariant? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Bucket, other.Bucket)
        && global::Hyperfluid.Equality.Equal(FilePath, other.FilePath)
        && global::Hyperfluid.Equality.Equal(UploadOperationId, other.UploadOperationId)
        && global::Hyperfluid.Equality.Equal(UploadType, other.UploadType)
        && global::Hyperfluid.Equality.Equal(UploadUrl, other.UploadUrl)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Bucket));
        hash.Add(global::Hyperfluid.Equality.Hash(FilePath));
        hash.Add(global::Hyperfluid.Equality.Hash(UploadOperationId));
        hash.Add(global::Hyperfluid.Equality.Hash(UploadType));
        hash.Add(global::Hyperfluid.Equality.Hash(UploadUrl));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

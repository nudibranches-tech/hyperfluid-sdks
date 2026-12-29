// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>PrepareArchiveImportRequest</c> object.</summary>
public sealed partial record PrepareArchiveImportRequest
{
    /// <summary>
    /// Staging bucket the archive object is uploaded to (same Harbor). Absent:
    /// the environment's transit space.
    /// </summary>
    [JsonPropertyName("destination_bucket_name")]
    public string? DestinationBucketName { get; init; }

    /// <summary>
    /// The name of the archive file.
    /// </summary>
    [JsonPropertyName("destination_file_name")]
    public required string DestinationFileName { get; init; }

    /// <summary>
    /// Optional path prefix within the staging bucket. Refused with transit.
    /// </summary>
    [JsonPropertyName("destination_file_path")]
    public string? DestinationFilePath { get; init; }

    /// <summary>
    /// The size of the file in bytes — determines the upload strategy.
    /// </summary>
    [JsonPropertyName("file_size")]
    public required long FileSize { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(PrepareArchiveImportRequest? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(DestinationBucketName, other.DestinationBucketName)
        && global::Hyperfluid.Equality.Equal(DestinationFileName, other.DestinationFileName)
        && global::Hyperfluid.Equality.Equal(DestinationFilePath, other.DestinationFilePath)
        && global::Hyperfluid.Equality.Equal(FileSize, other.FileSize)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(DestinationBucketName));
        hash.Add(global::Hyperfluid.Equality.Hash(DestinationFileName));
        hash.Add(global::Hyperfluid.Equality.Hash(DestinationFilePath));
        hash.Add(global::Hyperfluid.Equality.Hash(FileSize));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

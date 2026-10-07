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
/// Information about a completed part, used when finalizing multipart upload
/// </summary>
public sealed partial record CompletedPartInfo
{
    /// <summary>
    /// ETag returned by S3 after uploading the part
    /// </summary>
    [JsonPropertyName("e_tag")]
    public required string ETag { get; init; }

    /// <summary>
    /// Part number (1-indexed as per S3 API)
    /// </summary>
    [JsonPropertyName("part_number")]
    public required int PartNumber { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(CompletedPartInfo? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(ETag, other.ETag)
        && global::Hyperfluid.Equality.Equal(PartNumber, other.PartNumber)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(ETag));
        hash.Add(global::Hyperfluid.Equality.Hash(PartNumber));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

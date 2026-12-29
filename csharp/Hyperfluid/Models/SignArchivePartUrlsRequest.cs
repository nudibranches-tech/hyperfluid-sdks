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
/// Parts of the caller's open multipart transit upload to sign again.
/// </summary>
public sealed partial record SignArchivePartUrlsRequest
{
    /// <summary>
    /// At most 100, each one a part prepare named.
    /// </summary>
    [JsonPropertyName("part_numbers")]
    public required IReadOnlyList<int> PartNumbers { get; init; }

    /// <summary>
    /// The multipart upload prepare started.
    /// </summary>
    [JsonPropertyName("upload_id")]
    public required string UploadId { get; init; }

    /// <summary>
    /// The reservation prepare returned.
    /// </summary>
    [JsonPropertyName("upload_operation_id")]
    public required Guid UploadOperationId { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(SignArchivePartUrlsRequest? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(PartNumbers, other.PartNumbers)
        && global::Hyperfluid.Equality.Equal(UploadId, other.UploadId)
        && global::Hyperfluid.Equality.Equal(UploadOperationId, other.UploadOperationId)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(PartNumbers));
        hash.Add(global::Hyperfluid.Equality.Hash(UploadId));
        hash.Add(global::Hyperfluid.Equality.Hash(UploadOperationId));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

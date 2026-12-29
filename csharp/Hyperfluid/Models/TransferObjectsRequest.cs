// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>TransferObjectsRequest</c> object.</summary>
public sealed partial record TransferObjectsRequest
{
    /// <summary>
    /// A bucket of the same environment and storage zone; may be the same
    /// bucket.
    /// </summary>
    [JsonPropertyName("destination_bucket_name")]
    public required string DestinationBucketName { get; init; }

    /// <summary>
    /// The folder the objects are written under: empty (the bucket's root) or
    /// ending in <c>/</c>.
    /// </summary>
    [JsonPropertyName("destination_prefix")]
    public string? DestinationPrefix { get; init; }

    /// <summary>The <c>on_conflict</c> property.</summary>
    [JsonPropertyName("on_conflict")]
    public TransferConflict? OnConflict { get; init; }

    /// <summary>The <c>operation</c> property.</summary>
    [JsonPropertyName("operation")]
    public required TransferOperation Operation { get; init; }

    /// <summary>The <c>selection</c> property.</summary>
    [JsonPropertyName("selection")]
    public required ArchiveSelection Selection { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(TransferObjectsRequest? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(DestinationBucketName, other.DestinationBucketName)
        && global::Hyperfluid.Equality.Equal(DestinationPrefix, other.DestinationPrefix)
        && global::Hyperfluid.Equality.Equal(OnConflict, other.OnConflict)
        && global::Hyperfluid.Equality.Equal(Operation, other.Operation)
        && global::Hyperfluid.Equality.Equal(Selection, other.Selection)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(DestinationBucketName));
        hash.Add(global::Hyperfluid.Equality.Hash(DestinationPrefix));
        hash.Add(global::Hyperfluid.Equality.Hash(OnConflict));
        hash.Add(global::Hyperfluid.Equality.Hash(Operation));
        hash.Add(global::Hyperfluid.Equality.Hash(Selection));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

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
/// The part of an operation only a copy or a move has.
/// </summary>
public sealed partial record BucketTransfer
{
    /// <summary>
    /// The folder of the destination bucket the objects are written under:
    /// <c>""</c> or a value ending in <c>/</c>.
    /// </summary>
    [JsonPropertyName("destination_prefix")]
    public required string DestinationPrefix { get; init; }

    /// <summary>
    /// The verified copies that exist at the destination, once the operation
    /// ended, failed or not.
    /// </summary>
    [JsonPropertyName("objects_copied")]
    public required long ObjectsCopied { get; init; }

    /// <summary>
    /// The objects left alone because one exists at the destination.
    /// </summary>
    [JsonPropertyName("objects_skipped")]
    public required long ObjectsSkipped { get; init; }

    /// <summary>
    /// The objects a copy or a move wrote without the storage ever confirming it: their
    /// copies may disappear, and count in no other field. The originals were
    /// kept, and are to be copied or moved again.
    /// </summary>
    [JsonPropertyName("objects_unconfirmed")]
    public required long ObjectsUnconfirmed { get; init; }

    /// <summary>The <c>on_conflict</c> property.</summary>
    [JsonPropertyName("on_conflict")]
    public required TransferConflict OnConflict { get; init; }

    /// <summary>
    /// The originals a move deleted.
    /// </summary>
    [JsonPropertyName("sources_deleted")]
    public required long SourcesDeleted { get; init; }

    /// <summary>
    /// The originals a move could not delete, or kept because they or their
    /// copy changed since. Their copies were verified, and count in
    /// <c>objects_copied</c>.
    /// </summary>
    [JsonPropertyName("sources_kept")]
    public required long SourcesKept { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(BucketTransfer? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(DestinationPrefix, other.DestinationPrefix)
        && global::Hyperfluid.Equality.Equal(ObjectsCopied, other.ObjectsCopied)
        && global::Hyperfluid.Equality.Equal(ObjectsSkipped, other.ObjectsSkipped)
        && global::Hyperfluid.Equality.Equal(ObjectsUnconfirmed, other.ObjectsUnconfirmed)
        && global::Hyperfluid.Equality.Equal(OnConflict, other.OnConflict)
        && global::Hyperfluid.Equality.Equal(SourcesDeleted, other.SourcesDeleted)
        && global::Hyperfluid.Equality.Equal(SourcesKept, other.SourcesKept)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(DestinationPrefix));
        hash.Add(global::Hyperfluid.Equality.Hash(ObjectsCopied));
        hash.Add(global::Hyperfluid.Equality.Hash(ObjectsSkipped));
        hash.Add(global::Hyperfluid.Equality.Hash(ObjectsUnconfirmed));
        hash.Add(global::Hyperfluid.Equality.Hash(OnConflict));
        hash.Add(global::Hyperfluid.Equality.Hash(SourcesDeleted));
        hash.Add(global::Hyperfluid.Equality.Hash(SourcesKept));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

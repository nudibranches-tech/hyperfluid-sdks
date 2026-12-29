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
/// An archive transfer of a bucket. It never carries an object key.
/// </summary>
public sealed partial record ArchiveTransferLog
{
    /// <summary>The <c>action</c> property.</summary>
    [JsonPropertyName("action")]
    public required ArchiveTransferAction Action { get; init; }

    /// <summary>
    /// The principal behind the transfer as <c>&lt;kind&gt;:&lt;console id&gt;</c>
    /// (<c>user:&lt;uuid&gt;</c>, <c>service_account:&lt;uuid&gt;</c>), as <c>VolumeLifecycleLog.actor</c>.
    /// </summary>
    [JsonPropertyName("actor")]
    public required string Actor { get; init; }

    /// <summary>
    /// The bucket the transfer exports from or imports into.
    /// </summary>
    [JsonPropertyName("bucket_name")]
    public required string BucketName { get; init; }

    /// <summary>
    /// Whether the archive object lives in the environment's transit bucket.
    /// </summary>
    [JsonPropertyName("destination_is_transit")]
    public required bool DestinationIsTransit { get; init; }

    /// <summary>
    /// The number of entries the transfer names, when it names them (a
    /// selection); absent for a prefix or a whole bucket.
    /// </summary>
    [JsonPropertyName("entry_count")]
    public long? EntryCount { get; init; }

    /// <summary>The <c>harbor_id</c> property.</summary>
    [JsonPropertyName("harbor_id")]
    public required Guid HarborId { get; init; }

    /// <summary>The <c>operation_id</c> property.</summary>
    [JsonPropertyName("operation_id")]
    public required Guid OperationId { get; init; }

    /// <summary>The <c>organization_id</c> property.</summary>
    [JsonPropertyName("organization_id")]
    public required Guid OrganizationId { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(ArchiveTransferLog? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Action, other.Action)
        && global::Hyperfluid.Equality.Equal(Actor, other.Actor)
        && global::Hyperfluid.Equality.Equal(BucketName, other.BucketName)
        && global::Hyperfluid.Equality.Equal(DestinationIsTransit, other.DestinationIsTransit)
        && global::Hyperfluid.Equality.Equal(EntryCount, other.EntryCount)
        && global::Hyperfluid.Equality.Equal(HarborId, other.HarborId)
        && global::Hyperfluid.Equality.Equal(OperationId, other.OperationId)
        && global::Hyperfluid.Equality.Equal(OrganizationId, other.OrganizationId)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Action));
        hash.Add(global::Hyperfluid.Equality.Hash(Actor));
        hash.Add(global::Hyperfluid.Equality.Hash(BucketName));
        hash.Add(global::Hyperfluid.Equality.Hash(DestinationIsTransit));
        hash.Add(global::Hyperfluid.Equality.Hash(EntryCount));
        hash.Add(global::Hyperfluid.Equality.Hash(HarborId));
        hash.Add(global::Hyperfluid.Equality.Hash(OperationId));
        hash.Add(global::Hyperfluid.Equality.Hash(OrganizationId));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

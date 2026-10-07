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
/// Configuration for a FileRouter destination
/// Allows routing to different Data Docks with specific prefixes
/// </summary>
public sealed partial record DestinationConfig
{
    /// <summary>
    /// UUID of the bucket Data Container within the destination data dock
    /// </summary>
    [JsonPropertyName("bucket_id")]
    public required Guid BucketId { get; init; }

    /// <summary>
    /// UUID of the destination Data Dock (S3)
    /// </summary>
    [JsonPropertyName("data_dock_id")]
    public required Guid DataDockId { get; init; }

    /// <summary>
    /// Prefix path within the destination bucket (e.g., "invoices/processed/")
    /// </summary>
    [JsonPropertyName("prefix")]
    public required string Prefix { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(DestinationConfig? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(BucketId, other.BucketId)
        && global::Hyperfluid.Equality.Equal(DataDockId, other.DataDockId)
        && global::Hyperfluid.Equality.Equal(Prefix, other.Prefix)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(BucketId));
        hash.Add(global::Hyperfluid.Equality.Hash(DataDockId));
        hash.Add(global::Hyperfluid.Equality.Hash(Prefix));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

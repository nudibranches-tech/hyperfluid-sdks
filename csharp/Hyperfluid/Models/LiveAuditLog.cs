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
/// The live tail: raw, per-decision rows not yet compacted into the durable log.
/// </summary>
public sealed partial record LiveAuditLog
{
    /// <summary>
    /// The durable log's watermark; rows start one rollup overlap before it, so the newest few
    /// minutes of the durable log also appear here. <c>None</c> when no rollup has run yet, in which
    /// case the tail is bounded to the last hour instead.
    /// </summary>
    [JsonPropertyName("complete_as_of")]
    public DateTimeOffset? CompleteAsOf { get; init; }

    /// <summary>
    /// Newest first, capped by the request <c>limit</c>.
    /// </summary>
    [JsonPropertyName("data")]
    public required IReadOnlyList<ListAuditLogItem> Data { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(LiveAuditLog? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(CompleteAsOf, other.CompleteAsOf)
        && global::Hyperfluid.Equality.Equal(Data, other.Data)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(CompleteAsOf));
        hash.Add(global::Hyperfluid.Equality.Hash(Data));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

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
/// How far the durable audit log has been rolled up. Platform-wide, not per org: the rollup
/// advances one watermark for every tenant.
/// </summary>
public sealed partial record AuditLogFreshness
{
    /// <summary>
    /// <c>false</c> when this platform has no audit warehouse: every audit read is then empty because
    /// nothing is recorded, not because nothing happened.
    /// </summary>
    [JsonPropertyName("collection_enabled")]
    public required bool CollectionEnabled { get; init; }

    /// <summary>
    /// Every decision ingested up to this instant has been rolled up into the durable log;
    /// absent until the first rollup has run (or with no audit warehouse configured).
    /// </summary>
    [JsonPropertyName("complete_as_of")]
    public DateTimeOffset? CompleteAsOf { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(AuditLogFreshness? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(CollectionEnabled, other.CollectionEnabled)
        && global::Hyperfluid.Equality.Equal(CompleteAsOf, other.CompleteAsOf)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(CollectionEnabled));
        hash.Add(global::Hyperfluid.Equality.Hash(CompleteAsOf));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

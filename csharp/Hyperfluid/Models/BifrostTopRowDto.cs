// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>BifrostTopRowDto</c> object.</summary>
public sealed partial record BifrostTopRowDto
{
    /// <summary>
    /// The dimension's key. For <c>dimension=table</c>/<c>tier</c>, a blank/"unclassified"
    /// key means the underlying events had no captured <c>table</c> (raw-SQL paths
    /// — ADR-0022 non-goal, no SQL parser yet).
    /// </summary>
    [JsonPropertyName("key")]
    public required string Key { get; init; }

    /// <summary>The <c>queries</c> property.</summary>
    [JsonPropertyName("queries")]
    public required long Queries { get; init; }

    /// <summary>The <c>rows</c> property.</summary>
    [JsonPropertyName("rows")]
    public long? Rows { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(BifrostTopRowDto? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Key, other.Key)
        && global::Hyperfluid.Equality.Equal(Queries, other.Queries)
        && global::Hyperfluid.Equality.Equal(Rows, other.Rows)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Key));
        hash.Add(global::Hyperfluid.Equality.Hash(Queries));
        hash.Add(global::Hyperfluid.Equality.Hash(Rows));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

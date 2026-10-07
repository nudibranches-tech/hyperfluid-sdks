// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>TrinoSchema</c> object.</summary>
public sealed partial record TrinoSchema
{
    /// <summary>The <c>schema_name</c> property.</summary>
    [JsonPropertyName("schema_name")]
    public required string SchemaName { get; init; }

    /// <summary>The <c>tables</c> property.</summary>
    [JsonPropertyName("tables")]
    public required IReadOnlyList<HfTable> Tables { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(TrinoSchema? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(SchemaName, other.SchemaName)
        && global::Hyperfluid.Equality.Equal(Tables, other.Tables)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(SchemaName));
        hash.Add(global::Hyperfluid.Equality.Hash(Tables));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

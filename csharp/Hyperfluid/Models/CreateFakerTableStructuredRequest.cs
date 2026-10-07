// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>CreateFakerTableStructuredRequest</c> object.</summary>
public sealed partial record CreateFakerTableStructuredRequest
{
    /// <summary>The <c>fields</c> property.</summary>
    [JsonPropertyName("fields")]
    public required IReadOnlyList<FakerTableFields> Fields { get; init; }

    /// <summary>The <c>table_name</c> property.</summary>
    [JsonPropertyName("table_name")]
    public required string TableName { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(CreateFakerTableStructuredRequest? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Fields, other.Fields)
        && global::Hyperfluid.Equality.Equal(TableName, other.TableName)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Fields));
        hash.Add(global::Hyperfluid.Equality.Hash(TableName));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

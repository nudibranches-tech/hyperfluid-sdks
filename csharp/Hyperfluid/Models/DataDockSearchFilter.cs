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
/// A condition on one column that a result must meet, besides matching the
/// query. The column does not have to be one of <c>columns</c>.
/// </summary>
public sealed partial record DataDockSearchFilter
{
    /// <summary>
    /// Name of a column of the searched table.
    /// </summary>
    [JsonPropertyName("column")]
    public required string Column { get; init; }

    /// <summary>The <c>operator</c> property.</summary>
    [JsonPropertyName("operator")]
    public required DataDockSearchFilterOperator Operator { get; init; }

    /// <summary>The <c>value</c> property.</summary>
    [JsonPropertyName("value")]
    public required string Value { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(DataDockSearchFilter? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Column, other.Column)
        && global::Hyperfluid.Equality.Equal(Operator, other.Operator)
        && global::Hyperfluid.Equality.Equal(Value, other.Value)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Column));
        hash.Add(global::Hyperfluid.Equality.Hash(Operator));
        hash.Add(global::Hyperfluid.Equality.Hash(Value));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

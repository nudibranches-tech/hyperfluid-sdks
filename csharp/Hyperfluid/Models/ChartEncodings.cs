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
/// Maps result-set columns to visual channels. Which fields matter depends on
/// the chart type (<c>stat</c> reads <c>value</c>, <c>pie</c> reads <c>category</c>+<c>value</c>,
/// cartesian charts read <c>x</c>+<c>y</c>).
/// </summary>
public sealed partial record ChartEncodings
{
    /// <summary>
    /// Column holding the slice/category label (pie).
    /// </summary>
    [JsonPropertyName("category")]
    public string? Category { get; init; }

    /// <summary>
    /// Column holding the measure (pie, stat).
    /// </summary>
    [JsonPropertyName("value")]
    public string? Value { get; init; }

    /// <summary>
    /// Column for the x axis (cartesian charts).
    /// </summary>
    [JsonPropertyName("x")]
    public string? X { get; init; }

    /// <summary>
    /// Columns for the y series (cartesian charts, one line/bar per column).
    /// </summary>
    [JsonPropertyName("y")]
    public IReadOnlyList<string>? Y { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(ChartEncodings? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Category, other.Category)
        && global::Hyperfluid.Equality.Equal(Value, other.Value)
        && global::Hyperfluid.Equality.Equal(X, other.X)
        && global::Hyperfluid.Equality.Equal(Y, other.Y)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Category));
        hash.Add(global::Hyperfluid.Equality.Hash(Value));
        hash.Add(global::Hyperfluid.Equality.Hash(X));
        hash.Add(global::Hyperfluid.Equality.Hash(Y));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

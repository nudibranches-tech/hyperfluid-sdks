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
/// When a columns-mode scan raises the table's sensitivity.
/// </summary>
/// <remarks>
/// <c>PartialEq</c> only, like the <c>f64</c> it holds; the executor's step arguments
/// write their <c>Eq</c> by hand, which holds because [<c>validate_decide_questions</c>]
/// refuses a non-finite threshold.
/// </remarks>
public sealed partial record DecideSensitivity
{
    /// <summary>
    /// <c>public</c>, <c>internal</c>, <c>confidential</c> or <c>restricted</c>.
    /// </summary>
    [JsonPropertyName("level")]
    public required string Level { get; init; }

    /// <summary>
    /// Absent means 0.5.
    /// </summary>
    [JsonPropertyName("min_probability")]
    public double? MinProbability { get; init; }

    /// <summary>
    /// Id of a <c>noul</c> question; a column passes when its <c>yes</c> probability
    /// reaches <c>min_probability</c>.
    /// </summary>
    [JsonPropertyName("question")]
    public required string Question { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(DecideSensitivity? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Level, other.Level)
        && global::Hyperfluid.Equality.Equal(MinProbability, other.MinProbability)
        && global::Hyperfluid.Equality.Equal(Question, other.Question)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Level));
        hash.Add(global::Hyperfluid.Equality.Hash(MinProbability));
        hash.Add(global::Hyperfluid.Equality.Hash(Question));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

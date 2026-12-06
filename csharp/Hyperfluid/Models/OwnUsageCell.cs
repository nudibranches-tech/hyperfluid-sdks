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
/// The organization's own typical use of a model for one hour of the week.
/// </summary>
public sealed partial record OwnUsageCell
{
    /// <summary>
    /// Average tokens per week-hour over the window.
    /// </summary>
    [JsonPropertyName("average_tokens")]
    public required double AverageTokens { get; init; }

    /// <summary>The <c>hour</c> property.</summary>
    [JsonPropertyName("hour")]
    public required int Hour { get; init; }

    /// <summary>The <c>weekday</c> property.</summary>
    [JsonPropertyName("weekday")]
    public required int Weekday { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(OwnUsageCell? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(AverageTokens, other.AverageTokens)
        && global::Hyperfluid.Equality.Equal(Hour, other.Hour)
        && global::Hyperfluid.Equality.Equal(Weekday, other.Weekday)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(AverageTokens));
        hash.Add(global::Hyperfluid.Equality.Hash(Hour));
        hash.Add(global::Hyperfluid.Equality.Hash(Weekday));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

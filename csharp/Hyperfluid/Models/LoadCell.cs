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
/// Typical load of a model for one hour of the week, in platform local time.
/// </summary>
public sealed partial record LoadCell
{
    /// <summary>
    /// 90th percentile of the same ratio: how busy the busy days get.
    /// </summary>
    [JsonPropertyName("busy_load")]
    public required double BusyLoad { get; init; }

    /// <summary>
    /// 0..=23.
    /// </summary>
    [JsonPropertyName("hour")]
    public required int Hour { get; init; }

    /// <summary>
    /// Hourly samples behind the cell.
    /// </summary>
    [JsonPropertyName("samples")]
    public required int Samples { get; init; }

    /// <summary>
    /// Median of in-flight / capacity over the window, 0 = idle, 1 = full.
    /// </summary>
    [JsonPropertyName("typical_load")]
    public required double TypicalLoad { get; init; }

    /// <summary>
    /// 0 = Monday ... 6 = Sunday.
    /// </summary>
    [JsonPropertyName("weekday")]
    public required int Weekday { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(LoadCell? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(BusyLoad, other.BusyLoad)
        && global::Hyperfluid.Equality.Equal(Hour, other.Hour)
        && global::Hyperfluid.Equality.Equal(Samples, other.Samples)
        && global::Hyperfluid.Equality.Equal(TypicalLoad, other.TypicalLoad)
        && global::Hyperfluid.Equality.Equal(Weekday, other.Weekday)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(BusyLoad));
        hash.Add(global::Hyperfluid.Equality.Hash(Hour));
        hash.Add(global::Hyperfluid.Equality.Hash(Samples));
        hash.Add(global::Hyperfluid.Equality.Hash(TypicalLoad));
        hash.Add(global::Hyperfluid.Equality.Hash(Weekday));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

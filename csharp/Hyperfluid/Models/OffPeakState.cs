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
/// The off-peak calendar as the organization sees it right now.
/// </summary>
public sealed partial record OffPeakState
{
    /// <summary>
    /// Calls that start now are off-peak.
    /// </summary>
    [JsonPropertyName("active_now")]
    public required bool ActiveNow { get; init; }

    /// <summary>
    /// When the current off-peak window ends. Absent when not off-peak or when
    /// it lasts beyond the look-ahead.
    /// </summary>
    [JsonPropertyName("current_window_end")]
    public DateTimeOffset? CurrentWindowEnd { get; init; }

    /// <summary>
    /// The platform-wide discount on counted tokens, percent. A model can
    /// override it (see the availability answer).
    /// </summary>
    [JsonPropertyName("discount_percent")]
    public required int DiscountPercent { get; init; }

    /// <summary>
    /// A schedule exists and is switched on.
    /// </summary>
    [JsonPropertyName("enabled")]
    public required bool Enabled { get; init; }

    /// <summary>
    /// The next window to start after now.
    /// </summary>
    [JsonPropertyName("next_window_start")]
    public DateTimeOffset? NextWindowStart { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(OffPeakState? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(ActiveNow, other.ActiveNow)
        && global::Hyperfluid.Equality.Equal(CurrentWindowEnd, other.CurrentWindowEnd)
        && global::Hyperfluid.Equality.Equal(DiscountPercent, other.DiscountPercent)
        && global::Hyperfluid.Equality.Equal(Enabled, other.Enabled)
        && global::Hyperfluid.Equality.Equal(NextWindowStart, other.NextWindowStart)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(ActiveNow));
        hash.Add(global::Hyperfluid.Equality.Hash(CurrentWindowEnd));
        hash.Add(global::Hyperfluid.Equality.Hash(DiscountPercent));
        hash.Add(global::Hyperfluid.Equality.Hash(Enabled));
        hash.Add(global::Hyperfluid.Equality.Hash(NextWindowStart));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

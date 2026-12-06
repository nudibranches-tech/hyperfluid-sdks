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
/// <c>GET .../sapience/availability</c> answer.
/// </summary>
public sealed partial record Availability
{
    /// <summary>
    /// 7 x 24 cells at most; empty on <c>no_capacity_data</c>.
    /// </summary>
    [JsonPropertyName("load")]
    public required IReadOnlyList<LoadCell> Load { get; init; }

    /// <summary>The <c>model</c> property.</summary>
    [JsonPropertyName("model")]
    public required string Model { get; init; }

    /// <summary>
    /// The discount a call to this model earns off-peak, percent (the model's
    /// own, or the platform's). Zero when the model is switched off.
    /// </summary>
    [JsonPropertyName("off_peak_discount_percent")]
    public required int OffPeakDiscountPercent { get; init; }

    /// <summary>
    /// Off-peak windows of the next 7 days. Empty when the schedule is off.
    /// </summary>
    [JsonPropertyName("off_peak_windows")]
    public required IReadOnlyList<OffPeakWindow> OffPeakWindows { get; init; }

    /// <summary>The <c>own_usage</c> property.</summary>
    [JsonPropertyName("own_usage")]
    public required IReadOnlyList<OwnUsageCell> OwnUsage { get; init; }

    /// <summary>The <c>state</c> property.</summary>
    [JsonPropertyName("state")]
    public required AvailabilityState State { get; init; }

    /// <summary>The <c>time_zone</c> property.</summary>
    [JsonPropertyName("time_zone")]
    public required string TimeZone { get; init; }

    /// <summary>The <c>window_days</c> property.</summary>
    [JsonPropertyName("window_days")]
    public required long WindowDays { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(Availability? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Load, other.Load)
        && global::Hyperfluid.Equality.Equal(Model, other.Model)
        && global::Hyperfluid.Equality.Equal(OffPeakDiscountPercent, other.OffPeakDiscountPercent)
        && global::Hyperfluid.Equality.Equal(OffPeakWindows, other.OffPeakWindows)
        && global::Hyperfluid.Equality.Equal(OwnUsage, other.OwnUsage)
        && global::Hyperfluid.Equality.Equal(State, other.State)
        && global::Hyperfluid.Equality.Equal(TimeZone, other.TimeZone)
        && global::Hyperfluid.Equality.Equal(WindowDays, other.WindowDays)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Load));
        hash.Add(global::Hyperfluid.Equality.Hash(Model));
        hash.Add(global::Hyperfluid.Equality.Hash(OffPeakDiscountPercent));
        hash.Add(global::Hyperfluid.Equality.Hash(OffPeakWindows));
        hash.Add(global::Hyperfluid.Equality.Hash(OwnUsage));
        hash.Add(global::Hyperfluid.Equality.Hash(State));
        hash.Add(global::Hyperfluid.Equality.Hash(TimeZone));
        hash.Add(global::Hyperfluid.Equality.Hash(WindowDays));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

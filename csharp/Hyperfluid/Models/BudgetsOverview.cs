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
/// <c>GET .../sapience/budgets</c>.
/// </summary>
public sealed partial record BudgetsOverview
{
    /// <summary>
    /// The class the organization gets on a model whose policy does not list it.
    /// </summary>
    [JsonPropertyName("default_class")]
    public required string DefaultClass { get; init; }

    /// <summary>
    /// Month budgets are enforced (D7). Month limits are listed either way.
    /// </summary>
    [JsonPropertyName("enforce_monthly")]
    public required bool EnforceMonthly { get; init; }

    /// <summary>The <c>models</c> property.</summary>
    [JsonPropertyName("models")]
    public required IReadOnlyList<ModelServiceClass> Models { get; init; }

    /// <summary>
    /// First instant of the next calendar month.
    /// </summary>
    [JsonPropertyName("month_end")]
    public required DateTimeOffset MonthEnd { get; init; }

    /// <summary>
    /// First instant of the current calendar month.
    /// </summary>
    [JsonPropertyName("month_start")]
    public required DateTimeOffset MonthStart { get; init; }

    /// <summary>The <c>off_peak</c> property.</summary>
    [JsonPropertyName("off_peak")]
    public required OffPeakState OffPeak { get; init; }

    /// <summary>
    /// The organization may use off-peak-only keys and earn the discount.
    /// </summary>
    [JsonPropertyName("offpeak_eligible")]
    public required bool OffpeakEligible { get; init; }

    /// <summary>The <c>scopes</c> property.</summary>
    [JsonPropertyName("scopes")]
    public required IReadOnlyList<ScopeBudget> Scopes { get; init; }

    /// <summary>
    /// First instant of the next slot.
    /// </summary>
    [JsonPropertyName("slot_end")]
    public required DateTimeOffset SlotEnd { get; init; }

    /// <summary>
    /// First instant of the current 2h slot.
    /// </summary>
    [JsonPropertyName("slot_start")]
    public required DateTimeOffset SlotStart { get; init; }

    /// <summary>
    /// IANA name of the platform time zone the slots and the month follow.
    /// </summary>
    [JsonPropertyName("time_zone")]
    public required string TimeZone { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(BudgetsOverview? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(DefaultClass, other.DefaultClass)
        && global::Hyperfluid.Equality.Equal(EnforceMonthly, other.EnforceMonthly)
        && global::Hyperfluid.Equality.Equal(Models, other.Models)
        && global::Hyperfluid.Equality.Equal(MonthEnd, other.MonthEnd)
        && global::Hyperfluid.Equality.Equal(MonthStart, other.MonthStart)
        && global::Hyperfluid.Equality.Equal(OffPeak, other.OffPeak)
        && global::Hyperfluid.Equality.Equal(OffpeakEligible, other.OffpeakEligible)
        && global::Hyperfluid.Equality.Equal(Scopes, other.Scopes)
        && global::Hyperfluid.Equality.Equal(SlotEnd, other.SlotEnd)
        && global::Hyperfluid.Equality.Equal(SlotStart, other.SlotStart)
        && global::Hyperfluid.Equality.Equal(TimeZone, other.TimeZone)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(DefaultClass));
        hash.Add(global::Hyperfluid.Equality.Hash(EnforceMonthly));
        hash.Add(global::Hyperfluid.Equality.Hash(Models));
        hash.Add(global::Hyperfluid.Equality.Hash(MonthEnd));
        hash.Add(global::Hyperfluid.Equality.Hash(MonthStart));
        hash.Add(global::Hyperfluid.Equality.Hash(OffPeak));
        hash.Add(global::Hyperfluid.Equality.Hash(OffpeakEligible));
        hash.Add(global::Hyperfluid.Equality.Hash(Scopes));
        hash.Add(global::Hyperfluid.Equality.Hash(SlotEnd));
        hash.Add(global::Hyperfluid.Equality.Hash(SlotStart));
        hash.Add(global::Hyperfluid.Equality.Hash(TimeZone));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

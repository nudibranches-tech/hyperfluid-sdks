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
/// Replace this key's tenant-set rate ceilings. Sent whole, never merged: an
/// absent (or null) axis CLEARS that ceiling, because clearing one is exactly
/// the operation an admin performs to loosen a limit and a merge patch would
/// read it as "leave it alone" (the same rule ADR-0039 applies to policies).
/// </summary>
/// <remarks>
/// The LLM token budget fields (ADR-0084) behave the other way round: omitted
/// is KEPT, so a client that predates them cannot wipe a budget by saving a
/// rate limit, and an explicit <c>null</c> clears a budget or the lane.
/// </remarks>
public sealed partial record SetApiKeyRateLimitsRequest
{
    /// <summary>
    /// The lane (<c>interactive</c> or <c>batch</c>) the key's calls take when the call
    /// names none. Omitted: kept; <c>null</c>: cleared.
    /// </summary>
    [JsonPropertyName("default_lane")]
    public string? DefaultLane { get; init; }

    /// <summary>The <c>max_llm_rpm</c> property.</summary>
    [JsonPropertyName("max_llm_rpm")]
    public int? MaxLlmRpm { get; init; }

    /// <summary>The <c>max_llm_tpm</c> property.</summary>
    [JsonPropertyName("max_llm_tpm")]
    public long? MaxLlmTpm { get; init; }

    /// <summary>
    /// Tokens this key may count per calendar month. Same rules as
    /// <c>slot_tokens</c>.
    /// </summary>
    [JsonPropertyName("month_tokens")]
    public long? MonthTokens { get; init; }

    /// <summary>
    /// Refuse the key outside the off-peak windows. Omitted: kept.
    /// </summary>
    [JsonPropertyName("off_peak_only")]
    public bool? OffPeakOnly { get; init; }

    /// <summary>
    /// Tokens this key may count per 2h slot, stored as the organization's own
    /// <c>api_key</c> budget. Positive and not above the contract. Omitted: kept;
    /// <c>null</c>: removed.
    /// </summary>
    [JsonPropertyName("slot_tokens")]
    public long? SlotTokens { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(SetApiKeyRateLimitsRequest? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(DefaultLane, other.DefaultLane)
        && global::Hyperfluid.Equality.Equal(MaxLlmRpm, other.MaxLlmRpm)
        && global::Hyperfluid.Equality.Equal(MaxLlmTpm, other.MaxLlmTpm)
        && global::Hyperfluid.Equality.Equal(MonthTokens, other.MonthTokens)
        && global::Hyperfluid.Equality.Equal(OffPeakOnly, other.OffPeakOnly)
        && global::Hyperfluid.Equality.Equal(SlotTokens, other.SlotTokens)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(DefaultLane));
        hash.Add(global::Hyperfluid.Equality.Hash(MaxLlmRpm));
        hash.Add(global::Hyperfluid.Equality.Hash(MaxLlmTpm));
        hash.Add(global::Hyperfluid.Equality.Hash(MonthTokens));
        hash.Add(global::Hyperfluid.Equality.Hash(OffPeakOnly));
        hash.Add(global::Hyperfluid.Equality.Hash(SlotTokens));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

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
/// Change a key. Every field follows one rule: omitted = unchanged, <c>null</c> =
/// removed, a value = set. The two rate ceilings move independently: sending
/// one leaves the other as it is.
/// </summary>
public sealed partial record UpdateApiKeyRequest
{
    /// <summary>
    /// The lane (<c>interactive</c> or <c>batch</c>) the key's calls take when the call
    /// names none.
    /// </summary>
    [JsonPropertyName("default_lane")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<string?>))]
    public MaybeUnset<string?> DefaultLane { get; init; }

    /// <summary>
    /// This organization's own requests-per-minute ceiling for the key.
    /// </summary>
    [JsonPropertyName("max_llm_rpm")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<int?>))]
    public MaybeUnset<int?> MaxLlmRpm { get; init; }

    /// <summary>
    /// This organization's own tokens-per-minute ceiling for the key.
    /// </summary>
    [JsonPropertyName("max_llm_tpm")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<long?>))]
    public MaybeUnset<long?> MaxLlmTpm { get; init; }

    /// <summary>
    /// Tokens this key may count per calendar month. Same rules as
    /// <c>slot_tokens</c>.
    /// </summary>
    [JsonPropertyName("month_tokens")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<long?>))]
    public MaybeUnset<long?> MonthTokens { get; init; }

    /// <summary>
    /// The new name. A key cannot lose its name: <c>null</c> is refused (400), and
    /// so is a name reserved for keys the platform manages. A key the platform
    /// manages (<c>managed</c> on the key) cannot be renamed (409).
    /// </summary>
    [JsonPropertyName("name")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<string?>))]
    public MaybeUnset<string?> Name { get; init; }

    /// <summary>
    /// Refuse the key outside the off-peak windows. A flag has no "removed"
    /// state: <c>null</c> reads as omitted.
    /// </summary>
    [JsonPropertyName("off_peak_only")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<bool?>))]
    public MaybeUnset<bool?> OffPeakOnly { get; init; }

    /// <summary>
    /// What the key may call, replacing the whole list: <c>model:*</c> or
    /// <c>model:&lt;name&gt;</c> for models, <c>mcp:&lt;server&gt;</c> or <c>mcp:&lt;server&gt;/&lt;tool&gt;</c> for
    /// tool servers. A key cannot have none: <c>null</c> and an empty list are
    /// refused (400). Every tool server named needs <c>mcp_server:invoke</c> on it
    /// (403 without it). Refused for a managed key (409), like <c>name</c>.
    /// </summary>
    [JsonPropertyName("scopes")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<IReadOnlyList<string>?>))]
    public MaybeUnset<IReadOnlyList<string>?> Scopes { get; init; }

    /// <summary>
    /// Tokens this organization key may count per 2h slot, stored as the
    /// organization's own <c>api_key</c> budget. Same rules as on creation; <c>null</c>
    /// removes it, on a personal key too.
    /// </summary>
    [JsonPropertyName("slot_tokens")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<long?>))]
    public MaybeUnset<long?> SlotTokens { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(UpdateApiKeyRequest? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(DefaultLane, other.DefaultLane)
        && global::Hyperfluid.Equality.Equal(MaxLlmRpm, other.MaxLlmRpm)
        && global::Hyperfluid.Equality.Equal(MaxLlmTpm, other.MaxLlmTpm)
        && global::Hyperfluid.Equality.Equal(MonthTokens, other.MonthTokens)
        && global::Hyperfluid.Equality.Equal(Name, other.Name)
        && global::Hyperfluid.Equality.Equal(OffPeakOnly, other.OffPeakOnly)
        && global::Hyperfluid.Equality.Equal(Scopes, other.Scopes)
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
        hash.Add(global::Hyperfluid.Equality.Hash(Name));
        hash.Add(global::Hyperfluid.Equality.Hash(OffPeakOnly));
        hash.Add(global::Hyperfluid.Equality.Hash(Scopes));
        hash.Add(global::Hyperfluid.Equality.Hash(SlotTokens));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>CreateApiKeyRequest</c> object.</summary>
public sealed partial record CreateApiKeyRequest
{
    /// <summary>
    /// Data tags bound to the key (ADR-0098), for example <c>sante</c>: every call
    /// made with the key is served only by sites that meet what the tag
    /// requires. Each matches <c>^[a-z0-9][a-z0-9-]{0,31}$</c>, at most 8. Needs
    /// the <c>api_key:set_data_tags</c> permission (403 without it). Whether a tag
    /// exists is the gateway's to say: an unknown tag answers
    /// <c>400 unknown_data_tag</c> on the first call. Absent or empty: no tag.
    /// </summary>
    [JsonPropertyName("data_tags")]
    public IReadOnlyList<string>? DataTags { get; init; }

    /// <summary>
    /// The lane (<c>interactive</c> or <c>batch</c>) the key's calls take when the call
    /// names none.
    /// </summary>
    [JsonPropertyName("default_lane")]
    public string? DefaultLane { get; init; }

    /// <summary>The <c>expires_in_days</c> property.</summary>
    [JsonPropertyName("expires_in_days")]
    public int? ExpiresInDays { get; init; }

    /// <summary>
    /// The environment (harbor) the key is bound to, for the LLM token budgets
    /// (ADR-0084 D14). It must belong to the organization, is fixed at creation,
    /// and is REQUIRED once the organization has an environment-scoped token
    /// budget: an unbound key would otherwise be a way out of it. Absent on an
    /// organization with no such budget: the key counts under the
    /// <c>unassigned</c> environment.
    /// </summary>
    [JsonPropertyName("harbor_id")]
    public Guid? HarborId { get; init; }

    /// <summary>
    /// Optional per-key inference rate ceilings (ADR-0040) — how much of the
    /// organization's own rate this key may use. Absent = no key-level ceiling;
    /// the org's ceiling and the platform policy still apply.
    /// </summary>
    [JsonPropertyName("max_llm_rpm")]
    public int? MaxLlmRpm { get; init; }

    /// <summary>The <c>max_llm_tpm</c> property.</summary>
    [JsonPropertyName("max_llm_tpm")]
    public long? MaxLlmTpm { get; init; }

    /// <summary>
    /// Tokens the key may count per calendar month. Same rules as
    /// <c>slot_tokens</c>.
    /// </summary>
    [JsonPropertyName("month_tokens")]
    public long? MonthTokens { get; init; }

    /// <summary>The <c>name</c> property.</summary>
    [JsonPropertyName("name")]
    public required string Name { get; init; }

    /// <summary>
    /// Refuse the key outside the off-peak windows.
    /// </summary>
    [JsonPropertyName("off_peak_only")]
    public bool? OffPeakOnly { get; init; }

    /// <summary>
    /// A personal key acts for the user creating it: its traffic also counts
    /// against their user token budget. <c>false</c>: an organization key, for an
    /// application, limited on its own, which needs
    /// <c>api_key:create_organization_key</c>. Absent: personal for a user, organization
    /// for a service account (which cannot hold a personal key).
    /// </summary>
    [JsonPropertyName("personal")]
    public bool? Personal { get; init; }

    /// <summary>The <c>scopes</c> property.</summary>
    [JsonPropertyName("scopes")]
    public IReadOnlyList<string>? Scopes { get; init; }

    /// <summary>
    /// Tokens an organization key may count per 2h slot, stored as the
    /// organization's own <c>api_key</c> budget (ADR-0084). Positive, not above the
    /// contract, its environment's budget nor the organization budget. Refused
    /// on a personal key, which draws on its owner's user limit.
    /// </summary>
    [JsonPropertyName("slot_tokens")]
    public long? SlotTokens { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(CreateApiKeyRequest? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(DataTags, other.DataTags)
        && global::Hyperfluid.Equality.Equal(DefaultLane, other.DefaultLane)
        && global::Hyperfluid.Equality.Equal(ExpiresInDays, other.ExpiresInDays)
        && global::Hyperfluid.Equality.Equal(HarborId, other.HarborId)
        && global::Hyperfluid.Equality.Equal(MaxLlmRpm, other.MaxLlmRpm)
        && global::Hyperfluid.Equality.Equal(MaxLlmTpm, other.MaxLlmTpm)
        && global::Hyperfluid.Equality.Equal(MonthTokens, other.MonthTokens)
        && global::Hyperfluid.Equality.Equal(Name, other.Name)
        && global::Hyperfluid.Equality.Equal(OffPeakOnly, other.OffPeakOnly)
        && global::Hyperfluid.Equality.Equal(Personal, other.Personal)
        && global::Hyperfluid.Equality.Equal(Scopes, other.Scopes)
        && global::Hyperfluid.Equality.Equal(SlotTokens, other.SlotTokens)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(DataTags));
        hash.Add(global::Hyperfluid.Equality.Hash(DefaultLane));
        hash.Add(global::Hyperfluid.Equality.Hash(ExpiresInDays));
        hash.Add(global::Hyperfluid.Equality.Hash(HarborId));
        hash.Add(global::Hyperfluid.Equality.Hash(MaxLlmRpm));
        hash.Add(global::Hyperfluid.Equality.Hash(MaxLlmTpm));
        hash.Add(global::Hyperfluid.Equality.Hash(MonthTokens));
        hash.Add(global::Hyperfluid.Equality.Hash(Name));
        hash.Add(global::Hyperfluid.Equality.Hash(OffPeakOnly));
        hash.Add(global::Hyperfluid.Equality.Hash(Personal));
        hash.Add(global::Hyperfluid.Equality.Hash(Scopes));
        hash.Add(global::Hyperfluid.Equality.Hash(SlotTokens));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

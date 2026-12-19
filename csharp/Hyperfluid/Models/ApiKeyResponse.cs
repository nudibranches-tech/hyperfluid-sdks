// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>ApiKeyResponse</c> object.</summary>
public sealed partial record ApiKeyResponse
{
    /// <summary>The <c>created_at</c> property.</summary>
    [JsonPropertyName("created_at")]
    public required DateTimeOffset CreatedAt { get; init; }

    /// <summary>
    /// The Keycloak subject of the member who created the key. Only the
    /// creator may ask for a higher limit on it (ADR-0077,
    /// <c>API_KEY_NOT_OWNED</c>), so the console compares it with the reader's.
    /// </summary>
    [JsonPropertyName("created_by")]
    public required Guid CreatedBy { get; init; }

    /// <summary>
    /// The data tags bound to the key at creation (ADR-0098). Fixed for the
    /// life of the key.
    /// </summary>
    [JsonPropertyName("data_tags")]
    public IReadOnlyList<string>? DataTags { get; init; }

    /// <summary>
    /// The lane (<c>interactive</c> or <c>batch</c>) the key's calls take when the call
    /// names none.
    /// </summary>
    [JsonPropertyName("default_lane")]
    public string? DefaultLane { get; init; }

    /// <summary>
    /// What the gateway enforces: the tighter of the two above, per axis.
    /// </summary>
    [JsonPropertyName("effective_max_llm_rpm")]
    public int? EffectiveMaxLlmRpm { get; init; }

    /// <summary>The <c>effective_max_llm_tpm</c> property.</summary>
    [JsonPropertyName("effective_max_llm_tpm")]
    public long? EffectiveMaxLlmTpm { get; init; }

    /// <summary>The <c>expires_at</c> property.</summary>
    [JsonPropertyName("expires_at")]
    public DateTimeOffset? ExpiresAt { get; init; }

    /// <summary>
    /// The environment the key is bound to (ADR-0084 D14). Absent: the key
    /// counts under the <c>unassigned</c> environment.
    /// </summary>
    [JsonPropertyName("harbor_id")]
    public Guid? HarborId { get; init; }

    /// <summary>The <c>id</c> property.</summary>
    [JsonPropertyName("id")]
    public required Guid Id { get; init; }

    /// <summary>The <c>key_prefix</c> property.</summary>
    [JsonPropertyName("key_prefix")]
    public required string KeyPrefix { get; init; }

    /// <summary>The <c>last_used_at</c> property.</summary>
    [JsonPropertyName("last_used_at")]
    public DateTimeOffset? LastUsedAt { get; init; }

    /// <summary>
    /// The platform minted this key and finds it again by its name (a
    /// workstation's, an agent's, a pipeline's...): the name cannot be changed.
    /// </summary>
    [JsonPropertyName("managed")]
    public bool? Managed { get; init; }

    /// <summary>
    /// This organization's own ceilings for this key (ADR-0040), editable here.
    /// </summary>
    [JsonPropertyName("max_llm_rpm")]
    public int? MaxLlmRpm { get; init; }

    /// <summary>The <c>max_llm_tpm</c> property.</summary>
    [JsonPropertyName("max_llm_tpm")]
    public long? MaxLlmTpm { get; init; }

    /// <summary>
    /// The organization's own month budget on this key, in counted tokens.
    /// </summary>
    [JsonPropertyName("month_tokens")]
    public long? MonthTokens { get; init; }

    /// <summary>The <c>name</c> property.</summary>
    [JsonPropertyName("name")]
    public required string Name { get; init; }

    /// <summary>
    /// The key is refused outside the off-peak windows. The key's own flag: a
    /// pipeline's restriction, which a tenant cannot change, is not shown here.
    /// </summary>
    [JsonPropertyName("off_peak_only")]
    public bool? OffPeakOnly { get; init; }

    /// <summary>
    /// The creator's name on the organization listing; <c>None</c> there when no
    /// member of the organization holds that subject or has a name, and on
    /// every other response.
    /// </summary>
    [JsonPropertyName("owner_name")]
    public string? OwnerName { get; init; }

    /// <summary>
    /// A personal key acts for its creator: its traffic also counts against
    /// their user token budget. An organization key is limited on its own.
    /// </summary>
    [JsonPropertyName("personal")]
    public bool? Personal { get; init; }

    /// <summary>
    /// The platform admin's cap on this key. Read-only for the tenant, and
    /// shown rather than hidden: a key silently capped below what its owner
    /// set would produce refusals nobody in the org could explain.
    /// </summary>
    [JsonPropertyName("platform_max_llm_rpm")]
    public int? PlatformMaxLlmRpm { get; init; }

    /// <summary>The <c>platform_max_llm_tpm</c> property.</summary>
    [JsonPropertyName("platform_max_llm_tpm")]
    public long? PlatformMaxLlmTpm { get; init; }

    /// <summary>The <c>scopes</c> property.</summary>
    [JsonPropertyName("scopes")]
    public required IReadOnlyList<string> Scopes { get; init; }

    /// <summary>
    /// The organization's own slot budget on this key, in counted tokens.
    /// </summary>
    [JsonPropertyName("slot_tokens")]
    public long? SlotTokens { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(ApiKeyResponse? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(CreatedAt, other.CreatedAt)
        && global::Hyperfluid.Equality.Equal(CreatedBy, other.CreatedBy)
        && global::Hyperfluid.Equality.Equal(DataTags, other.DataTags)
        && global::Hyperfluid.Equality.Equal(DefaultLane, other.DefaultLane)
        && global::Hyperfluid.Equality.Equal(EffectiveMaxLlmRpm, other.EffectiveMaxLlmRpm)
        && global::Hyperfluid.Equality.Equal(EffectiveMaxLlmTpm, other.EffectiveMaxLlmTpm)
        && global::Hyperfluid.Equality.Equal(ExpiresAt, other.ExpiresAt)
        && global::Hyperfluid.Equality.Equal(HarborId, other.HarborId)
        && global::Hyperfluid.Equality.Equal(Id, other.Id)
        && global::Hyperfluid.Equality.Equal(KeyPrefix, other.KeyPrefix)
        && global::Hyperfluid.Equality.Equal(LastUsedAt, other.LastUsedAt)
        && global::Hyperfluid.Equality.Equal(Managed, other.Managed)
        && global::Hyperfluid.Equality.Equal(MaxLlmRpm, other.MaxLlmRpm)
        && global::Hyperfluid.Equality.Equal(MaxLlmTpm, other.MaxLlmTpm)
        && global::Hyperfluid.Equality.Equal(MonthTokens, other.MonthTokens)
        && global::Hyperfluid.Equality.Equal(Name, other.Name)
        && global::Hyperfluid.Equality.Equal(OffPeakOnly, other.OffPeakOnly)
        && global::Hyperfluid.Equality.Equal(OwnerName, other.OwnerName)
        && global::Hyperfluid.Equality.Equal(Personal, other.Personal)
        && global::Hyperfluid.Equality.Equal(PlatformMaxLlmRpm, other.PlatformMaxLlmRpm)
        && global::Hyperfluid.Equality.Equal(PlatformMaxLlmTpm, other.PlatformMaxLlmTpm)
        && global::Hyperfluid.Equality.Equal(Scopes, other.Scopes)
        && global::Hyperfluid.Equality.Equal(SlotTokens, other.SlotTokens)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(CreatedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(CreatedBy));
        hash.Add(global::Hyperfluid.Equality.Hash(DataTags));
        hash.Add(global::Hyperfluid.Equality.Hash(DefaultLane));
        hash.Add(global::Hyperfluid.Equality.Hash(EffectiveMaxLlmRpm));
        hash.Add(global::Hyperfluid.Equality.Hash(EffectiveMaxLlmTpm));
        hash.Add(global::Hyperfluid.Equality.Hash(ExpiresAt));
        hash.Add(global::Hyperfluid.Equality.Hash(HarborId));
        hash.Add(global::Hyperfluid.Equality.Hash(Id));
        hash.Add(global::Hyperfluid.Equality.Hash(KeyPrefix));
        hash.Add(global::Hyperfluid.Equality.Hash(LastUsedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(Managed));
        hash.Add(global::Hyperfluid.Equality.Hash(MaxLlmRpm));
        hash.Add(global::Hyperfluid.Equality.Hash(MaxLlmTpm));
        hash.Add(global::Hyperfluid.Equality.Hash(MonthTokens));
        hash.Add(global::Hyperfluid.Equality.Hash(Name));
        hash.Add(global::Hyperfluid.Equality.Hash(OffPeakOnly));
        hash.Add(global::Hyperfluid.Equality.Hash(OwnerName));
        hash.Add(global::Hyperfluid.Equality.Hash(Personal));
        hash.Add(global::Hyperfluid.Equality.Hash(PlatformMaxLlmRpm));
        hash.Add(global::Hyperfluid.Equality.Hash(PlatformMaxLlmTpm));
        hash.Add(global::Hyperfluid.Equality.Hash(Scopes));
        hash.Add(global::Hyperfluid.Equality.Hash(SlotTokens));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

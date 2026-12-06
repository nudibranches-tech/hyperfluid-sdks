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

    /// <summary>The <c>name</c> property.</summary>
    [JsonPropertyName("name")]
    public required string Name { get; init; }

    /// <summary>The <c>scopes</c> property.</summary>
    [JsonPropertyName("scopes")]
    public IReadOnlyList<string>? Scopes { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(CreateApiKeyRequest? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(ExpiresInDays, other.ExpiresInDays)
        && global::Hyperfluid.Equality.Equal(HarborId, other.HarborId)
        && global::Hyperfluid.Equality.Equal(MaxLlmRpm, other.MaxLlmRpm)
        && global::Hyperfluid.Equality.Equal(MaxLlmTpm, other.MaxLlmTpm)
        && global::Hyperfluid.Equality.Equal(Name, other.Name)
        && global::Hyperfluid.Equality.Equal(Scopes, other.Scopes)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(ExpiresInDays));
        hash.Add(global::Hyperfluid.Equality.Hash(HarborId));
        hash.Add(global::Hyperfluid.Equality.Hash(MaxLlmRpm));
        hash.Add(global::Hyperfluid.Equality.Hash(MaxLlmTpm));
        hash.Add(global::Hyperfluid.Equality.Hash(Name));
        hash.Add(global::Hyperfluid.Equality.Hash(Scopes));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

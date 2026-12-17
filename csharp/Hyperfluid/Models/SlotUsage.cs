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
/// Counted and consumed tokens of one scope target in one 2h slot.
/// </summary>
public sealed partial record SlotUsage
{
    /// <summary>The <c>consumed_tokens</c> property.</summary>
    [JsonPropertyName("consumed_tokens")]
    public required long ConsumedTokens { get; init; }

    /// <summary>The <c>counted_tokens</c> property.</summary>
    [JsonPropertyName("counted_tokens")]
    public required long CountedTokens { get; init; }

    /// <summary>The <c>scope</c> property.</summary>
    [JsonPropertyName("scope")]
    public required string Scope { get; init; }

    /// <summary>
    /// <c>''</c> for the organization, the environment's id or <c>unassigned</c>, the
    /// model, <c>&lt;environment id or unassigned&gt;/&lt;model&gt;</c>, the key's id, or the
    /// principal's id.
    /// </summary>
    [JsonPropertyName("scope_key")]
    public required string ScopeKey { get; init; }

    /// <summary>The <c>slot_start</c> property.</summary>
    [JsonPropertyName("slot_start")]
    public required DateTimeOffset SlotStart { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(SlotUsage? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(ConsumedTokens, other.ConsumedTokens)
        && global::Hyperfluid.Equality.Equal(CountedTokens, other.CountedTokens)
        && global::Hyperfluid.Equality.Equal(Scope, other.Scope)
        && global::Hyperfluid.Equality.Equal(ScopeKey, other.ScopeKey)
        && global::Hyperfluid.Equality.Equal(SlotStart, other.SlotStart)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(ConsumedTokens));
        hash.Add(global::Hyperfluid.Equality.Hash(CountedTokens));
        hash.Add(global::Hyperfluid.Equality.Hash(Scope));
        hash.Add(global::Hyperfluid.Equality.Hash(ScopeKey));
        hash.Add(global::Hyperfluid.Equality.Hash(SlotStart));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

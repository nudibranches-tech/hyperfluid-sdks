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
/// What a run read, wrote and cost.
/// </summary>
public sealed partial record RunUsage
{
    /// <summary>
    /// In millionths of a US dollar, at opencode's rates for the model; absent
    /// when the model's price is unknown.
    /// </summary>
    [JsonPropertyName("cost_micros")]
    public long? CostMicros { get; init; }

    /// <summary>The <c>model</c> property.</summary>
    [JsonPropertyName("model")]
    public string? Model { get; init; }

    /// <summary>
    /// Read from the prompt cache. A long run that reads none resends its whole context at full
    /// price every step: the cache is missing.
    /// </summary>
    [JsonPropertyName("tokens_cache_read")]
    public long? TokensCacheRead { get; init; }

    /// <summary>
    /// Written to the prompt cache.
    /// </summary>
    [JsonPropertyName("tokens_cache_write")]
    public long? TokensCacheWrite { get; init; }

    /// <summary>
    /// What was read at full price: <c>tokens_in</c> less the cache. Absent for a run that did not
    /// record its cache usage.
    /// </summary>
    [JsonPropertyName("tokens_fresh")]
    public long? TokensFresh { get; init; }

    /// <summary>
    /// Every token read: fresh input and prompt cache.
    /// </summary>
    [JsonPropertyName("tokens_in")]
    public required long TokensIn { get; init; }

    /// <summary>
    /// Written: output and reasoning.
    /// </summary>
    [JsonPropertyName("tokens_out")]
    public required long TokensOut { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(RunUsage? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(CostMicros, other.CostMicros)
        && global::Hyperfluid.Equality.Equal(Model, other.Model)
        && global::Hyperfluid.Equality.Equal(TokensCacheRead, other.TokensCacheRead)
        && global::Hyperfluid.Equality.Equal(TokensCacheWrite, other.TokensCacheWrite)
        && global::Hyperfluid.Equality.Equal(TokensFresh, other.TokensFresh)
        && global::Hyperfluid.Equality.Equal(TokensIn, other.TokensIn)
        && global::Hyperfluid.Equality.Equal(TokensOut, other.TokensOut)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(CostMicros));
        hash.Add(global::Hyperfluid.Equality.Hash(Model));
        hash.Add(global::Hyperfluid.Equality.Hash(TokensCacheRead));
        hash.Add(global::Hyperfluid.Equality.Hash(TokensCacheWrite));
        hash.Add(global::Hyperfluid.Equality.Hash(TokensFresh));
        hash.Add(global::Hyperfluid.Equality.Hash(TokensIn));
        hash.Add(global::Hyperfluid.Equality.Hash(TokensOut));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

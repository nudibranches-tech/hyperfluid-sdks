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
/// How much of the model's context the conversation uses, from the last
/// assistant message's tokens.
/// </summary>
public sealed partial record CodeContextUsage
{
    /// <summary>The <c>cache_read</c> property.</summary>
    [JsonPropertyName("cache_read")]
    public required long CacheRead { get; init; }

    /// <summary>The <c>cache_write</c> property.</summary>
    [JsonPropertyName("cache_write")]
    public required long CacheWrite { get; init; }

    /// <summary>
    /// Cost of the conversation so far, in USD, when reported.
    /// </summary>
    [JsonPropertyName("cost")]
    public double? Cost { get; init; }

    /// <summary>The <c>input</c> property.</summary>
    [JsonPropertyName("input")]
    public required long Input { get; init; }

    /// <summary>
    /// The model's context window, when known.
    /// </summary>
    [JsonPropertyName("limit_tokens")]
    public long? LimitTokens { get; init; }

    /// <summary>
    /// The model of the last assistant message, <c>&lt;provider&gt;/&lt;model&gt;</c>.
    /// </summary>
    [JsonPropertyName("model")]
    public string? Model { get; init; }

    /// <summary>The <c>output</c> property.</summary>
    [JsonPropertyName("output")]
    public required long Output { get; init; }

    /// <summary>The <c>reasoning</c> property.</summary>
    [JsonPropertyName("reasoning")]
    public required long Reasoning { get; init; }

    /// <summary>
    /// input + cache read + output + reasoning.
    /// </summary>
    [JsonPropertyName("used_tokens")]
    public required long UsedTokens { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(CodeContextUsage? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(CacheRead, other.CacheRead)
        && global::Hyperfluid.Equality.Equal(CacheWrite, other.CacheWrite)
        && global::Hyperfluid.Equality.Equal(Cost, other.Cost)
        && global::Hyperfluid.Equality.Equal(Input, other.Input)
        && global::Hyperfluid.Equality.Equal(LimitTokens, other.LimitTokens)
        && global::Hyperfluid.Equality.Equal(Model, other.Model)
        && global::Hyperfluid.Equality.Equal(Output, other.Output)
        && global::Hyperfluid.Equality.Equal(Reasoning, other.Reasoning)
        && global::Hyperfluid.Equality.Equal(UsedTokens, other.UsedTokens)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(CacheRead));
        hash.Add(global::Hyperfluid.Equality.Hash(CacheWrite));
        hash.Add(global::Hyperfluid.Equality.Hash(Cost));
        hash.Add(global::Hyperfluid.Equality.Hash(Input));
        hash.Add(global::Hyperfluid.Equality.Hash(LimitTokens));
        hash.Add(global::Hyperfluid.Equality.Hash(Model));
        hash.Add(global::Hyperfluid.Equality.Hash(Output));
        hash.Add(global::Hyperfluid.Equality.Hash(Reasoning));
        hash.Add(global::Hyperfluid.Equality.Hash(UsedTokens));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

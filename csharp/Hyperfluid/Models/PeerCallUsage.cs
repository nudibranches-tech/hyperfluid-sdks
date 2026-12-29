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
/// What a call used, and how that is known.
/// </summary>
public sealed partial record PeerCallUsage
{
    /// <summary>The <c>cached_tokens</c> property.</summary>
    [JsonPropertyName("cached_tokens")]
    public long? CachedTokens { get; init; }

    /// <summary>The <c>completion_tokens</c> property.</summary>
    [JsonPropertyName("completion_tokens")]
    public long? CompletionTokens { get; init; }

    /// <summary>
    /// <c>reported</c> by the engine, <c>estimated</c>, <c>interrupted</c>, <c>abandoned</c>,
    /// <c>not_metered</c> or <c>unanswered</c>.
    /// </summary>
    [JsonPropertyName("counted")]
    public required string Counted { get; init; }

    /// <summary>The <c>prompt_tokens</c> property.</summary>
    [JsonPropertyName("prompt_tokens")]
    public long? PromptTokens { get; init; }

    /// <summary>The <c>quantity</c> property.</summary>
    [JsonPropertyName("quantity")]
    public long? Quantity { get; init; }

    /// <summary>
    /// <c>documents</c>, <c>characters</c>, <c>images</c> or <c>audio_seconds</c>, for a call that
    /// is not counted in tokens.
    /// </summary>
    [JsonPropertyName("unit")]
    public string? Unit { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(PeerCallUsage? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(CachedTokens, other.CachedTokens)
        && global::Hyperfluid.Equality.Equal(CompletionTokens, other.CompletionTokens)
        && global::Hyperfluid.Equality.Equal(Counted, other.Counted)
        && global::Hyperfluid.Equality.Equal(PromptTokens, other.PromptTokens)
        && global::Hyperfluid.Equality.Equal(Quantity, other.Quantity)
        && global::Hyperfluid.Equality.Equal(Unit, other.Unit)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(CachedTokens));
        hash.Add(global::Hyperfluid.Equality.Hash(CompletionTokens));
        hash.Add(global::Hyperfluid.Equality.Hash(Counted));
        hash.Add(global::Hyperfluid.Equality.Hash(PromptTokens));
        hash.Add(global::Hyperfluid.Equality.Hash(Quantity));
        hash.Add(global::Hyperfluid.Equality.Hash(Unit));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

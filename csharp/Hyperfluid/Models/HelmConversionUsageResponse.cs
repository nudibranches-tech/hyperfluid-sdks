// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>HelmConversionUsageResponse</c> object.</summary>
public sealed partial record HelmConversionUsageResponse
{
    /// <summary>The <c>cache_creation_input_tokens</c> property.</summary>
    [JsonPropertyName("cache_creation_input_tokens")]
    public required long CacheCreationInputTokens { get; init; }

    /// <summary>The <c>cache_read_input_tokens</c> property.</summary>
    [JsonPropertyName("cache_read_input_tokens")]
    public required long CacheReadInputTokens { get; init; }

    /// <summary>The <c>input_tokens</c> property.</summary>
    [JsonPropertyName("input_tokens")]
    public required long InputTokens { get; init; }

    /// <summary>The <c>output_tokens</c> property.</summary>
    [JsonPropertyName("output_tokens")]
    public required long OutputTokens { get; init; }

    /// <summary>The <c>requests</c> property.</summary>
    [JsonPropertyName("requests")]
    public required long Requests { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(HelmConversionUsageResponse? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(CacheCreationInputTokens, other.CacheCreationInputTokens)
        && global::Hyperfluid.Equality.Equal(CacheReadInputTokens, other.CacheReadInputTokens)
        && global::Hyperfluid.Equality.Equal(InputTokens, other.InputTokens)
        && global::Hyperfluid.Equality.Equal(OutputTokens, other.OutputTokens)
        && global::Hyperfluid.Equality.Equal(Requests, other.Requests)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(CacheCreationInputTokens));
        hash.Add(global::Hyperfluid.Equality.Hash(CacheReadInputTokens));
        hash.Add(global::Hyperfluid.Equality.Hash(InputTokens));
        hash.Add(global::Hyperfluid.Equality.Hash(OutputTokens));
        hash.Add(global::Hyperfluid.Equality.Hash(Requests));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

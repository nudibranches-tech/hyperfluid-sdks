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
/// One point of the consumption-over-time series, for a single model.
/// </summary>
/// <remarks>
/// <c>ts</c> is the bucket timestamp (unix secs): the bucket start for History, the
/// step end for Realtime. The bucket width is in the <c>x-usage-step-seconds</c>
/// response header. A bucket carries one point per model that
/// saw traffic, so the chart can draw a series per model; a model with no usage
/// in a bucket is simply absent from it.
/// </remarks>
public sealed partial record ModelUsageTimePoint
{
    /// <summary>The <c>input_tokens</c> property.</summary>
    [JsonPropertyName("input_tokens")]
    public required long InputTokens { get; init; }

    /// <summary>The <c>model</c> property.</summary>
    [JsonPropertyName("model")]
    public required string Model { get; init; }

    /// <summary>The <c>output_tokens</c> property.</summary>
    [JsonPropertyName("output_tokens")]
    public required long OutputTokens { get; init; }

    /// <summary>The <c>ts</c> property.</summary>
    [JsonPropertyName("ts")]
    public required long Ts { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(ModelUsageTimePoint? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(InputTokens, other.InputTokens)
        && global::Hyperfluid.Equality.Equal(Model, other.Model)
        && global::Hyperfluid.Equality.Equal(OutputTokens, other.OutputTokens)
        && global::Hyperfluid.Equality.Equal(Ts, other.Ts)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(InputTokens));
        hash.Add(global::Hyperfluid.Equality.Hash(Model));
        hash.Add(global::Hyperfluid.Equality.Hash(OutputTokens));
        hash.Add(global::Hyperfluid.Equality.Hash(Ts));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

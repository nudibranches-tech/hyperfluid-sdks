// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>AiUsageSummaryResponse</c> object.</summary>
public sealed partial record AiUsageSummaryResponse
{
    /// <summary>The <c>current</c> property.</summary>
    [JsonPropertyName("current")]
    public required AiUsageTotals Current { get; init; }

    /// <summary>The <c>from</c> property.</summary>
    [JsonPropertyName("from")]
    public required DateTimeOffset From { get; init; }

    /// <summary>The <c>previous</c> property.</summary>
    [JsonPropertyName("previous")]
    public AiUsageTotals? Previous { get; init; }

    /// <summary>The <c>source</c> property.</summary>
    [JsonPropertyName("source")]
    public required UsageSource Source { get; init; }

    /// <summary>The <c>to</c> property.</summary>
    [JsonPropertyName("to")]
    public required DateTimeOffset To { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(AiUsageSummaryResponse? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Current, other.Current)
        && global::Hyperfluid.Equality.Equal(From, other.From)
        && global::Hyperfluid.Equality.Equal(Previous, other.Previous)
        && global::Hyperfluid.Equality.Equal(Source, other.Source)
        && global::Hyperfluid.Equality.Equal(To, other.To)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Current));
        hash.Add(global::Hyperfluid.Equality.Hash(From));
        hash.Add(global::Hyperfluid.Equality.Hash(Previous));
        hash.Add(global::Hyperfluid.Equality.Hash(Source));
        hash.Add(global::Hyperfluid.Equality.Hash(To));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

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
/// Tool calls of the organization. They use no tokens and no credits.
/// </summary>
public sealed partial record McpUsageView
{
    /// <summary>The <c>bucket_seconds</c> property.</summary>
    [JsonPropertyName("bucket_seconds")]
    public required long BucketSeconds { get; init; }

    /// <summary>
    /// The 50 that call the most.
    /// </summary>
    [JsonPropertyName("callers")]
    public required IReadOnlyList<McpCallerUsage> Callers { get; init; }

    /// <summary>The <c>coverage</c> property.</summary>
    [JsonPropertyName("coverage")]
    public required McpUsageCoverage Coverage { get; init; }

    /// <summary>
    /// The period read, in whole hours.
    /// </summary>
    [JsonPropertyName("from")]
    public required DateTimeOffset From { get; init; }

    /// <summary>
    /// Whether there are others.
    /// </summary>
    [JsonPropertyName("more_callers")]
    public required bool MoreCallers { get; init; }

    /// <summary>
    /// Whether there are others.
    /// </summary>
    [JsonPropertyName("more_tools")]
    public required bool MoreTools { get; init; }

    /// <summary>The <c>series</c> property.</summary>
    [JsonPropertyName("series")]
    public required IReadOnlyList<McpUsagePoint> Series { get; init; }

    /// <summary>The <c>servers</c> property.</summary>
    [JsonPropertyName("servers")]
    public required IReadOnlyList<McpServerUsage> Servers { get; init; }

    /// <summary>The <c>to</c> property.</summary>
    [JsonPropertyName("to")]
    public required DateTimeOffset To { get; init; }

    /// <summary>
    /// The 50 most called.
    /// </summary>
    [JsonPropertyName("tools")]
    public required IReadOnlyList<McpToolUsage> Tools { get; init; }

    /// <summary>The <c>totals</c> property.</summary>
    [JsonPropertyName("totals")]
    public required McpCallCounts Totals { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(McpUsageView? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(BucketSeconds, other.BucketSeconds)
        && global::Hyperfluid.Equality.Equal(Callers, other.Callers)
        && global::Hyperfluid.Equality.Equal(Coverage, other.Coverage)
        && global::Hyperfluid.Equality.Equal(From, other.From)
        && global::Hyperfluid.Equality.Equal(MoreCallers, other.MoreCallers)
        && global::Hyperfluid.Equality.Equal(MoreTools, other.MoreTools)
        && global::Hyperfluid.Equality.Equal(Series, other.Series)
        && global::Hyperfluid.Equality.Equal(Servers, other.Servers)
        && global::Hyperfluid.Equality.Equal(To, other.To)
        && global::Hyperfluid.Equality.Equal(Tools, other.Tools)
        && global::Hyperfluid.Equality.Equal(Totals, other.Totals)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(BucketSeconds));
        hash.Add(global::Hyperfluid.Equality.Hash(Callers));
        hash.Add(global::Hyperfluid.Equality.Hash(Coverage));
        hash.Add(global::Hyperfluid.Equality.Hash(From));
        hash.Add(global::Hyperfluid.Equality.Hash(MoreCallers));
        hash.Add(global::Hyperfluid.Equality.Hash(MoreTools));
        hash.Add(global::Hyperfluid.Equality.Hash(Series));
        hash.Add(global::Hyperfluid.Equality.Hash(Servers));
        hash.Add(global::Hyperfluid.Equality.Hash(To));
        hash.Add(global::Hyperfluid.Equality.Hash(Tools));
        hash.Add(global::Hyperfluid.Equality.Hash(Totals));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

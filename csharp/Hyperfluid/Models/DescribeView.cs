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
/// A describe Change's proposals as the Spec tab reads them (<c>GET …/changes/{id}/describe</c>).
/// </summary>
public sealed partial record DescribeView
{
    /// <summary>The <c>assistant</c> property.</summary>
    [JsonPropertyName("assistant")]
    public required AssistantState Assistant { get; init; }

    /// <summary>The <c>change_id</c> property.</summary>
    [JsonPropertyName("change_id")]
    public required Guid ChangeId { get; init; }

    /// <summary>The <c>counts</c> property.</summary>
    [JsonPropertyName("counts")]
    public required DescribeCounts Counts { get; init; }

    /// <summary>The <c>crawl</c> property.</summary>
    [JsonPropertyName("crawl")]
    public required CrawlState Crawl { get; init; }

    /// <summary>The <c>rows</c> property.</summary>
    [JsonPropertyName("rows")]
    public required IReadOnlyList<DescribeRow> Rows { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(DescribeView? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Assistant, other.Assistant)
        && global::Hyperfluid.Equality.Equal(ChangeId, other.ChangeId)
        && global::Hyperfluid.Equality.Equal(Counts, other.Counts)
        && global::Hyperfluid.Equality.Equal(Crawl, other.Crawl)
        && global::Hyperfluid.Equality.Equal(Rows, other.Rows)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Assistant));
        hash.Add(global::Hyperfluid.Equality.Hash(ChangeId));
        hash.Add(global::Hyperfluid.Equality.Hash(Counts));
        hash.Add(global::Hyperfluid.Equality.Hash(Crawl));
        hash.Add(global::Hyperfluid.Equality.Hash(Rows));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

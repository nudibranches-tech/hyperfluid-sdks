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
/// One proposal of a describe Change, as stored and as shown.
/// </summary>
public sealed partial record DescribeRow
{
    /// <summary>The <c>area</c> property.</summary>
    [JsonPropertyName("area")]
    public required DescribeArea Area { get; init; }

    /// <summary>
    /// The Assistant wrote it (or named it, for a crawled page).
    /// </summary>
    [JsonPropertyName("by_ai")]
    public required bool ByAi { get; init; }

    /// <summary>
    /// "6 fields", "web · :8000".
    /// </summary>
    [JsonPropertyName("detail")]
    public string? Detail { get; init; }

    /// <summary>
    /// <c>d1</c>, <c>d2</c>… in the order they were proposed.
    /// </summary>
    [JsonPropertyName("id")]
    public required string Id { get; init; }

    /// <summary>
    /// Why it cannot be kept as it is (it does not apply to the branch).
    /// </summary>
    [JsonPropertyName("issue")]
    public string? Issue { get; init; }

    /// <summary>The <c>origin</c> property.</summary>
    [JsonPropertyName("origin")]
    public required DescribeOrigin Origin { get; init; }

    /// <summary>
    /// The page template a crawl found (<c>/batches/{id}</c>): what the Assistant names.
    /// </summary>
    [JsonPropertyName("page")]
    public string? Page { get; init; }

    /// <summary>The <c>proposal</c> property.</summary>
    [JsonPropertyName("proposal")]
    public required DescribeProposal Proposal { get; init; }

    /// <summary>The <c>render</c> property.</summary>
    [JsonPropertyName("render")]
    public PageRender? Render { get; init; }

    /// <summary>The <c>status</c> property.</summary>
    [JsonPropertyName("status")]
    public required RowStatus Status { get; init; }

    /// <summary>
    /// "Part app", "Entity batch", "QC lead", "/batches".
    /// </summary>
    [JsonPropertyName("title")]
    public required string Title { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(DescribeRow? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Area, other.Area)
        && global::Hyperfluid.Equality.Equal(ByAi, other.ByAi)
        && global::Hyperfluid.Equality.Equal(Detail, other.Detail)
        && global::Hyperfluid.Equality.Equal(Id, other.Id)
        && global::Hyperfluid.Equality.Equal(Issue, other.Issue)
        && global::Hyperfluid.Equality.Equal(Origin, other.Origin)
        && global::Hyperfluid.Equality.Equal(Page, other.Page)
        && global::Hyperfluid.Equality.Equal(Proposal, other.Proposal)
        && global::Hyperfluid.Equality.Equal(Render, other.Render)
        && global::Hyperfluid.Equality.Equal(Status, other.Status)
        && global::Hyperfluid.Equality.Equal(Title, other.Title)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Area));
        hash.Add(global::Hyperfluid.Equality.Hash(ByAi));
        hash.Add(global::Hyperfluid.Equality.Hash(Detail));
        hash.Add(global::Hyperfluid.Equality.Hash(Id));
        hash.Add(global::Hyperfluid.Equality.Hash(Issue));
        hash.Add(global::Hyperfluid.Equality.Hash(Origin));
        hash.Add(global::Hyperfluid.Equality.Hash(Page));
        hash.Add(global::Hyperfluid.Equality.Hash(Proposal));
        hash.Add(global::Hyperfluid.Equality.Hash(Render));
        hash.Add(global::Hyperfluid.Equality.Hash(Status));
        hash.Add(global::Hyperfluid.Equality.Hash(Title));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

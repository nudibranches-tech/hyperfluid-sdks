// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>PrSummary</c> object.</summary>
public sealed partial record PrSummary
{
    /// <summary>The <c>checks</c> property.</summary>
    [JsonPropertyName("checks")]
    public required PrChecks Checks { get; init; }

    /// <summary>
    /// Whether this PR was opened from a Hyperfluid workstation (branch prefix
    /// <c>hf/</c>), so the UI can surface "your" PRs first.
    /// </summary>
    [JsonPropertyName("from_workstation")]
    public required bool FromWorkstation { get; init; }

    /// <summary>
    /// Source branch (<c>headRefName</c>).
    /// </summary>
    [JsonPropertyName("head_ref")]
    public required string HeadRef { get; init; }

    /// <summary>The <c>number</c> property.</summary>
    [JsonPropertyName("number")]
    public required long Number { get; init; }

    /// <summary>
    /// <c>OPEN</c>, <c>MERGED</c>, or <c>CLOSED</c>: GitHub's uppercase state, which the other
    /// providers' arms map onto so the UI reads one vocabulary. A GitLab merge
    /// request GitLab is merging right now (<c>locked</c>) reports <c>OPEN</c>.
    /// </summary>
    [JsonPropertyName("state")]
    public required string State { get; init; }

    /// <summary>The <c>title</c> property.</summary>
    [JsonPropertyName("title")]
    public required string Title { get; init; }

    /// <summary>The <c>url</c> property.</summary>
    [JsonPropertyName("url")]
    public required string Url { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(PrSummary? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Checks, other.Checks)
        && global::Hyperfluid.Equality.Equal(FromWorkstation, other.FromWorkstation)
        && global::Hyperfluid.Equality.Equal(HeadRef, other.HeadRef)
        && global::Hyperfluid.Equality.Equal(Number, other.Number)
        && global::Hyperfluid.Equality.Equal(State, other.State)
        && global::Hyperfluid.Equality.Equal(Title, other.Title)
        && global::Hyperfluid.Equality.Equal(Url, other.Url)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Checks));
        hash.Add(global::Hyperfluid.Equality.Hash(FromWorkstation));
        hash.Add(global::Hyperfluid.Equality.Hash(HeadRef));
        hash.Add(global::Hyperfluid.Equality.Hash(Number));
        hash.Add(global::Hyperfluid.Equality.Hash(State));
        hash.Add(global::Hyperfluid.Equality.Hash(Title));
        hash.Add(global::Hyperfluid.Equality.Hash(Url));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

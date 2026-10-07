// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>PaginationMeta</c> object.</summary>
public sealed partial record PaginationMeta
{
    /// <summary>The <c>current_page</c> property.</summary>
    [JsonPropertyName("current_page")]
    public required int CurrentPage { get; init; }

    /// <summary>The <c>first_page</c> property.</summary>
    [JsonPropertyName("first_page")]
    public required int FirstPage { get; init; }

    /// <summary>The <c>first_page_url</c> property.</summary>
    [JsonPropertyName("first_page_url")]
    public required string FirstPageUrl { get; init; }

    /// <summary>The <c>last_page</c> property.</summary>
    [JsonPropertyName("last_page")]
    public required int LastPage { get; init; }

    /// <summary>The <c>last_page_url</c> property.</summary>
    [JsonPropertyName("last_page_url")]
    public required string LastPageUrl { get; init; }

    /// <summary>The <c>next_page</c> property.</summary>
    [JsonPropertyName("next_page")]
    public required int NextPage { get; init; }

    /// <summary>The <c>next_page_url</c> property.</summary>
    [JsonPropertyName("next_page_url")]
    public string? NextPageUrl { get; init; }

    /// <summary>The <c>per_page</c> property.</summary>
    [JsonPropertyName("per_page")]
    public required int PerPage { get; init; }

    /// <summary>The <c>previous_page_url</c> property.</summary>
    [JsonPropertyName("previous_page_url")]
    public string? PreviousPageUrl { get; init; }

    /// <summary>The <c>total</c> property.</summary>
    [JsonPropertyName("total")]
    public required int Total { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(PaginationMeta? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(CurrentPage, other.CurrentPage)
        && global::Hyperfluid.Equality.Equal(FirstPage, other.FirstPage)
        && global::Hyperfluid.Equality.Equal(FirstPageUrl, other.FirstPageUrl)
        && global::Hyperfluid.Equality.Equal(LastPage, other.LastPage)
        && global::Hyperfluid.Equality.Equal(LastPageUrl, other.LastPageUrl)
        && global::Hyperfluid.Equality.Equal(NextPage, other.NextPage)
        && global::Hyperfluid.Equality.Equal(NextPageUrl, other.NextPageUrl)
        && global::Hyperfluid.Equality.Equal(PerPage, other.PerPage)
        && global::Hyperfluid.Equality.Equal(PreviousPageUrl, other.PreviousPageUrl)
        && global::Hyperfluid.Equality.Equal(Total, other.Total)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(CurrentPage));
        hash.Add(global::Hyperfluid.Equality.Hash(FirstPage));
        hash.Add(global::Hyperfluid.Equality.Hash(FirstPageUrl));
        hash.Add(global::Hyperfluid.Equality.Hash(LastPage));
        hash.Add(global::Hyperfluid.Equality.Hash(LastPageUrl));
        hash.Add(global::Hyperfluid.Equality.Hash(NextPage));
        hash.Add(global::Hyperfluid.Equality.Hash(NextPageUrl));
        hash.Add(global::Hyperfluid.Equality.Hash(PerPage));
        hash.Add(global::Hyperfluid.Equality.Hash(PreviousPageUrl));
        hash.Add(global::Hyperfluid.Equality.Hash(Total));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>AtlasSearchResponse</c> object.</summary>
public sealed partial record AtlasSearchResponse
{
    /// <summary>
    /// False when organization procedures could not be loaded; official results remain usable.
    /// </summary>
    [JsonPropertyName("organization_content_available")]
    public required bool OrganizationContentAvailable { get; init; }

    /// <summary>The <c>query</c> property.</summary>
    [JsonPropertyName("query")]
    public required string Query { get; init; }

    /// <summary>The <c>results</c> property.</summary>
    [JsonPropertyName("results")]
    public required IReadOnlyList<AtlasSearchResult> Results { get; init; }

    /// <summary>The <c>total</c> property.</summary>
    [JsonPropertyName("total")]
    public required long Total { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(AtlasSearchResponse? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(OrganizationContentAvailable, other.OrganizationContentAvailable)
        && global::Hyperfluid.Equality.Equal(Query, other.Query)
        && global::Hyperfluid.Equality.Equal(Results, other.Results)
        && global::Hyperfluid.Equality.Equal(Total, other.Total)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(OrganizationContentAvailable));
        hash.Add(global::Hyperfluid.Equality.Hash(Query));
        hash.Add(global::Hyperfluid.Equality.Hash(Results));
        hash.Add(global::Hyperfluid.Equality.Hash(Total));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

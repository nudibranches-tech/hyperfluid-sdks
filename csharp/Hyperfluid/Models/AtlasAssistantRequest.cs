// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>AtlasAssistantRequest</c> object.</summary>
public sealed partial record AtlasAssistantRequest
{
    /// <summary>The <c>article_id</c> property.</summary>
    [JsonPropertyName("article_id")]
    public string? ArticleId { get; init; }

    /// <summary>The <c>locale</c> property.</summary>
    [JsonPropertyName("locale")]
    public string? Locale { get; init; }

    /// <summary>The <c>question</c> property.</summary>
    [JsonPropertyName("question")]
    public required string Question { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(AtlasAssistantRequest? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(ArticleId, other.ArticleId)
        && global::Hyperfluid.Equality.Equal(Locale, other.Locale)
        && global::Hyperfluid.Equality.Equal(Question, other.Question)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(ArticleId));
        hash.Add(global::Hyperfluid.Equality.Hash(Locale));
        hash.Add(global::Hyperfluid.Equality.Hash(Question));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>AtlasAssistantSource</c> object.</summary>
public sealed partial record AtlasAssistantSource
{
    /// <summary>The <c>document_id</c> property.</summary>
    [JsonPropertyName("document_id")]
    public required string DocumentId { get; init; }

    /// <summary>The <c>excerpt</c> property.</summary>
    [JsonPropertyName("excerpt")]
    public required string Excerpt { get; init; }

    /// <summary>The <c>section_id</c> property.</summary>
    [JsonPropertyName("section_id")]
    public required string SectionId { get; init; }

    /// <summary>The <c>title</c> property.</summary>
    [JsonPropertyName("title")]
    public required string Title { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(AtlasAssistantSource? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(DocumentId, other.DocumentId)
        && global::Hyperfluid.Equality.Equal(Excerpt, other.Excerpt)
        && global::Hyperfluid.Equality.Equal(SectionId, other.SectionId)
        && global::Hyperfluid.Equality.Equal(Title, other.Title)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(DocumentId));
        hash.Add(global::Hyperfluid.Equality.Hash(Excerpt));
        hash.Add(global::Hyperfluid.Equality.Hash(SectionId));
        hash.Add(global::Hyperfluid.Equality.Hash(Title));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

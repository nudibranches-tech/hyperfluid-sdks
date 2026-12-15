// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>CreateChangeRequest</c> object.</summary>
public sealed partial record CreateChangeRequest
{
    /// <summary>The <c>kind</c> property.</summary>
    [JsonPropertyName("kind")]
    public ChangeKind? Kind { get; init; }

    /// <summary>
    /// What the expert wants, in their words; required by <c>assist</c>.
    /// </summary>
    [JsonPropertyName("sentence")]
    public string? Sentence { get; init; }

    /// <summary>
    /// The folder of the Change under <c>openspec/changes/</c>; made from the title when absent.
    /// </summary>
    [JsonPropertyName("slug")]
    public string? Slug { get; init; }

    /// <summary>The <c>start_from</c> property.</summary>
    [JsonPropertyName("start_from")]
    public required StartFrom StartFrom { get; init; }

    /// <summary>The <c>title</c> property.</summary>
    [JsonPropertyName("title")]
    public required string Title { get; init; }

    /// <summary>The <c>why</c> property.</summary>
    [JsonPropertyName("why")]
    public required string Why { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(CreateChangeRequest? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Kind, other.Kind)
        && global::Hyperfluid.Equality.Equal(Sentence, other.Sentence)
        && global::Hyperfluid.Equality.Equal(Slug, other.Slug)
        && global::Hyperfluid.Equality.Equal(StartFrom, other.StartFrom)
        && global::Hyperfluid.Equality.Equal(Title, other.Title)
        && global::Hyperfluid.Equality.Equal(Why, other.Why)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Kind));
        hash.Add(global::Hyperfluid.Equality.Hash(Sentence));
        hash.Add(global::Hyperfluid.Equality.Hash(Slug));
        hash.Add(global::Hyperfluid.Equality.Hash(StartFrom));
        hash.Add(global::Hyperfluid.Equality.Hash(Title));
        hash.Add(global::Hyperfluid.Equality.Hash(Why));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

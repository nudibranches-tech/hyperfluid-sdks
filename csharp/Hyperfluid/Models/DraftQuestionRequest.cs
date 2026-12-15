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
/// "Is the barcode scanner supported?", asked in the workshop.
/// </summary>
public sealed partial record DraftQuestionRequest
{
    /// <summary>The <c>current</c> property.</summary>
    [JsonPropertyName("current")]
    public DraftSpec? Current { get; init; }

    /// <summary>
    /// Their question (at most 1000 characters).
    /// </summary>
    [JsonPropertyName("question")]
    public required string Question { get; init; }

    /// <summary>
    /// What the person needs, in their words (at most 4000 characters).
    /// </summary>
    [JsonPropertyName("sentence")]
    public required string Sentence { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(DraftQuestionRequest? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Current, other.Current)
        && global::Hyperfluid.Equality.Equal(Question, other.Question)
        && global::Hyperfluid.Equality.Equal(Sentence, other.Sentence)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Current));
        hash.Add(global::Hyperfluid.Equality.Hash(Question));
        hash.Add(global::Hyperfluid.Equality.Hash(Sentence));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>ManifestResult</c> object.</summary>
public sealed partial record ManifestResult
{
    /// <summary>
    /// Why a document is refused: a lint rule (<c>HC001</c> to <c>HC011</c>), the code the resource's own
    /// create route answers, or an access refusal (<c>forbidden</c>, <c>feature_disabled</c>).
    /// </summary>
    [JsonPropertyName("code")]
    public string? Code { get; init; }

    /// <summary>
    /// The document's position among the non-empty documents, from 0.
    /// </summary>
    [JsonPropertyName("index")]
    public required long Index { get; init; }

    /// <summary>
    /// The document's kind, when it is one of the five.
    /// </summary>
    [JsonPropertyName("kind")]
    public string? Kind { get; init; }

    /// <summary>
    /// <c>metadata.name</c>, when it is a plain name.
    /// </summary>
    [JsonPropertyName("name")]
    public string? Name { get; init; }

    /// <summary>The <c>outcome</c> property.</summary>
    [JsonPropertyName("outcome")]
    public required ManifestOutcome Outcome { get; init; }

    /// <summary>
    /// Where in the document, as a JSON pointer.
    /// </summary>
    [JsonPropertyName("pointer")]
    public string? Pointer { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(ManifestResult? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Code, other.Code)
        && global::Hyperfluid.Equality.Equal(Index, other.Index)
        && global::Hyperfluid.Equality.Equal(Kind, other.Kind)
        && global::Hyperfluid.Equality.Equal(Name, other.Name)
        && global::Hyperfluid.Equality.Equal(Outcome, other.Outcome)
        && global::Hyperfluid.Equality.Equal(Pointer, other.Pointer)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Code));
        hash.Add(global::Hyperfluid.Equality.Hash(Index));
        hash.Add(global::Hyperfluid.Equality.Hash(Kind));
        hash.Add(global::Hyperfluid.Equality.Hash(Name));
        hash.Add(global::Hyperfluid.Equality.Hash(Outcome));
        hash.Add(global::Hyperfluid.Equality.Hash(Pointer));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

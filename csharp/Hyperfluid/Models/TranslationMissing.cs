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
/// A locale key a declared language lacks, or a Term that does not say a declared language.
/// </summary>
public sealed partial record TranslationMissing
{
    /// <summary>
    /// The locale key; absent for a Term.
    /// </summary>
    [JsonPropertyName("key")]
    public string? Key { get; init; }

    /// <summary>The <c>language</c> property.</summary>
    [JsonPropertyName("language")]
    public required string Language { get; init; }

    /// <summary>
    /// The Screens whose renders show the key's text, when known.
    /// </summary>
    [JsonPropertyName("screens")]
    public required IReadOnlyList<string> Screens { get; init; }

    /// <summary>
    /// The Term id; absent for a locale key.
    /// </summary>
    [JsonPropertyName("term")]
    public string? Term { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(TranslationMissing? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Key, other.Key)
        && global::Hyperfluid.Equality.Equal(Language, other.Language)
        && global::Hyperfluid.Equality.Equal(Screens, other.Screens)
        && global::Hyperfluid.Equality.Equal(Term, other.Term)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Key));
        hash.Add(global::Hyperfluid.Equality.Hash(Language));
        hash.Add(global::Hyperfluid.Equality.Hash(Screens));
        hash.Add(global::Hyperfluid.Equality.Hash(Term));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

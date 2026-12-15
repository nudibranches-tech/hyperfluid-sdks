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
/// A word of the product (<c>v&lt;n&gt;</c>, shown V-n): what it means and how each language says it.
/// </summary>
public sealed partial record Term
{
    /// <summary>The <c>entity</c> property.</summary>
    [JsonPropertyName("entity")]
    public string? Entity { get; init; }

    /// <summary>The <c>id</c> property.</summary>
    [JsonPropertyName("id")]
    public required string Id { get; init; }

    /// <summary>The <c>means</c> property.</summary>
    [JsonPropertyName("means")]
    public string? Means { get; init; }

    /// <summary>
    /// Words never to use for it.
    /// </summary>
    [JsonPropertyName("never")]
    public IReadOnlyList<string>? Never { get; init; }

    /// <summary>
    /// The word per language code (<c>en: Batch</c>, <c>fr: Lot</c>).
    /// </summary>
    [JsonPropertyName("say")]
    public IReadOnlyDictionary<string, string>? Say { get; init; }

    /// <summary>The <c>term</c> property.</summary>
    [JsonPropertyName("term")]
    public required string TermValue { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(Term? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Entity, other.Entity)
        && global::Hyperfluid.Equality.Equal(Id, other.Id)
        && global::Hyperfluid.Equality.Equal(Means, other.Means)
        && global::Hyperfluid.Equality.Equal(Never, other.Never)
        && global::Hyperfluid.Equality.Equal(Say, other.Say)
        && global::Hyperfluid.Equality.Equal(TermValue, other.TermValue)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Entity));
        hash.Add(global::Hyperfluid.Equality.Hash(Id));
        hash.Add(global::Hyperfluid.Equality.Hash(Means));
        hash.Add(global::Hyperfluid.Equality.Hash(Never));
        hash.Add(global::Hyperfluid.Equality.Hash(Say));
        hash.Add(global::Hyperfluid.Equality.Hash(TermValue));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

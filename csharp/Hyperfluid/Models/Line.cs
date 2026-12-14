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
/// One line of the release notes, with the Change it comes from.
/// </summary>
public sealed partial record Line
{
    /// <summary>The <c>author</c> property.</summary>
    [JsonPropertyName("author")]
    public required Guid Author { get; init; }

    /// <summary>The <c>change_id</c> property.</summary>
    [JsonPropertyName("change_id")]
    public required Guid ChangeId { get; init; }

    /// <summary>
    /// <c>C-&lt;n&gt;</c>.
    /// </summary>
    [JsonPropertyName("change_number")]
    public required int ChangeNumber { get; init; }

    /// <summary>
    /// The Spec item the line is about (<c>&lt;feature&gt;/&lt;kind&gt;/&lt;id&gt;</c>); absent on a line that names no
    /// item (a Withdrawn Change, a note for users).
    /// </summary>
    [JsonPropertyName("item_key")]
    public string? ItemKey { get; init; }

    /// <summary>The <c>text</c> property.</summary>
    [JsonPropertyName("text")]
    public required string Text { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(Line? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Author, other.Author)
        && global::Hyperfluid.Equality.Equal(ChangeId, other.ChangeId)
        && global::Hyperfluid.Equality.Equal(ChangeNumber, other.ChangeNumber)
        && global::Hyperfluid.Equality.Equal(ItemKey, other.ItemKey)
        && global::Hyperfluid.Equality.Equal(Text, other.Text)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Author));
        hash.Add(global::Hyperfluid.Equality.Hash(ChangeId));
        hash.Add(global::Hyperfluid.Equality.Hash(ChangeNumber));
        hash.Add(global::Hyperfluid.Equality.Hash(ItemKey));
        hash.Add(global::Hyperfluid.Equality.Hash(Text));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

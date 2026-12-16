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
/// The Style of a catalog. <c>revision</c> 0 means no row yet: the first write creates it.
/// </summary>
public sealed partial record CatalogStyle
{
    /// <summary>The <c>can_edit_style</c> property.</summary>
    [JsonPropertyName("can_edit_style")]
    public required bool CanEditStyle { get; init; }

    /// <summary>The <c>can_name_editors</c> property.</summary>
    [JsonPropertyName("can_name_editors")]
    public required bool CanNameEditors { get; init; }

    /// <summary>The <c>contrast</c> property.</summary>
    [JsonPropertyName("contrast")]
    public required ContrastReport Contrast { get; init; }

    /// <summary>The <c>contrast_pairs</c> property.</summary>
    [JsonPropertyName("contrast_pairs")]
    public required IReadOnlyList<ContrastPair> ContrastPairs { get; init; }

    /// <summary>The <c>defaults</c> property.</summary>
    [JsonPropertyName("defaults")]
    public required StyleDefaults Defaults { get; init; }

    /// <summary>The <c>draft</c> property.</summary>
    [JsonPropertyName("draft")]
    public StyleDraft? Draft { get; init; }

    /// <summary>The <c>editors</c> property.</summary>
    [JsonPropertyName("editors")]
    public required StyleEditors Editors { get; init; }

    /// <summary>The <c>fonts</c> property.</summary>
    [JsonPropertyName("fonts")]
    public required IReadOnlyList<FontOption> Fonts { get; init; }

    /// <summary>The <c>published</c> property.</summary>
    [JsonPropertyName("published")]
    public StyleVersionSummary? Published { get; init; }

    /// <summary>The <c>revision</c> property.</summary>
    [JsonPropertyName("revision")]
    public required int Revision { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(CatalogStyle? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(CanEditStyle, other.CanEditStyle)
        && global::Hyperfluid.Equality.Equal(CanNameEditors, other.CanNameEditors)
        && global::Hyperfluid.Equality.Equal(Contrast, other.Contrast)
        && global::Hyperfluid.Equality.Equal(ContrastPairs, other.ContrastPairs)
        && global::Hyperfluid.Equality.Equal(Defaults, other.Defaults)
        && global::Hyperfluid.Equality.Equal(Draft, other.Draft)
        && global::Hyperfluid.Equality.Equal(Editors, other.Editors)
        && global::Hyperfluid.Equality.Equal(Fonts, other.Fonts)
        && global::Hyperfluid.Equality.Equal(Published, other.Published)
        && global::Hyperfluid.Equality.Equal(Revision, other.Revision)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(CanEditStyle));
        hash.Add(global::Hyperfluid.Equality.Hash(CanNameEditors));
        hash.Add(global::Hyperfluid.Equality.Hash(Contrast));
        hash.Add(global::Hyperfluid.Equality.Hash(ContrastPairs));
        hash.Add(global::Hyperfluid.Equality.Hash(Defaults));
        hash.Add(global::Hyperfluid.Equality.Hash(Draft));
        hash.Add(global::Hyperfluid.Equality.Hash(Editors));
        hash.Add(global::Hyperfluid.Equality.Hash(Fonts));
        hash.Add(global::Hyperfluid.Equality.Hash(Published));
        hash.Add(global::Hyperfluid.Equality.Hash(Revision));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>FilePreview</c> object.</summary>
public sealed partial record FilePreview
{
    /// <summary>The <c>format</c> property.</summary>
    [JsonPropertyName("format")]
    public required ImportFileFormat Format { get; init; }

    /// <summary>
    /// CSV only: the delimiter used — the one sent, or the one guessed.
    /// </summary>
    [JsonPropertyName("separator")]
    public string? Separator { get; init; }

    /// <summary>
    /// One entry per worksheet, in workbook order; a single entry, with no
    /// name, for a CSV.
    /// </summary>
    [JsonPropertyName("sheets")]
    public required IReadOnlyList<SheetPreview> Sheets { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(FilePreview? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Format, other.Format)
        && global::Hyperfluid.Equality.Equal(Separator, other.Separator)
        && global::Hyperfluid.Equality.Equal(Sheets, other.Sheets)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Format));
        hash.Add(global::Hyperfluid.Equality.Hash(Separator));
        hash.Add(global::Hyperfluid.Equality.Hash(Sheets));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

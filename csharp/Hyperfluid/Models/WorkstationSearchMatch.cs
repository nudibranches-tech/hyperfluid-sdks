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
/// One line that matched.
/// </summary>
public sealed partial record WorkstationSearchMatch
{
    /// <summary>
    /// 1-based BYTE offset of the first match in the line (git's <c>--column</c>);
    /// the client converts it for display.
    /// </summary>
    [JsonPropertyName("column")]
    public required int Column { get; init; }

    /// <summary>
    /// 1-based line number.
    /// </summary>
    [JsonPropertyName("line")]
    public required int Line { get; init; }

    /// <summary>
    /// Repo-relative path of the file.
    /// </summary>
    [JsonPropertyName("path")]
    public required string Path { get; init; }

    /// <summary>
    /// The line, cut to 300 characters, without its line break.
    /// </summary>
    [JsonPropertyName("preview")]
    public required string Preview { get; init; }

    /// <summary>
    /// The line was longer than the preview.
    /// </summary>
    [JsonPropertyName("preview_truncated")]
    public required bool PreviewTruncated { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(WorkstationSearchMatch? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Column, other.Column)
        && global::Hyperfluid.Equality.Equal(Line, other.Line)
        && global::Hyperfluid.Equality.Equal(Path, other.Path)
        && global::Hyperfluid.Equality.Equal(Preview, other.Preview)
        && global::Hyperfluid.Equality.Equal(PreviewTruncated, other.PreviewTruncated)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Column));
        hash.Add(global::Hyperfluid.Equality.Hash(Line));
        hash.Add(global::Hyperfluid.Equality.Hash(Path));
        hash.Add(global::Hyperfluid.Equality.Hash(Preview));
        hash.Add(global::Hyperfluid.Equality.Hash(PreviewTruncated));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

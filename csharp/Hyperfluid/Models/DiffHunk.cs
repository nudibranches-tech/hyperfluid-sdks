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
/// A run of changed lines with their context.
/// </summary>
public sealed partial record DiffHunk
{
    /// <summary>The <c>lines</c> property.</summary>
    [JsonPropertyName("lines")]
    public required IReadOnlyList<DiffLine> Lines { get; init; }

    /// <summary>The <c>new_lines</c> property.</summary>
    [JsonPropertyName("new_lines")]
    public required int NewLines { get; init; }

    /// <summary>The <c>new_start</c> property.</summary>
    [JsonPropertyName("new_start")]
    public required int NewStart { get; init; }

    /// <summary>The <c>old_lines</c> property.</summary>
    [JsonPropertyName("old_lines")]
    public required int OldLines { get; init; }

    /// <summary>
    /// The first line of the hunk on each side, from 1 (0 when that side is empty).
    /// </summary>
    [JsonPropertyName("old_start")]
    public required int OldStart { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(DiffHunk? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Lines, other.Lines)
        && global::Hyperfluid.Equality.Equal(NewLines, other.NewLines)
        && global::Hyperfluid.Equality.Equal(NewStart, other.NewStart)
        && global::Hyperfluid.Equality.Equal(OldLines, other.OldLines)
        && global::Hyperfluid.Equality.Equal(OldStart, other.OldStart)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Lines));
        hash.Add(global::Hyperfluid.Equality.Hash(NewLines));
        hash.Add(global::Hyperfluid.Equality.Hash(NewStart));
        hash.Add(global::Hyperfluid.Equality.Hash(OldLines));
        hash.Add(global::Hyperfluid.Equality.Hash(OldStart));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

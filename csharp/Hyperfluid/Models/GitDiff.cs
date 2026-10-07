// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>GitDiff</c> object.</summary>
public sealed partial record GitDiff
{
    /// <summary>
    /// True when the working tree has no changes.
    /// </summary>
    [JsonPropertyName("clean")]
    public required bool Clean { get; init; }

    /// <summary>
    /// Full <c>git diff</c> (unstaged working-tree changes), capped.
    /// </summary>
    [JsonPropertyName("diff")]
    public required string Diff { get; init; }

    /// <summary>The <c>files</c> property.</summary>
    [JsonPropertyName("files")]
    public required IReadOnlyList<GitFileStatus> Files { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(GitDiff? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Clean, other.Clean)
        && global::Hyperfluid.Equality.Equal(Diff, other.Diff)
        && global::Hyperfluid.Equality.Equal(Files, other.Files)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Clean));
        hash.Add(global::Hyperfluid.Equality.Hash(Diff));
        hash.Add(global::Hyperfluid.Equality.Hash(Files));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

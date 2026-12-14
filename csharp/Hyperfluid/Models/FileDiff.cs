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
/// One file of a comparison, line by line.
/// </summary>
public sealed partial record FileDiff
{
    /// <summary>The <c>additions</c> property.</summary>
    [JsonPropertyName("additions")]
    public required int Additions { get; init; }

    /// <summary>The <c>base</c> property.</summary>
    [JsonPropertyName("base")]
    public string? Base { get; init; }

    /// <summary>The <c>deletions</c> property.</summary>
    [JsonPropertyName("deletions")]
    public required int Deletions { get; init; }

    /// <summary>The <c>head</c> property.</summary>
    [JsonPropertyName("head")]
    public required string Head { get; init; }

    /// <summary>The <c>hunks</c> property.</summary>
    [JsonPropertyName("hunks")]
    public required IReadOnlyList<DiffHunk> Hunks { get; init; }

    /// <summary>The <c>path</c> property.</summary>
    [JsonPropertyName("path")]
    public required string Path { get; init; }

    /// <summary>The <c>status</c> property.</summary>
    [JsonPropertyName("status")]
    public required CodeFileStatus Status { get; init; }

    /// <summary>The <c>unreadable</c> property.</summary>
    [JsonPropertyName("unreadable")]
    public CodeUnreadable? Unreadable { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(FileDiff? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Additions, other.Additions)
        && global::Hyperfluid.Equality.Equal(Base, other.Base)
        && global::Hyperfluid.Equality.Equal(Deletions, other.Deletions)
        && global::Hyperfluid.Equality.Equal(Head, other.Head)
        && global::Hyperfluid.Equality.Equal(Hunks, other.Hunks)
        && global::Hyperfluid.Equality.Equal(Path, other.Path)
        && global::Hyperfluid.Equality.Equal(Status, other.Status)
        && global::Hyperfluid.Equality.Equal(Unreadable, other.Unreadable)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Additions));
        hash.Add(global::Hyperfluid.Equality.Hash(Base));
        hash.Add(global::Hyperfluid.Equality.Hash(Deletions));
        hash.Add(global::Hyperfluid.Equality.Hash(Head));
        hash.Add(global::Hyperfluid.Equality.Hash(Hunks));
        hash.Add(global::Hyperfluid.Equality.Hash(Path));
        hash.Add(global::Hyperfluid.Equality.Hash(Status));
        hash.Add(global::Hyperfluid.Equality.Hash(Unreadable));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

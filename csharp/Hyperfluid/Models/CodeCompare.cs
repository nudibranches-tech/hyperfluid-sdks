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
/// What <c>head</c> brings over <c>base</c> in a product's directory: its commits and the files they change.
/// </summary>
public sealed partial record CodeCompare
{
    /// <summary>
    /// Commits of <c>head</c> that <c>base</c> lacks.
    /// </summary>
    [JsonPropertyName("ahead")]
    public required int Ahead { get; init; }

    /// <summary>
    /// The commit compared from; <c>None</c> for a repository's first commit, which has no parent.
    /// </summary>
    [JsonPropertyName("base")]
    public string? Base { get; init; }

    /// <summary>
    /// Commits of <c>base</c> that <c>head</c> lacks.
    /// </summary>
    [JsonPropertyName("behind")]
    public required int Behind { get; init; }

    /// <summary>
    /// The newest first.
    /// </summary>
    [JsonPropertyName("commits")]
    public required IReadOnlyList<CodeCommit> Commits { get; init; }

    /// <summary>
    /// The files under the product's directory, in path order.
    /// </summary>
    [JsonPropertyName("files")]
    public required IReadOnlyList<CodeFileChange> Files { get; init; }

    /// <summary>The <c>head</c> property.</summary>
    [JsonPropertyName("head")]
    public required string Head { get; init; }

    /// <summary>
    /// The product's directory in the repository; empty at its root.
    /// </summary>
    [JsonPropertyName("root")]
    public required string Root { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(CodeCompare? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Ahead, other.Ahead)
        && global::Hyperfluid.Equality.Equal(Base, other.Base)
        && global::Hyperfluid.Equality.Equal(Behind, other.Behind)
        && global::Hyperfluid.Equality.Equal(Commits, other.Commits)
        && global::Hyperfluid.Equality.Equal(Files, other.Files)
        && global::Hyperfluid.Equality.Equal(Head, other.Head)
        && global::Hyperfluid.Equality.Equal(Root, other.Root)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Ahead));
        hash.Add(global::Hyperfluid.Equality.Hash(Base));
        hash.Add(global::Hyperfluid.Equality.Hash(Behind));
        hash.Add(global::Hyperfluid.Equality.Hash(Commits));
        hash.Add(global::Hyperfluid.Equality.Hash(Files));
        hash.Add(global::Hyperfluid.Equality.Hash(Head));
        hash.Add(global::Hyperfluid.Equality.Hash(Root));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

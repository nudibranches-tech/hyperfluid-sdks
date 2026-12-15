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
/// The files of a product's directory at a commit.
/// </summary>
public sealed partial record CodeTree
{
    /// <summary>
    /// In path order.
    /// </summary>
    [JsonPropertyName("files")]
    public required IReadOnlyList<CodeTreeFile> Files { get; init; }

    /// <summary>
    /// What was asked: a branch or a commit.
    /// </summary>
    [JsonPropertyName("rev")]
    public required string Rev { get; init; }

    /// <summary>The <c>root</c> property.</summary>
    [JsonPropertyName("root")]
    public required string Root { get; init; }

    /// <summary>
    /// The commit it named.
    /// </summary>
    [JsonPropertyName("sha")]
    public required string Sha { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(CodeTree? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Files, other.Files)
        && global::Hyperfluid.Equality.Equal(Rev, other.Rev)
        && global::Hyperfluid.Equality.Equal(Root, other.Root)
        && global::Hyperfluid.Equality.Equal(Sha, other.Sha)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Files));
        hash.Add(global::Hyperfluid.Equality.Hash(Rev));
        hash.Add(global::Hyperfluid.Equality.Hash(Root));
        hash.Add(global::Hyperfluid.Equality.Hash(Sha));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

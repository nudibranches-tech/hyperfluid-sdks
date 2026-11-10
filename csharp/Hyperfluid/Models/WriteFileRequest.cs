// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>WriteFileRequest</c> object.</summary>
public sealed partial record WriteFileRequest
{
    /// <summary>
    /// Hash the client loaded. The write is rejected with 409 if the on-disk file
    /// has diverged since (the agent or terminal edited it). Omit to force-write.
    /// </summary>
    [JsonPropertyName("base_hash")]
    public string? BaseHash { get; init; }

    /// <summary>The <c>content</c> property.</summary>
    [JsonPropertyName("content")]
    public required string Content { get; init; }

    /// <summary>
    /// Create a NEW file: the write is rejected with 409 when anything already
    /// exists at <c>path</c>, so "new file" in the tree can never clobber a file the
    /// listing does not show (an ignored <c>.env</c>, say).
    /// </summary>
    [JsonPropertyName("create_only")]
    public bool? CreateOnly { get; init; }

    /// <summary>The <c>path</c> property.</summary>
    [JsonPropertyName("path")]
    public required string Path { get; init; }

    /// <summary>
    /// Clone directory of the repository <c>path</c> is relative to. Absent = the
    /// primary repository.
    /// </summary>
    [JsonPropertyName("repo")]
    public string? Repo { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(WriteFileRequest? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(BaseHash, other.BaseHash)
        && global::Hyperfluid.Equality.Equal(Content, other.Content)
        && global::Hyperfluid.Equality.Equal(CreateOnly, other.CreateOnly)
        && global::Hyperfluid.Equality.Equal(Path, other.Path)
        && global::Hyperfluid.Equality.Equal(Repo, other.Repo)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(BaseHash));
        hash.Add(global::Hyperfluid.Equality.Hash(Content));
        hash.Add(global::Hyperfluid.Equality.Hash(CreateOnly));
        hash.Add(global::Hyperfluid.Equality.Hash(Path));
        hash.Add(global::Hyperfluid.Equality.Hash(Repo));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

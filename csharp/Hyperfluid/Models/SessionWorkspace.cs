// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>SessionWorkspace</c> object.</summary>
public sealed partial record SessionWorkspace
{
    /// <summary>The <c>branch</c> property.</summary>
    [JsonPropertyName("branch")]
    public required string Branch { get; init; }

    /// <summary>The <c>directory</c> property.</summary>
    [JsonPropertyName("directory")]
    public required string Directory { get; init; }

    /// <summary>The <c>repo</c> property.</summary>
    [JsonPropertyName("repo")]
    public required string Repo { get; init; }

    /// <summary>The <c>worktree</c> property.</summary>
    [JsonPropertyName("worktree")]
    public required bool Worktree { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(SessionWorkspace? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Branch, other.Branch)
        && global::Hyperfluid.Equality.Equal(Directory, other.Directory)
        && global::Hyperfluid.Equality.Equal(Repo, other.Repo)
        && global::Hyperfluid.Equality.Equal(Worktree, other.Worktree)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Branch));
        hash.Add(global::Hyperfluid.Equality.Hash(Directory));
        hash.Add(global::Hyperfluid.Equality.Hash(Repo));
        hash.Add(global::Hyperfluid.Equality.Hash(Worktree));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

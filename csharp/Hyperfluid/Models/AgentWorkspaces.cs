// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>AgentWorkspaces</c> object.</summary>
public sealed partial record AgentWorkspaces
{
    /// <summary>The <c>branches</c> property.</summary>
    [JsonPropertyName("branches")]
    public required IReadOnlyList<string> Branches { get; init; }

    /// <summary>The <c>current_branch</c> property.</summary>
    [JsonPropertyName("current_branch")]
    public required string CurrentBranch { get; init; }

    /// <summary>The <c>worktrees</c> property.</summary>
    [JsonPropertyName("worktrees")]
    public required IReadOnlyList<AgentWorktree> Worktrees { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(AgentWorkspaces? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Branches, other.Branches)
        && global::Hyperfluid.Equality.Equal(CurrentBranch, other.CurrentBranch)
        && global::Hyperfluid.Equality.Equal(Worktrees, other.Worktrees)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Branches));
        hash.Add(global::Hyperfluid.Equality.Hash(CurrentBranch));
        hash.Add(global::Hyperfluid.Equality.Hash(Worktrees));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

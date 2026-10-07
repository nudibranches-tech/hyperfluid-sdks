// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>AgentWorktree</c> object.</summary>
public sealed partial record AgentWorktree
{
    /// <summary>The <c>branch</c> property.</summary>
    [JsonPropertyName("branch")]
    public required string Branch { get; init; }

    /// <summary>The <c>is_main</c> property.</summary>
    [JsonPropertyName("is_main")]
    public required bool IsMain { get; init; }

    /// <summary>The <c>path</c> property.</summary>
    [JsonPropertyName("path")]
    public required string Path { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(AgentWorktree? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Branch, other.Branch)
        && global::Hyperfluid.Equality.Equal(IsMain, other.IsMain)
        && global::Hyperfluid.Equality.Equal(Path, other.Path)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Branch));
        hash.Add(global::Hyperfluid.Equality.Hash(IsMain));
        hash.Add(global::Hyperfluid.Equality.Hash(Path));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

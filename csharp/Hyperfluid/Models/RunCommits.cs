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
/// A range of commits of a branch, <c>base</c> excluded.
/// </summary>
public sealed partial record RunCommits
{
    /// <summary>The <c>base</c> property.</summary>
    [JsonPropertyName("base")]
    public required string Base { get; init; }

    /// <summary>The <c>head</c> property.</summary>
    [JsonPropertyName("head")]
    public required string Head { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(RunCommits? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Base, other.Base)
        && global::Hyperfluid.Equality.Equal(Head, other.Head)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Base));
        hash.Add(global::Hyperfluid.Equality.Hash(Head));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

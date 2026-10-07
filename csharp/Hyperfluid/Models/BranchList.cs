// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>BranchList</c> object.</summary>
public sealed partial record BranchList
{
    /// <summary>
    /// All local branches, current included.
    /// </summary>
    [JsonPropertyName("branches")]
    public required IReadOnlyList<string> Branches { get; init; }

    /// <summary>
    /// The currently checked-out branch.
    /// </summary>
    [JsonPropertyName("current")]
    public required string Current { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(BranchList? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Branches, other.Branches)
        && global::Hyperfluid.Equality.Equal(Current, other.Current)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Branches));
        hash.Add(global::Hyperfluid.Equality.Hash(Current));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

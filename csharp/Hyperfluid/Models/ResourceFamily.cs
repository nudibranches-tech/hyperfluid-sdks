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
/// One node of the resource hierarchy: a family and the family it nests under.
/// </summary>
public sealed partial record ResourceFamily
{
    /// <summary>
    /// Family key, e.g. <c>secret</c>, <c>data_dock</c>, <c>bucket</c>.
    /// </summary>
    [JsonPropertyName("family")]
    public required string Family { get; init; }

    /// <summary>
    /// The family this one nests under (ancestor grants cascade down), or <c>null</c>
    /// for a root / org-scoped family.
    /// </summary>
    [JsonPropertyName("parent")]
    public string? Parent { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(ResourceFamily? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Family, other.Family)
        && global::Hyperfluid.Equality.Equal(Parent, other.Parent)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Family));
        hash.Add(global::Hyperfluid.Equality.Hash(Parent));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

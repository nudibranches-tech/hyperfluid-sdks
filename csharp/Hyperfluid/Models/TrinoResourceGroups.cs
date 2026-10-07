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
/// Resource groups and the ordered selectors that assign queries to them.
/// </summary>
public sealed partial record TrinoResourceGroups
{
    /// <summary>
    /// Groups, addressed by dotted path. A group whose name contains a dot
    /// declares its parent: <c>global.batch</c> is a sub-group of <c>global</c>.
    /// </summary>
    [JsonPropertyName("groups")]
    public IReadOnlyList<TrinoResourceGroup>? Groups { get; init; }

    /// <summary>
    /// Selectors, in evaluation order. Trino takes the first that matches, so
    /// this order is the configuration and must be preserved verbatim.
    /// </summary>
    [JsonPropertyName("selectors")]
    public IReadOnlyList<TrinoResourceGroupSelector>? Selectors { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(TrinoResourceGroups? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Groups, other.Groups)
        && global::Hyperfluid.Equality.Equal(Selectors, other.Selectors)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Groups));
        hash.Add(global::Hyperfluid.Equality.Hash(Selectors));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

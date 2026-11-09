// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>RuleConditions</c> object.</summary>
public sealed partial record RuleConditions
{
    /// <summary>The <c>findings</c> property.</summary>
    [JsonPropertyName("findings")]
    public FindingFilter? Findings { get; init; }

    /// <summary>
    /// At least this many findings must count (default 1).
    /// </summary>
    [JsonPropertyName("min_matches")]
    public int? MinMatches { get; init; }

    /// <summary>The <c>network</c> property.</summary>
    [JsonPropertyName("network")]
    public NetworkCondition? Network { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(RuleConditions? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Findings, other.Findings)
        && global::Hyperfluid.Equality.Equal(MinMatches, other.MinMatches)
        && global::Hyperfluid.Equality.Equal(Network, other.Network)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Findings));
        hash.Add(global::Hyperfluid.Equality.Hash(MinMatches));
        hash.Add(global::Hyperfluid.Equality.Hash(Network));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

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
/// Whether the caller may exercise one verb on a table, and why not.
/// </summary>
public sealed partial record DataVerbDecision
{
    /// <summary>The <c>allowed</c> property.</summary>
    [JsonPropertyName("allowed")]
    public required bool Allowed { get; init; }

    /// <summary>The <c>reasons</c> property.</summary>
    [JsonPropertyName("reasons")]
    public required IReadOnlyList<RefusalReason> Reasons { get; init; }

    /// <summary>The <c>verb</c> property.</summary>
    [JsonPropertyName("verb")]
    public required DataVerb Verb { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(DataVerbDecision? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Allowed, other.Allowed)
        && global::Hyperfluid.Equality.Equal(Reasons, other.Reasons)
        && global::Hyperfluid.Equality.Equal(Verb, other.Verb)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Allowed));
        hash.Add(global::Hyperfluid.Equality.Hash(Reasons));
        hash.Add(global::Hyperfluid.Equality.Hash(Verb));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

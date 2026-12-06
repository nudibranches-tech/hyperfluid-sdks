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
/// Why the viewer may decide.
/// </summary>
public sealed partial record EligibilityBasis
{
    /// <summary>
    /// What the viewer must hold to decide this request.
    /// </summary>
    [JsonPropertyName("keys")]
    public required IReadOnlyList<string> Keys { get; init; }

    /// <summary>
    /// The viewer holds all of it with no end.
    /// </summary>
    [JsonPropertyName("permanent")]
    public required bool Permanent { get; init; }

    /// <summary>The <c>via</c> property.</summary>
    [JsonPropertyName("via")]
    public required IReadOnlyList<EligibilitySource> Via { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(EligibilityBasis? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Keys, other.Keys)
        && global::Hyperfluid.Equality.Equal(Permanent, other.Permanent)
        && global::Hyperfluid.Equality.Equal(Via, other.Via)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Keys));
        hash.Add(global::Hyperfluid.Equality.Hash(Permanent));
        hash.Add(global::Hyperfluid.Equality.Hash(Via));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

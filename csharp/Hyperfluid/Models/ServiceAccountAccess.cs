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
/// The access of a service account (ADR-0077 cycle 2, B14).
/// </summary>
public sealed partial record ServiceAccountAccess
{
    /// <summary>
    /// Members who can use the account's credentials or change it.
    /// </summary>
    [JsonPropertyName("can_act_as")]
    public required IReadOnlyList<PersonRef> CanActAs { get; init; }

    /// <summary>
    /// Lines in environments the reader cannot read, counted and never listed.
    /// </summary>
    [JsonPropertyName("hidden_lines")]
    public required int HiddenLines { get; init; }

    /// <summary>The <c>lines</c> property.</summary>
    [JsonPropertyName("lines")]
    public required IReadOnlyList<AccessLine> Lines { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(ServiceAccountAccess? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(CanActAs, other.CanActAs)
        && global::Hyperfluid.Equality.Equal(HiddenLines, other.HiddenLines)
        && global::Hyperfluid.Equality.Equal(Lines, other.Lines)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(CanActAs));
        hash.Add(global::Hyperfluid.Equality.Hash(HiddenLines));
        hash.Add(global::Hyperfluid.Equality.Hash(Lines));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

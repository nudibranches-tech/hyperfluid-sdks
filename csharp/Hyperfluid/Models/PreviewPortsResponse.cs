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
/// Declared ports first, in their configured order, then detected-only ports
/// ascending. The picker defaults to the first entry, so this ordering is part
/// of the contract.
/// </summary>
public sealed partial record PreviewPortsResponse
{
    /// <summary>The <c>ports</c> property.</summary>
    [JsonPropertyName("ports")]
    public required IReadOnlyList<PreviewPort> Ports { get; init; }

    /// <summary>The <c>skipped</c> property.</summary>
    [JsonPropertyName("skipped")]
    public required IReadOnlyList<SkippedPreviewPort> Skipped { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(PreviewPortsResponse? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Ports, other.Ports)
        && global::Hyperfluid.Equality.Equal(Skipped, other.Skipped)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Ports));
        hash.Add(global::Hyperfluid.Equality.Hash(Skipped));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

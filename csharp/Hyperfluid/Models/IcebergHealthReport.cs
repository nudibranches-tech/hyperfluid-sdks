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
/// The health list, plus the verdict of the catalog as a whole.
/// </summary>
public sealed partial record IcebergHealthReport
{
    /// <summary>The <c>summary</c> property.</summary>
    [JsonPropertyName("summary")]
    public required IcebergHealthSummary Summary { get; init; }

    /// <summary>
    /// Worst first, then stalest — the order someone reading top-down wants.
    /// </summary>
    [JsonPropertyName("tables")]
    public required IReadOnlyList<IcebergTableHealth> Tables { get; init; }

    /// <summary>The <c>thresholds</c> property.</summary>
    [JsonPropertyName("thresholds")]
    public required HealthThresholds Thresholds { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(IcebergHealthReport? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Summary, other.Summary)
        && global::Hyperfluid.Equality.Equal(Tables, other.Tables)
        && global::Hyperfluid.Equality.Equal(Thresholds, other.Thresholds)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Summary));
        hash.Add(global::Hyperfluid.Equality.Hash(Tables));
        hash.Add(global::Hyperfluid.Equality.Hash(Thresholds));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>VerdictEvidenceCatalogueSweepVariant</c> object.</summary>
public sealed partial record VerdictEvidenceCatalogueSweepVariant
{
    /// <summary>
    /// Mean distinct tables per ten-minute window over the previous seven
    /// days (0 when the account has no history).
    /// </summary>
    [JsonPropertyName("baseline")]
    public required double Baseline { get; init; }

    /// <summary>
    /// Distinct tables touched inside the window.
    /// </summary>
    [JsonPropertyName("distinct_tables")]
    public required int DistinctTables { get; init; }

    /// <summary>The <c>rule</c> property.</summary>
    [JsonPropertyName("rule")]
    public string Rule { get; init; } = "catalogue_sweep";

    /// <summary>
    /// <c>max(sweep_floor, ceil(sweep_factor × baseline))</c>.
    /// </summary>
    [JsonPropertyName("threshold")]
    public required int Threshold { get; init; }

    /// <summary>The <c>window_end</c> property.</summary>
    [JsonPropertyName("window_end")]
    public required DateTimeOffset WindowEnd { get; init; }

    /// <summary>The <c>window_start</c> property.</summary>
    [JsonPropertyName("window_start")]
    public required DateTimeOffset WindowStart { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(VerdictEvidenceCatalogueSweepVariant? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Baseline, other.Baseline)
        && global::Hyperfluid.Equality.Equal(DistinctTables, other.DistinctTables)
        && global::Hyperfluid.Equality.Equal(Rule, other.Rule)
        && global::Hyperfluid.Equality.Equal(Threshold, other.Threshold)
        && global::Hyperfluid.Equality.Equal(WindowEnd, other.WindowEnd)
        && global::Hyperfluid.Equality.Equal(WindowStart, other.WindowStart)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Baseline));
        hash.Add(global::Hyperfluid.Equality.Hash(DistinctTables));
        hash.Add(global::Hyperfluid.Equality.Hash(Rule));
        hash.Add(global::Hyperfluid.Equality.Hash(Threshold));
        hash.Add(global::Hyperfluid.Equality.Hash(WindowEnd));
        hash.Add(global::Hyperfluid.Equality.Hash(WindowStart));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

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
/// Which findings count. A finding counts when it passes every filter set.
/// </summary>
public sealed partial record FindingFilter
{
    /// <summary>
    /// The finding has at least one of these classes.
    /// </summary>
    [JsonPropertyName("classes_any")]
    public IReadOnlyList<RiskClass>? ClassesAny { get; init; }

    /// <summary>
    /// Only findings a fixed version exists for.
    /// </summary>
    [JsonPropertyName("fixable_only")]
    public bool? FixableOnly { get; init; }

    /// <summary>
    /// Only known-exploited (CISA KEV) findings.
    /// </summary>
    [JsonPropertyName("kev_only")]
    public bool? KevOnly { get; init; }

    /// <summary>
    /// CVSS base score at least this (0–10).
    /// </summary>
    [JsonPropertyName("min_cvss")]
    public double? MinCvss { get; init; }

    /// <summary>
    /// EPSS probability at least this (0–1).
    /// </summary>
    [JsonPropertyName("min_epss")]
    public double? MinEpss { get; init; }

    /// <summary>The <c>min_severity</c> property.</summary>
    [JsonPropertyName("min_severity")]
    public Severity? MinSeverity { get; init; }

    /// <summary>
    /// Only findings published more than this many days ago (the fix SLA).
    /// </summary>
    [JsonPropertyName("older_than_days")]
    public int? OlderThanDays { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(FindingFilter? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(ClassesAny, other.ClassesAny)
        && global::Hyperfluid.Equality.Equal(FixableOnly, other.FixableOnly)
        && global::Hyperfluid.Equality.Equal(KevOnly, other.KevOnly)
        && global::Hyperfluid.Equality.Equal(MinCvss, other.MinCvss)
        && global::Hyperfluid.Equality.Equal(MinEpss, other.MinEpss)
        && global::Hyperfluid.Equality.Equal(MinSeverity, other.MinSeverity)
        && global::Hyperfluid.Equality.Equal(OlderThanDays, other.OlderThanDays)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(ClassesAny));
        hash.Add(global::Hyperfluid.Equality.Hash(FixableOnly));
        hash.Add(global::Hyperfluid.Equality.Hash(KevOnly));
        hash.Add(global::Hyperfluid.Equality.Hash(MinCvss));
        hash.Add(global::Hyperfluid.Equality.Hash(MinEpss));
        hash.Add(global::Hyperfluid.Equality.Hash(MinSeverity));
        hash.Add(global::Hyperfluid.Equality.Hash(OlderThanDays));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

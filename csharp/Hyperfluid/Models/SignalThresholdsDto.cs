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
/// One signal's effective thresholds. <c>*_is_override</c> tells the UI whether it
/// is showing a platform default or the org's own value, so "reset to default"
/// can be offered only when it means something.
/// </summary>
public sealed partial record SignalThresholdsDto
{
    /// <summary>The <c>critical_is_override</c> property.</summary>
    [JsonPropertyName("critical_is_override")]
    public required bool CriticalIsOverride { get; init; }

    /// <summary>The <c>critical_pct</c> property.</summary>
    [JsonPropertyName("critical_pct")]
    public required int CriticalPct { get; init; }

    /// <summary>
    /// <c>pvc_disk</c> | <c>bucket_quota</c> | <c>storage_limit</c>. <c>cfs_throttling</c> never appears here — its
    /// threshold is fixed platform-wide (see <c>AlertSignal::is_overridable</c>).
    /// </summary>
    [JsonPropertyName("signal")]
    public required string Signal { get; init; }

    /// <summary>The <c>warning_is_override</c> property.</summary>
    [JsonPropertyName("warning_is_override")]
    public required bool WarningIsOverride { get; init; }

    /// <summary>The <c>warning_pct</c> property.</summary>
    [JsonPropertyName("warning_pct")]
    public required int WarningPct { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(SignalThresholdsDto? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(CriticalIsOverride, other.CriticalIsOverride)
        && global::Hyperfluid.Equality.Equal(CriticalPct, other.CriticalPct)
        && global::Hyperfluid.Equality.Equal(Signal, other.Signal)
        && global::Hyperfluid.Equality.Equal(WarningIsOverride, other.WarningIsOverride)
        && global::Hyperfluid.Equality.Equal(WarningPct, other.WarningPct)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(CriticalIsOverride));
        hash.Add(global::Hyperfluid.Equality.Hash(CriticalPct));
        hash.Add(global::Hyperfluid.Equality.Hash(Signal));
        hash.Add(global::Hyperfluid.Equality.Hash(WarningIsOverride));
        hash.Add(global::Hyperfluid.Equality.Hash(WarningPct));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

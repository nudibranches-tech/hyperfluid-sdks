// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>MapBadge</c> object.</summary>
public sealed partial record MapBadge
{
    /// <summary>The <c>critical</c> property.</summary>
    [JsonPropertyName("critical")]
    public required int Critical { get; init; }

    /// <summary>The <c>exposed</c> property.</summary>
    [JsonPropertyName("exposed")]
    public required bool Exposed { get; init; }

    /// <summary>The <c>fixable</c> property.</summary>
    [JsonPropertyName("fixable")]
    public required int Fixable { get; init; }

    /// <summary>
    /// <c>FixableCounts.high</c> — fixable findings that are specifically
    /// HIGH-severity, mirroring how <c>high</c> above is "high-severity,
    /// fixable or not" and <c>fixable</c> above is "fixable, any severity". Lets
    /// the map badge show "N fixable highs" without deriving it client-side.
    /// </summary>
    [JsonPropertyName("fixable_high")]
    public required int FixableHigh { get; init; }

    /// <summary>The <c>high</c> property.</summary>
    [JsonPropertyName("high")]
    public required int High { get; init; }

    /// <summary>The <c>kind</c> property.</summary>
    [JsonPropertyName("kind")]
    public required WorkloadKind Kind { get; init; }

    /// <summary>The <c>name</c> property.</summary>
    [JsonPropertyName("name")]
    public required string Name { get; init; }

    /// <summary>The <c>scan_state</c> property.</summary>
    [JsonPropertyName("scan_state")]
    public required ScanState ScanState { get; init; }

    /// <summary>The <c>severity_max</c> property.</summary>
    [JsonPropertyName("severity_max")]
    public string? SeverityMax { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(MapBadge? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Critical, other.Critical)
        && global::Hyperfluid.Equality.Equal(Exposed, other.Exposed)
        && global::Hyperfluid.Equality.Equal(Fixable, other.Fixable)
        && global::Hyperfluid.Equality.Equal(FixableHigh, other.FixableHigh)
        && global::Hyperfluid.Equality.Equal(High, other.High)
        && global::Hyperfluid.Equality.Equal(Kind, other.Kind)
        && global::Hyperfluid.Equality.Equal(Name, other.Name)
        && global::Hyperfluid.Equality.Equal(ScanState, other.ScanState)
        && global::Hyperfluid.Equality.Equal(SeverityMax, other.SeverityMax)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Critical));
        hash.Add(global::Hyperfluid.Equality.Hash(Exposed));
        hash.Add(global::Hyperfluid.Equality.Hash(Fixable));
        hash.Add(global::Hyperfluid.Equality.Hash(FixableHigh));
        hash.Add(global::Hyperfluid.Equality.Hash(High));
        hash.Add(global::Hyperfluid.Equality.Hash(Kind));
        hash.Add(global::Hyperfluid.Equality.Hash(Name));
        hash.Add(global::Hyperfluid.Equality.Hash(ScanState));
        hash.Add(global::Hyperfluid.Equality.Hash(SeverityMax));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

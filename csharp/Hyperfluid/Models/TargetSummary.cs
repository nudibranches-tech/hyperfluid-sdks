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
/// What the requester holds today and how they asked before.
/// </summary>
public sealed partial record TargetSummary
{
    /// <summary>The <c>approved_90d</c> property.</summary>
    [JsonPropertyName("approved_90d")]
    public required int Approved90d { get; init; }

    /// <summary>
    /// Bindings in environments the viewer cannot read, counted and not named.
    /// </summary>
    [JsonPropertyName("hidden_lines")]
    public required int HiddenLines { get; init; }

    /// <summary>
    /// The requester's own bindings in the organization and in the environments
    /// the viewer can read.
    /// </summary>
    [JsonPropertyName("lines")]
    public required IReadOnlyList<TargetLine> Lines { get; init; }

    /// <summary>The <c>rejected_90d</c> property.</summary>
    [JsonPropertyName("rejected_90d")]
    public required int Rejected90d { get; init; }

    /// <summary>
    /// Requests the requester opened in the last 90 days, this one excluded.
    /// </summary>
    [JsonPropertyName("requests_90d")]
    public required int Requests90d { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(TargetSummary? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Approved90d, other.Approved90d)
        && global::Hyperfluid.Equality.Equal(HiddenLines, other.HiddenLines)
        && global::Hyperfluid.Equality.Equal(Lines, other.Lines)
        && global::Hyperfluid.Equality.Equal(Rejected90d, other.Rejected90d)
        && global::Hyperfluid.Equality.Equal(Requests90d, other.Requests90d)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Approved90d));
        hash.Add(global::Hyperfluid.Equality.Hash(HiddenLines));
        hash.Add(global::Hyperfluid.Equality.Hash(Lines));
        hash.Add(global::Hyperfluid.Equality.Hash(Rejected90d));
        hash.Add(global::Hyperfluid.Equality.Hash(Requests90d));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

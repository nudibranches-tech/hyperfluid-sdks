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
/// The traffic of one edge over a window.
/// </summary>
public sealed partial record EdgeTrafficResponse
{
    /// <summary>
    /// <c>false</c> when the metrics store could not answer in time: nothing is
    /// known, which is not the same as no traffic.
    /// </summary>
    [JsonPropertyName("available")]
    public required bool Available { get; init; }

    /// <summary>The <c>drop_reasons</c> property.</summary>
    [JsonPropertyName("drop_reasons")]
    public required IReadOnlyList<DropReasonCount> DropReasons { get; init; }

    /// <summary>
    /// Whether the store says why flows were dropped (it does for a pair, not
    /// for the flows to the world).
    /// </summary>
    [JsonPropertyName("drop_reasons_available")]
    public required bool DropReasonsAvailable { get; init; }

    /// <summary>The <c>dropped_per_sec</c> property.</summary>
    [JsonPropertyName("dropped_per_sec")]
    public required IReadOnlyList<TrafficPoint> DroppedPerSec { get; init; }

    /// <summary>The <c>dropped_total</c> property.</summary>
    [JsonPropertyName("dropped_total")]
    public long? DroppedTotal { get; init; }

    /// <summary>
    /// Forwarded flows a second, each point a rate over <c>max(step, 120 s)</c>.
    /// </summary>
    [JsonPropertyName("forwarded_per_sec")]
    public required IReadOnlyList<TrafficPoint> ForwardedPerSec { get; init; }

    /// <summary>
    /// Forwarded flows over the whole window.
    /// </summary>
    [JsonPropertyName("forwarded_total")]
    public long? ForwardedTotal { get; init; }

    /// <summary>The <c>from</c> property.</summary>
    [JsonPropertyName("from")]
    public required DateTimeOffset From { get; init; }

    /// <summary>
    /// At least one series matched the selectors. <c>false</c> with <c>available</c>: the
    /// workload mapping missed, or nothing flowed.
    /// </summary>
    [JsonPropertyName("matched")]
    public required bool Matched { get; init; }

    /// <summary>The <c>scope</c> property.</summary>
    [JsonPropertyName("scope")]
    public required TrafficScope Scope { get; init; }

    /// <summary>The <c>step_secs</c> property.</summary>
    [JsonPropertyName("step_secs")]
    public required long StepSecs { get; init; }

    /// <summary>The <c>to</c> property.</summary>
    [JsonPropertyName("to")]
    public required DateTimeOffset To { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(EdgeTrafficResponse? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Available, other.Available)
        && global::Hyperfluid.Equality.Equal(DropReasons, other.DropReasons)
        && global::Hyperfluid.Equality.Equal(DropReasonsAvailable, other.DropReasonsAvailable)
        && global::Hyperfluid.Equality.Equal(DroppedPerSec, other.DroppedPerSec)
        && global::Hyperfluid.Equality.Equal(DroppedTotal, other.DroppedTotal)
        && global::Hyperfluid.Equality.Equal(ForwardedPerSec, other.ForwardedPerSec)
        && global::Hyperfluid.Equality.Equal(ForwardedTotal, other.ForwardedTotal)
        && global::Hyperfluid.Equality.Equal(From, other.From)
        && global::Hyperfluid.Equality.Equal(Matched, other.Matched)
        && global::Hyperfluid.Equality.Equal(Scope, other.Scope)
        && global::Hyperfluid.Equality.Equal(StepSecs, other.StepSecs)
        && global::Hyperfluid.Equality.Equal(To, other.To)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Available));
        hash.Add(global::Hyperfluid.Equality.Hash(DropReasons));
        hash.Add(global::Hyperfluid.Equality.Hash(DropReasonsAvailable));
        hash.Add(global::Hyperfluid.Equality.Hash(DroppedPerSec));
        hash.Add(global::Hyperfluid.Equality.Hash(DroppedTotal));
        hash.Add(global::Hyperfluid.Equality.Hash(ForwardedPerSec));
        hash.Add(global::Hyperfluid.Equality.Hash(ForwardedTotal));
        hash.Add(global::Hyperfluid.Equality.Hash(From));
        hash.Add(global::Hyperfluid.Equality.Hash(Matched));
        hash.Add(global::Hyperfluid.Equality.Hash(Scope));
        hash.Add(global::Hyperfluid.Equality.Hash(StepSecs));
        hash.Add(global::Hyperfluid.Equality.Hash(To));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

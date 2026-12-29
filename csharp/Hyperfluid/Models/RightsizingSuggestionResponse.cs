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
/// The CPU rightsizing suggestion for one app. Absent when
/// this app has never been measured, has fewer than 48h of history, or when its <c>resource_mode</c> is
/// not <c>Advisory</c>.
/// </summary>
public sealed partial record RightsizingSuggestionResponse
{
    /// <summary>The <c>direction</c> property.</summary>
    [JsonPropertyName("direction")]
    public RightsizingDirection? Direction { get; init; }

    /// <summary>
    /// The entitlement this app sold at measurement time — what "sized at"
    /// in the over-sized banner refers to. Deliberately the snapshot the
    /// measurement was actually taken against, not the (possibly since
    /// changed) live <c>entitlement_cpu_millis</c> above.
    /// </summary>
    [JsonPropertyName("entitlement_cpu_millis_at_measurement")]
    public required int EntitlementCpuMillisAtMeasurement { get; init; }

    /// <summary>
    /// When this app was last measured.
    /// </summary>
    [JsonPropertyName("measured_at")]
    public required DateTimeOffset MeasuredAt { get; init; }

    /// <summary>
    /// p95 CPU usage over the trailing 7 days, millicores. Absent when the
    /// job ran but the query returned no series.
    /// </summary>
    [JsonPropertyName("p95_cpu_millis")]
    public double? P95CpuMillis { get; init; }

    /// <summary>The <c>recommended_at</c> property.</summary>
    [JsonPropertyName("recommended_at")]
    public DateTimeOffset? RecommendedAt { get; init; }

    /// <summary>
    /// The last recommended CPU reservation, in millicores. Absent until there are 48h of history
    /// for this app.
    /// </summary>
    [JsonPropertyName("recommended_reserved_cpu_millis")]
    public int? RecommendedReservedCpuMillis { get; init; }

    /// <summary>
    /// The guaranteed CPU reservation the measurement was compared with, in millicores. Absent when
    /// <c>direction</c> is absent.
    /// </summary>
    [JsonPropertyName("reservation_cpu_millis_at_measurement")]
    public int? ReservationCpuMillisAtMeasurement { get; init; }

    /// <summary>The <c>suggested_tier</c> property.</summary>
    [JsonPropertyName("suggested_tier")]
    public ResourceTier? SuggestedTier { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(RightsizingSuggestionResponse? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Direction, other.Direction)
        && global::Hyperfluid.Equality.Equal(EntitlementCpuMillisAtMeasurement, other.EntitlementCpuMillisAtMeasurement)
        && global::Hyperfluid.Equality.Equal(MeasuredAt, other.MeasuredAt)
        && global::Hyperfluid.Equality.Equal(P95CpuMillis, other.P95CpuMillis)
        && global::Hyperfluid.Equality.Equal(RecommendedAt, other.RecommendedAt)
        && global::Hyperfluid.Equality.Equal(RecommendedReservedCpuMillis, other.RecommendedReservedCpuMillis)
        && global::Hyperfluid.Equality.Equal(ReservationCpuMillisAtMeasurement, other.ReservationCpuMillisAtMeasurement)
        && global::Hyperfluid.Equality.Equal(SuggestedTier, other.SuggestedTier)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Direction));
        hash.Add(global::Hyperfluid.Equality.Hash(EntitlementCpuMillisAtMeasurement));
        hash.Add(global::Hyperfluid.Equality.Hash(MeasuredAt));
        hash.Add(global::Hyperfluid.Equality.Hash(P95CpuMillis));
        hash.Add(global::Hyperfluid.Equality.Hash(RecommendedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(RecommendedReservedCpuMillis));
        hash.Add(global::Hyperfluid.Equality.Hash(ReservationCpuMillisAtMeasurement));
        hash.Add(global::Hyperfluid.Equality.Hash(SuggestedTier));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

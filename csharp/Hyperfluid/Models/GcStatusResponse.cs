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
/// GC schedule and last-run status for a harbor's registry.
/// </summary>
public sealed partial record GcStatusResponse
{
    /// <summary>
    /// Result of the most-recent GC job: <c>"WaitingForBackup"</c>,
    /// <c>"WaitingForReadOnly"</c>, <c>"Running"</c>, <c>"Succeeded"</c>, or <c>"Failed"</c>. <c>null</c> until the first GC run is recorded.
    /// </summary>
    [JsonPropertyName("last_gc_result")]
    public string? LastGcResult { get; init; }

    /// <summary>
    /// RFC3339 timestamp of the most-recent GC job's completion (or creation
    /// time if still running). <c>null</c> until the first GC run completes.
    /// </summary>
    [JsonPropertyName("last_gc_time")]
    public string? LastGcTime { get; init; }

    /// <summary>
    /// Active cron schedule (5-field). Falls back to <c>"0 3 * * *"</c> when not
    /// set on the spec — matches the platform default.
    /// </summary>
    [JsonPropertyName("schedule")]
    public required string Schedule { get; init; }

    /// <summary>
    /// Whether the daily GC CronJob is suspended. <c>false</c> when not set on the spec.
    /// </summary>
    [JsonPropertyName("suspended")]
    public required bool Suspended { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(GcStatusResponse? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(LastGcResult, other.LastGcResult)
        && global::Hyperfluid.Equality.Equal(LastGcTime, other.LastGcTime)
        && global::Hyperfluid.Equality.Equal(Schedule, other.Schedule)
        && global::Hyperfluid.Equality.Equal(Suspended, other.Suspended)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(LastGcResult));
        hash.Add(global::Hyperfluid.Equality.Hash(LastGcTime));
        hash.Add(global::Hyperfluid.Equality.Hash(Schedule));
        hash.Add(global::Hyperfluid.Equality.Hash(Suspended));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

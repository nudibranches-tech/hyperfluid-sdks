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
/// The schedule of a CronJob app, as declared, with what the CronJob reports.
/// An absent tunable means the platform default applies.
/// </summary>
public sealed partial record CronJobResponse
{
    /// <summary>The <c>active_deadline_seconds</c> property.</summary>
    [JsonPropertyName("active_deadline_seconds")]
    public int? ActiveDeadlineSeconds { get; init; }

    /// <summary>
    /// Runs going right now. Absent until the operator has read the CronJob.
    /// </summary>
    [JsonPropertyName("active_jobs")]
    public int? ActiveJobs { get; init; }

    /// <summary>The <c>backoff_limit</c> property.</summary>
    [JsonPropertyName("backoff_limit")]
    public int? BackoffLimit { get; init; }

    /// <summary>The <c>concurrency_policy</c> property.</summary>
    [JsonPropertyName("concurrency_policy")]
    public CronConcurrencyPolicy? ConcurrencyPolicy { get; init; }

    /// <summary>
    /// RFC 3339 time the CronJob last started a run. Absent before the first run.
    /// </summary>
    [JsonPropertyName("last_schedule_time")]
    public string? LastScheduleTime { get; init; }

    /// <summary>
    /// RFC 3339 time a run last completed successfully. Absent until one has.
    /// </summary>
    [JsonPropertyName("last_successful_time")]
    public string? LastSuccessfulTime { get; init; }

    /// <summary>The <c>schedule</c> property.</summary>
    [JsonPropertyName("schedule")]
    public required string Schedule { get; init; }

    /// <summary>The <c>suspend</c> property.</summary>
    [JsonPropertyName("suspend")]
    public bool? Suspend { get; init; }

    /// <summary>The <c>time_zone</c> property.</summary>
    [JsonPropertyName("time_zone")]
    public string? TimeZone { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(CronJobResponse? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(ActiveDeadlineSeconds, other.ActiveDeadlineSeconds)
        && global::Hyperfluid.Equality.Equal(ActiveJobs, other.ActiveJobs)
        && global::Hyperfluid.Equality.Equal(BackoffLimit, other.BackoffLimit)
        && global::Hyperfluid.Equality.Equal(ConcurrencyPolicy, other.ConcurrencyPolicy)
        && global::Hyperfluid.Equality.Equal(LastScheduleTime, other.LastScheduleTime)
        && global::Hyperfluid.Equality.Equal(LastSuccessfulTime, other.LastSuccessfulTime)
        && global::Hyperfluid.Equality.Equal(Schedule, other.Schedule)
        && global::Hyperfluid.Equality.Equal(Suspend, other.Suspend)
        && global::Hyperfluid.Equality.Equal(TimeZone, other.TimeZone)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(ActiveDeadlineSeconds));
        hash.Add(global::Hyperfluid.Equality.Hash(ActiveJobs));
        hash.Add(global::Hyperfluid.Equality.Hash(BackoffLimit));
        hash.Add(global::Hyperfluid.Equality.Hash(ConcurrencyPolicy));
        hash.Add(global::Hyperfluid.Equality.Hash(LastScheduleTime));
        hash.Add(global::Hyperfluid.Equality.Hash(LastSuccessfulTime));
        hash.Add(global::Hyperfluid.Equality.Hash(Schedule));
        hash.Add(global::Hyperfluid.Equality.Hash(Suspend));
        hash.Add(global::Hyperfluid.Equality.Hash(TimeZone));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

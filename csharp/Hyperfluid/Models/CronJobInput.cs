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
/// Runs the app's container to completion on a schedule, instead of serving
/// traffic. Setting it makes the app a CronJob: it must listen on no port, not
/// be exposed to the internet, and have neither autoscaling, custom domains, a
/// health check nor metrics.
/// </summary>
/// <remarks>
/// Every field but <c>schedule</c> is optional and, when left out, takes the platform
/// default at reconcile time (<c>Forbid</c>, 1 retry, no deadline, not suspended).
/// </remarks>
public sealed partial record CronJobInput
{
    /// <summary>
    /// Seconds a run may last before it is stopped and counts as failed.
    /// </summary>
    [JsonPropertyName("active_deadline_seconds")]
    public int? ActiveDeadlineSeconds { get; init; }

    /// <summary>
    /// Times a failed run is retried before it counts as failed (at most 100).
    /// </summary>
    [JsonPropertyName("backoff_limit")]
    public int? BackoffLimit { get; init; }

    /// <summary>The <c>concurrency_policy</c> property.</summary>
    [JsonPropertyName("concurrency_policy")]
    public CronConcurrencyPolicy? ConcurrencyPolicy { get; init; }

    /// <summary>
    /// Cron expression with five fields (minute hour day-of-month month
    /// day-of-week, numeric or <c>MON</c>/<c>JAN</c> names), or <c>@hourly</c>, <c>@daily</c>,
    /// <c>@weekly</c>, <c>@monthly</c>, <c>@yearly</c>, <c>@every &lt;duration&gt;</c>. Read in
    /// <c>time_zone</c>, UTC when that is absent.
    /// </summary>
    [JsonPropertyName("schedule")]
    public required string Schedule { get; init; }

    /// <summary>
    /// When true no new run starts; a run already going finishes. The app being
    /// stopped (<c>enabled: false</c>) suspends it too.
    /// </summary>
    [JsonPropertyName("suspend")]
    public bool? Suspend { get; init; }

    /// <summary>
    /// IANA time zone the schedule is read in (e.g. <c>Europe/Paris</c>).
    /// </summary>
    [JsonPropertyName("time_zone")]
    public string? TimeZone { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(CronJobInput? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(ActiveDeadlineSeconds, other.ActiveDeadlineSeconds)
        && global::Hyperfluid.Equality.Equal(BackoffLimit, other.BackoffLimit)
        && global::Hyperfluid.Equality.Equal(ConcurrencyPolicy, other.ConcurrencyPolicy)
        && global::Hyperfluid.Equality.Equal(Schedule, other.Schedule)
        && global::Hyperfluid.Equality.Equal(Suspend, other.Suspend)
        && global::Hyperfluid.Equality.Equal(TimeZone, other.TimeZone)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(ActiveDeadlineSeconds));
        hash.Add(global::Hyperfluid.Equality.Hash(BackoffLimit));
        hash.Add(global::Hyperfluid.Equality.Hash(ConcurrencyPolicy));
        hash.Add(global::Hyperfluid.Equality.Hash(Schedule));
        hash.Add(global::Hyperfluid.Equality.Hash(Suspend));
        hash.Add(global::Hyperfluid.Equality.Hash(TimeZone));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

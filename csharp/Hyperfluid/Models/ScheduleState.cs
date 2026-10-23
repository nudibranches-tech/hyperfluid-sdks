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
/// A saved query's cron schedule and everything about its scheduled
/// execution — grouped into one type so "does this query have a schedule"
/// and "what's its run state" can't drift apart into independently optional
/// columns that are only ever meaningful together. <c>None</c> on
/// <c>SavedQuery.schedule</c> means on-demand execution only; every field here is
/// otherwise only ever read once that's <c>Some</c>.
/// </summary>
public sealed partial record ScheduleState
{
    /// <summary>
    /// Whether the query has its default "keeps failing" alert rule. The
    /// rule itself lives on the Alerting page, where it can be tuned.
    /// </summary>
    [JsonPropertyName("alert_on_failure")]
    public required bool AlertOnFailure { get; init; }

    /// <summary>
    /// Consecutive scheduled-run failures, reset to 0 on a successful run.
    /// Lets the UI distinguish a single blip from a schedule that's been
    /// failing repeatedly.
    /// </summary>
    [JsonPropertyName("consecutive_failures")]
    public required int ConsecutiveFailures { get; init; }

    /// <summary>
    /// Cron expression in the platform's shared dialect — the same grammar
    /// Pipelines accept (5 fields with ranges/steps/lists and <c>JAN</c>/<c>MON</c>
    /// names, or a <c>@daily</c>/<c>@every 1h</c> shorthand), validated by
    /// <c>hf_lib_domain_pipeline::models::validate_schedule</c>.
    /// </summary>
    /// <remarks>
    /// Always evaluated in **UTC**, like every other cron on the platform
    /// (Pipeline CronJobs, Iceberg optimize, CNPG scheduled backups). There is
    /// deliberately no per-query timezone: adding one is a product decision
    /// that has to cover DST for all of them at once, not just this surface.
    /// </remarks>
    [JsonPropertyName("cron")]
    public required string Cron { get; init; }

    /// <summary>
    /// Why the last run failed. **Redacted to <c>None</c> for every reader except
    /// the query's owner** (see <c>SavedQuery::redact_for</c>): engine errors
    /// name catalogs, schemas, tables and columns, and any org member can read
    /// any saved query today, so a raw passthrough would route Trino's error
    /// text around the dock's OPA column policy.
    /// </summary>
    [JsonPropertyName("last_error")]
    public string? LastError { get; init; }

    /// <summary>The <c>last_run_at</c> property.</summary>
    [JsonPropertyName("last_run_at")]
    public DateTimeOffset? LastRunAt { get; init; }

    /// <summary>The <c>last_status</c> property.</summary>
    [JsonPropertyName("last_status")]
    public ScheduledRunStatus? LastStatus { get; init; }

    /// <summary>
    /// When this schedule last completed successfully, distinct from
    /// <c>last_run_at</c> (which updates on every attempt, success or failure).
    /// <c>None</c> if it has never succeeded. Measures staleness in wall-clock
    /// time — <c>consecutive_failures</c> alone can't tell a 5-minute schedule
    /// apart from a daily one that's failed the same number of times.
    /// </summary>
    [JsonPropertyName("last_success_at")]
    public DateTimeOffset? LastSuccessAt { get; init; }

    /// <summary>
    /// When the next run is due.
    /// </summary>
    /// <remarks>
    /// <c>None</c> means "due at the next poll" — the scheduler's claim predicate is
    /// <c>(next_run_at IS NULL OR next_run_at &lt;= now())</c>, so a freshly created or
    /// freshly re-scheduled query runs on the next tick rather than waiting for
    /// something to compute an occurrence first. It stays <c>None</c> until the
    /// first run: <c>scheduled_query_runner_job</c> is the only writer, advancing it
    /// via <c>next_occurrence</c> after each attempt. A UI must therefore read
    /// <c>None</c> as "imminent", never as "not scheduled".
    /// </remarks>
    [JsonPropertyName("next_run_at")]
    public DateTimeOffset? NextRunAt { get; init; }

    /// <summary>
    /// The service account this schedule runs as. Its token is what reaches
    /// Trino, so this — not the query's <c>created_by</c> — is the identity OPA
    /// authorizes the run against (see ADR-0041).
    /// </summary>
    /// <remarks>
    /// <c>None</c> only ever describes a schedule that cannot currently run: a
    /// pre-ADR-0041 row suspended by the migration and still awaiting an
    /// assignment, or one whose account was removed. The DB mirrors exactly
    /// that (<c>saved_queries_active_schedule_needs_service_account</c>), and
    /// <c>claim_due</c> skips such rows, so an active schedule always has one.
    /// </remarks>
    [JsonPropertyName("service_account_id")]
    public Guid? ServiceAccountId { get; init; }

    /// <summary>
    /// While <c>true</c>, the poller's <c>claim_due</c> never claims this row, even
    /// past its stored <c>next_run_at</c> — a schedule can be paused without
    /// losing its cron or its run history.
    /// </summary>
    [JsonPropertyName("suspended")]
    public required bool Suspended { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(ScheduleState? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(AlertOnFailure, other.AlertOnFailure)
        && global::Hyperfluid.Equality.Equal(ConsecutiveFailures, other.ConsecutiveFailures)
        && global::Hyperfluid.Equality.Equal(Cron, other.Cron)
        && global::Hyperfluid.Equality.Equal(LastError, other.LastError)
        && global::Hyperfluid.Equality.Equal(LastRunAt, other.LastRunAt)
        && global::Hyperfluid.Equality.Equal(LastStatus, other.LastStatus)
        && global::Hyperfluid.Equality.Equal(LastSuccessAt, other.LastSuccessAt)
        && global::Hyperfluid.Equality.Equal(NextRunAt, other.NextRunAt)
        && global::Hyperfluid.Equality.Equal(ServiceAccountId, other.ServiceAccountId)
        && global::Hyperfluid.Equality.Equal(Suspended, other.Suspended)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(AlertOnFailure));
        hash.Add(global::Hyperfluid.Equality.Hash(ConsecutiveFailures));
        hash.Add(global::Hyperfluid.Equality.Hash(Cron));
        hash.Add(global::Hyperfluid.Equality.Hash(LastError));
        hash.Add(global::Hyperfluid.Equality.Hash(LastRunAt));
        hash.Add(global::Hyperfluid.Equality.Hash(LastStatus));
        hash.Add(global::Hyperfluid.Equality.Hash(LastSuccessAt));
        hash.Add(global::Hyperfluid.Equality.Hash(NextRunAt));
        hash.Add(global::Hyperfluid.Equality.Hash(ServiceAccountId));
        hash.Add(global::Hyperfluid.Equality.Hash(Suspended));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

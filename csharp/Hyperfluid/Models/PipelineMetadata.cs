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
/// Pipeline metadata configuration (common to all pipeline types)
/// </summary>
public sealed partial record PipelineMetadata
{
    /// <summary>
    /// Whether the pipeline is enabled. A disabled pipeline is created
    /// suspended and runs nothing until it is resumed.
    /// </summary>
    [JsonPropertyName("enabled")]
    public bool? Enabled { get; init; }

    /// <summary>
    /// The harbor the pipeline belongs to; the pipeline runs in that harbor's
    /// namespace.
    /// </summary>
    [JsonPropertyName("harbor_id")]
    public required Guid HarborId { get; init; }

    /// <summary>
    /// Wall-clock budget for one run, in minutes (1..=1440).
    /// </summary>
    /// <remarks>
    /// Omit it — the default — to let the run's budget follow its own cadence:
    /// three times the schedule's interval, clamped into 15 minutes ..= 6 hours.
    /// Set it for the run that genuinely needs longer than its cadence suggests,
    /// such as a bulk ingest on a tight polling schedule.
    /// </remarks>
    [JsonPropertyName("max_duration_minutes")]
    public int? MaxDurationMinutes { get; init; }

    /// <summary>
    /// Pipeline name
    /// </summary>
    [JsonPropertyName("name")]
    public required string Name { get; init; }

    /// <summary>
    /// Organization ID
    /// </summary>
    [JsonPropertyName("organization_id")]
    public required Guid OrganizationId { get; init; }

    /// <summary>
    /// Organization slug (used for Keycloak realm)
    /// </summary>
    [JsonPropertyName("organization_slug")]
    public required string OrganizationSlug { get; init; }

    /// <summary>
    /// Cron expression (5-field) or "one_off" for a one-time run.
    /// </summary>
    /// <remarks>
    /// Omit it to get the pipeline type's own default cadence — every ten
    /// minutes for most, every six hours for the context enricher — which is
    /// the value each of them used to apply. Send <c>"one_off"</c> explicitly to ask
    /// for a single run.
    /// </remarks>
    [JsonPropertyName("schedule")]
    public string? Schedule { get; init; }

    /// <summary>
    /// When true, spawn an immediate Job in addition to the CronJob on creation.
    /// Only meaningful for scheduled (non-one_off), enabled pipelines.
    /// </summary>
    [JsonPropertyName("trigger_immediate_run")]
    public bool? TriggerImmediateRun { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(PipelineMetadata? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Enabled, other.Enabled)
        && global::Hyperfluid.Equality.Equal(HarborId, other.HarborId)
        && global::Hyperfluid.Equality.Equal(MaxDurationMinutes, other.MaxDurationMinutes)
        && global::Hyperfluid.Equality.Equal(Name, other.Name)
        && global::Hyperfluid.Equality.Equal(OrganizationId, other.OrganizationId)
        && global::Hyperfluid.Equality.Equal(OrganizationSlug, other.OrganizationSlug)
        && global::Hyperfluid.Equality.Equal(Schedule, other.Schedule)
        && global::Hyperfluid.Equality.Equal(TriggerImmediateRun, other.TriggerImmediateRun)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Enabled));
        hash.Add(global::Hyperfluid.Equality.Hash(HarborId));
        hash.Add(global::Hyperfluid.Equality.Hash(MaxDurationMinutes));
        hash.Add(global::Hyperfluid.Equality.Hash(Name));
        hash.Add(global::Hyperfluid.Equality.Hash(OrganizationId));
        hash.Add(global::Hyperfluid.Equality.Hash(OrganizationSlug));
        hash.Add(global::Hyperfluid.Equality.Hash(Schedule));
        hash.Add(global::Hyperfluid.Equality.Hash(TriggerImmediateRun));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

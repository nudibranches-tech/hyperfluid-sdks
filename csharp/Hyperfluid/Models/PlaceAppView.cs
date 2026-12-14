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
/// An app of a place as the page shows it: what is stored, and what its live read says.
/// </summary>
public sealed partial record PlaceAppView
{
    /// <summary>
    /// A <c>job</c> app: the runs going right now.
    /// </summary>
    [JsonPropertyName("active_runs")]
    public int? ActiveRuns { get; init; }

    /// <summary>The <c>app_slug</c> property.</summary>
    [JsonPropertyName("app_slug")]
    public required string AppSlug { get; init; }

    /// <summary>The <c>container_app_id</c> property.</summary>
    [JsonPropertyName("container_app_id")]
    public Guid? ContainerAppId { get; init; }

    /// <summary>The <c>endpoint</c> property.</summary>
    [JsonPropertyName("endpoint")]
    public string? Endpoint { get; init; }

    /// <summary>
    /// <c>web</c>, <c>service</c> or <c>job</c>.
    /// </summary>
    [JsonPropertyName("kind")]
    public required string Kind { get; init; }

    /// <summary>
    /// A <c>job</c> app: when it last started a run (RFC 3339); absent before the first.
    /// </summary>
    [JsonPropertyName("last_run_at")]
    public string? LastRunAt { get; init; }

    /// <summary>
    /// A <c>job</c> app: when a run last succeeded (RFC 3339); absent until one has.
    /// </summary>
    [JsonPropertyName("last_success_at")]
    public string? LastSuccessAt { get; init; }

    /// <summary>
    /// The app of a part the pinned release no longer has: it still runs, Yggdrasil never
    /// deletes it, a person removes it.
    /// </summary>
    [JsonPropertyName("orphaned")]
    public required bool Orphaned { get; init; }

    /// <summary>The <c>part</c> property.</summary>
    [JsonPropertyName("part")]
    public required string Part { get; init; }

    /// <summary>
    /// A <c>job</c> app: when it runs (its cron expression, read in UTC), as read from the app.
    /// </summary>
    [JsonPropertyName("schedule")]
    public string? Schedule { get; init; }

    /// <summary>
    /// <c>ready</c>, <c>starting</c>, <c>missing</c>, <c>unreadable</c>; absent when the app was not read. A <c>job</c>
    /// app is <c>ready</c> once its CronJob is in place (suspended or not), whatever its last run did.
    /// </summary>
    [JsonPropertyName("status")]
    public string? Status { get; init; }

    /// <summary>
    /// A <c>job</c> app: no run starts on its own (every Preview's job is suspended: draft code never
    /// runs on a schedule by itself).
    /// </summary>
    [JsonPropertyName("suspended")]
    public bool? Suspended { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(PlaceAppView? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(ActiveRuns, other.ActiveRuns)
        && global::Hyperfluid.Equality.Equal(AppSlug, other.AppSlug)
        && global::Hyperfluid.Equality.Equal(ContainerAppId, other.ContainerAppId)
        && global::Hyperfluid.Equality.Equal(Endpoint, other.Endpoint)
        && global::Hyperfluid.Equality.Equal(Kind, other.Kind)
        && global::Hyperfluid.Equality.Equal(LastRunAt, other.LastRunAt)
        && global::Hyperfluid.Equality.Equal(LastSuccessAt, other.LastSuccessAt)
        && global::Hyperfluid.Equality.Equal(Orphaned, other.Orphaned)
        && global::Hyperfluid.Equality.Equal(Part, other.Part)
        && global::Hyperfluid.Equality.Equal(Schedule, other.Schedule)
        && global::Hyperfluid.Equality.Equal(Status, other.Status)
        && global::Hyperfluid.Equality.Equal(Suspended, other.Suspended)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(ActiveRuns));
        hash.Add(global::Hyperfluid.Equality.Hash(AppSlug));
        hash.Add(global::Hyperfluid.Equality.Hash(ContainerAppId));
        hash.Add(global::Hyperfluid.Equality.Hash(Endpoint));
        hash.Add(global::Hyperfluid.Equality.Hash(Kind));
        hash.Add(global::Hyperfluid.Equality.Hash(LastRunAt));
        hash.Add(global::Hyperfluid.Equality.Hash(LastSuccessAt));
        hash.Add(global::Hyperfluid.Equality.Hash(Orphaned));
        hash.Add(global::Hyperfluid.Equality.Hash(Part));
        hash.Add(global::Hyperfluid.Equality.Hash(Schedule));
        hash.Add(global::Hyperfluid.Equality.Hash(Status));
        hash.Add(global::Hyperfluid.Equality.Hash(Suspended));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

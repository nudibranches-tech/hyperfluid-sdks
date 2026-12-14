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
/// <c>GET …/runs/{id}/timeline</c>.
/// </summary>
public sealed partial record RunTimelineView
{
    /// <summary>The <c>build</c> property.</summary>
    [JsonPropertyName("build")]
    public RunTimelineBuild? Build { get; init; }

    /// <summary>
    /// "Build it" (or the instruction): the run was queued.
    /// </summary>
    [JsonPropertyName("created_at")]
    public required DateTimeOffset CreatedAt { get; init; }

    /// <summary>The <c>finished_at</c> property.</summary>
    [JsonPropertyName("finished_at")]
    public DateTimeOffset? FinishedAt { get; init; }

    /// <summary>
    /// The latest moment anything happened in the run's session or a subagent's.
    /// </summary>
    [JsonPropertyName("last_activity_at")]
    public DateTimeOffset? LastActivityAt { get; init; }

    /// <summary>The <c>limits</c> property.</summary>
    [JsonPropertyName("limits")]
    public RunLimitsView? Limits { get; init; }

    /// <summary>
    /// When the Preview of the Change was up on that Build; absent while it is not.
    /// </summary>
    [JsonPropertyName("preview_ready_at")]
    public DateTimeOffset? PreviewReadyAt { get; init; }

    /// <summary>The <c>run_id</c> property.</summary>
    [JsonPropertyName("run_id")]
    public required Guid RunId { get; init; }

    /// <summary>
    /// Each change of status or stage, the oldest first.
    /// </summary>
    [JsonPropertyName("stages")]
    public required IReadOnlyList<RunStageEntry> Stages { get; init; }

    /// <summary>The <c>status</c> property.</summary>
    [JsonPropertyName("status")]
    public required YggRunStatus Status { get; init; }

    /// <summary>The <c>usage</c> property.</summary>
    [JsonPropertyName("usage")]
    public required RunUsage Usage { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(RunTimelineView? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Build, other.Build)
        && global::Hyperfluid.Equality.Equal(CreatedAt, other.CreatedAt)
        && global::Hyperfluid.Equality.Equal(FinishedAt, other.FinishedAt)
        && global::Hyperfluid.Equality.Equal(LastActivityAt, other.LastActivityAt)
        && global::Hyperfluid.Equality.Equal(Limits, other.Limits)
        && global::Hyperfluid.Equality.Equal(PreviewReadyAt, other.PreviewReadyAt)
        && global::Hyperfluid.Equality.Equal(RunId, other.RunId)
        && global::Hyperfluid.Equality.Equal(Stages, other.Stages)
        && global::Hyperfluid.Equality.Equal(Status, other.Status)
        && global::Hyperfluid.Equality.Equal(Usage, other.Usage)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Build));
        hash.Add(global::Hyperfluid.Equality.Hash(CreatedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(FinishedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(LastActivityAt));
        hash.Add(global::Hyperfluid.Equality.Hash(Limits));
        hash.Add(global::Hyperfluid.Equality.Hash(PreviewReadyAt));
        hash.Add(global::Hyperfluid.Equality.Hash(RunId));
        hash.Add(global::Hyperfluid.Equality.Hash(Stages));
        hash.Add(global::Hyperfluid.Equality.Hash(Status));
        hash.Add(global::Hyperfluid.Equality.Hash(Usage));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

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
/// <c>PUT …/schedules/{schedule_id}</c>: the whole definition, replaced.
/// </summary>
public sealed partial record UpdateRedTeamScheduleRequest
{
    /// <summary>The <c>budget</c> property.</summary>
    [JsonPropertyName("budget")]
    public int? Budget { get; init; }

    /// <summary>The <c>cron</c> property.</summary>
    [JsonPropertyName("cron")]
    public required string Cron { get; init; }

    /// <summary>
    /// Enabling clears the last refusal and needs the
    /// <c>red_team_scheduled_runs</c> rule.
    /// </summary>
    [JsonPropertyName("enabled")]
    public required bool Enabled { get; init; }

    /// <summary>
    /// The schedule's <c>updated_at</c> as the caller read it. When given, the
    /// replace is refused with 409 if the schedule changed since (a fire
    /// disabled it or recorded a refusal, another manager edited it), so a
    /// replace built from an earlier read never silently undoes it. Absent:
    /// replace whatever is stored.
    /// </summary>
    [JsonPropertyName("expected_updated_at")]
    public DateTimeOffset? ExpectedUpdatedAt { get; init; }

    /// <summary>
    /// Absent: the platform default (a replace, so absent clears a model).
    /// </summary>
    [JsonPropertyName("model")]
    public string? Model { get; init; }

    /// <summary>The <c>profile</c> property.</summary>
    [JsonPropertyName("profile")]
    public required RedTeamProfile Profile { get; init; }

    /// <summary>The <c>scope_paths</c> property.</summary>
    [JsonPropertyName("scope_paths")]
    public IReadOnlyList<string>? ScopePaths { get; init; }

    /// <summary>
    /// Makes the caller the owner: how a manager takes over a schedule whose
    /// owner lost the permission.
    /// </summary>
    [JsonPropertyName("take_ownership")]
    public bool? TakeOwnership { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(UpdateRedTeamScheduleRequest? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Budget, other.Budget)
        && global::Hyperfluid.Equality.Equal(Cron, other.Cron)
        && global::Hyperfluid.Equality.Equal(Enabled, other.Enabled)
        && global::Hyperfluid.Equality.Equal(ExpectedUpdatedAt, other.ExpectedUpdatedAt)
        && global::Hyperfluid.Equality.Equal(Model, other.Model)
        && global::Hyperfluid.Equality.Equal(Profile, other.Profile)
        && global::Hyperfluid.Equality.Equal(ScopePaths, other.ScopePaths)
        && global::Hyperfluid.Equality.Equal(TakeOwnership, other.TakeOwnership)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Budget));
        hash.Add(global::Hyperfluid.Equality.Hash(Cron));
        hash.Add(global::Hyperfluid.Equality.Hash(Enabled));
        hash.Add(global::Hyperfluid.Equality.Hash(ExpectedUpdatedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(Model));
        hash.Add(global::Hyperfluid.Equality.Hash(Profile));
        hash.Add(global::Hyperfluid.Equality.Hash(ScopePaths));
        hash.Add(global::Hyperfluid.Equality.Hash(TakeOwnership));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

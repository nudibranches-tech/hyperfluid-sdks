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
/// <c>POST …/schedules</c>. The caller becomes the schedule's owner: its runs are
/// attributed to them, and it stops when they lose <c>red_team:manage</c>.
/// </summary>
public sealed partial record CreateRedTeamScheduleRequest
{
    /// <summary>
    /// Agent invocations per run. Absent: the profile's default, resolved
    /// when each run is reconciled.
    /// </summary>
    [JsonPropertyName("budget")]
    public int? Budget { get; init; }

    /// <summary>
    /// Five fields (minute hour day-of-month month day-of-week, Sunday 0) or
    /// <c>@hourly</c>, <c>@daily</c>, <c>@weekly</c>, <c>@monthly</c>; at most once an hour. UTC.
    /// </summary>
    [JsonPropertyName("cron")]
    public required string Cron { get; init; }

    /// <summary>
    /// The model each run requests, one the <c>red_team_allowed_models</c> rule
    /// lists (checked now and at every fire). Absent: the platform default,
    /// resolved when each run is reconciled.
    /// </summary>
    [JsonPropertyName("model")]
    public string? Model { get; init; }

    /// <summary>The <c>profile</c> property.</summary>
    [JsonPropertyName("profile")]
    public required RedTeamProfile Profile { get; init; }

    /// <summary>The <c>repository_id</c> property.</summary>
    [JsonPropertyName("repository_id")]
    public required Guid RepositoryId { get; init; }

    /// <summary>The <c>scope_paths</c> property.</summary>
    [JsonPropertyName("scope_paths")]
    public IReadOnlyList<string>? ScopePaths { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(CreateRedTeamScheduleRequest? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Budget, other.Budget)
        && global::Hyperfluid.Equality.Equal(Cron, other.Cron)
        && global::Hyperfluid.Equality.Equal(Model, other.Model)
        && global::Hyperfluid.Equality.Equal(Profile, other.Profile)
        && global::Hyperfluid.Equality.Equal(RepositoryId, other.RepositoryId)
        && global::Hyperfluid.Equality.Equal(ScopePaths, other.ScopePaths)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Budget));
        hash.Add(global::Hyperfluid.Equality.Hash(Cron));
        hash.Add(global::Hyperfluid.Equality.Hash(Model));
        hash.Add(global::Hyperfluid.Equality.Hash(Profile));
        hash.Add(global::Hyperfluid.Equality.Hash(RepositoryId));
        hash.Add(global::Hyperfluid.Equality.Hash(ScopePaths));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

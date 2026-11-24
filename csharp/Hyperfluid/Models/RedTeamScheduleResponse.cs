// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>RedTeamScheduleResponse</c> object.</summary>
public sealed partial record RedTeamScheduleResponse
{
    /// <summary>The <c>budget</c> property.</summary>
    [JsonPropertyName("budget")]
    public int? Budget { get; init; }

    /// <summary>The <c>created_at</c> property.</summary>
    [JsonPropertyName("created_at")]
    public required DateTimeOffset CreatedAt { get; init; }

    /// <summary>The <c>cron</c> property.</summary>
    [JsonPropertyName("cron")]
    public required string Cron { get; init; }

    /// <summary>The <c>enabled</c> property.</summary>
    [JsonPropertyName("enabled")]
    public required bool Enabled { get; init; }

    /// <summary>The <c>harbor_id</c> property.</summary>
    [JsonPropertyName("harbor_id")]
    public required Guid HarborId { get; init; }

    /// <summary>The <c>id</c> property.</summary>
    [JsonPropertyName("id")]
    public required Guid Id { get; init; }

    /// <summary>The <c>last_fired_at</c> property.</summary>
    [JsonPropertyName("last_fired_at")]
    public DateTimeOffset? LastFiredAt { get; init; }

    /// <summary>The <c>last_refusal</c> property.</summary>
    [JsonPropertyName("last_refusal")]
    public RedTeamScheduleRefusal? LastRefusal { get; init; }

    /// <summary>The <c>last_run_id</c> property.</summary>
    [JsonPropertyName("last_run_id")]
    public Guid? LastRunId { get; init; }

    /// <summary>
    /// The model each run requests; absent: the platform default.
    /// </summary>
    [JsonPropertyName("model")]
    public string? Model { get; init; }

    /// <summary>The <c>next_run_at</c> property.</summary>
    [JsonPropertyName("next_run_at")]
    public DateTimeOffset? NextRunAt { get; init; }

    /// <summary>The <c>organization_id</c> property.</summary>
    [JsonPropertyName("organization_id")]
    public required Guid OrganizationId { get; init; }

    /// <summary>
    /// The member the schedule's runs are attributed to.
    /// </summary>
    [JsonPropertyName("owned_by")]
    public required Guid OwnedBy { get; init; }

    /// <summary>The <c>profile</c> property.</summary>
    [JsonPropertyName("profile")]
    public required RedTeamProfile Profile { get; init; }

    /// <summary>The <c>repository_id</c> property.</summary>
    [JsonPropertyName("repository_id")]
    public required Guid RepositoryId { get; init; }

    /// <summary>The <c>scope_paths</c> property.</summary>
    [JsonPropertyName("scope_paths")]
    public required IReadOnlyList<string> ScopePaths { get; init; }

    /// <summary>The <c>updated_at</c> property.</summary>
    [JsonPropertyName("updated_at")]
    public required DateTimeOffset UpdatedAt { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(RedTeamScheduleResponse? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Budget, other.Budget)
        && global::Hyperfluid.Equality.Equal(CreatedAt, other.CreatedAt)
        && global::Hyperfluid.Equality.Equal(Cron, other.Cron)
        && global::Hyperfluid.Equality.Equal(Enabled, other.Enabled)
        && global::Hyperfluid.Equality.Equal(HarborId, other.HarborId)
        && global::Hyperfluid.Equality.Equal(Id, other.Id)
        && global::Hyperfluid.Equality.Equal(LastFiredAt, other.LastFiredAt)
        && global::Hyperfluid.Equality.Equal(LastRefusal, other.LastRefusal)
        && global::Hyperfluid.Equality.Equal(LastRunId, other.LastRunId)
        && global::Hyperfluid.Equality.Equal(Model, other.Model)
        && global::Hyperfluid.Equality.Equal(NextRunAt, other.NextRunAt)
        && global::Hyperfluid.Equality.Equal(OrganizationId, other.OrganizationId)
        && global::Hyperfluid.Equality.Equal(OwnedBy, other.OwnedBy)
        && global::Hyperfluid.Equality.Equal(Profile, other.Profile)
        && global::Hyperfluid.Equality.Equal(RepositoryId, other.RepositoryId)
        && global::Hyperfluid.Equality.Equal(ScopePaths, other.ScopePaths)
        && global::Hyperfluid.Equality.Equal(UpdatedAt, other.UpdatedAt)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Budget));
        hash.Add(global::Hyperfluid.Equality.Hash(CreatedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(Cron));
        hash.Add(global::Hyperfluid.Equality.Hash(Enabled));
        hash.Add(global::Hyperfluid.Equality.Hash(HarborId));
        hash.Add(global::Hyperfluid.Equality.Hash(Id));
        hash.Add(global::Hyperfluid.Equality.Hash(LastFiredAt));
        hash.Add(global::Hyperfluid.Equality.Hash(LastRefusal));
        hash.Add(global::Hyperfluid.Equality.Hash(LastRunId));
        hash.Add(global::Hyperfluid.Equality.Hash(Model));
        hash.Add(global::Hyperfluid.Equality.Hash(NextRunAt));
        hash.Add(global::Hyperfluid.Equality.Hash(OrganizationId));
        hash.Add(global::Hyperfluid.Equality.Hash(OwnedBy));
        hash.Add(global::Hyperfluid.Equality.Hash(Profile));
        hash.Add(global::Hyperfluid.Equality.Hash(RepositoryId));
        hash.Add(global::Hyperfluid.Equality.Hash(ScopePaths));
        hash.Add(global::Hyperfluid.Equality.Hash(UpdatedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

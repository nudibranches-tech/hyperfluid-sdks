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
/// One tracked run of the repository that stored results.
/// </summary>
public sealed partial record RedTeamTrendPoint
{
    /// <summary>The <c>created_at</c> property.</summary>
    [JsonPropertyName("created_at")]
    public required DateTimeOffset CreatedAt { get; init; }

    /// <summary>The <c>finished_at</c> property.</summary>
    [JsonPropertyName("finished_at")]
    public DateTimeOffset? FinishedAt { get; init; }

    /// <summary>The <c>profile</c> property.</summary>
    [JsonPropertyName("profile")]
    public required RedTeamProfile Profile { get; init; }

    /// <summary>The <c>run_id</c> property.</summary>
    [JsonPropertyName("run_id")]
    public required Guid RunId { get; init; }

    /// <summary>
    /// A scoped or diff run covered part of the repository: its counts do
    /// not compare with a full run's.
    /// </summary>
    [JsonPropertyName("scoped")]
    public required bool Scoped { get; init; }

    /// <summary>The <c>source_commit</c> property.</summary>
    [JsonPropertyName("source_commit")]
    public string? SourceCommit { get; init; }

    /// <summary>The <c>status</c> property.</summary>
    [JsonPropertyName("status")]
    public required RedTeamRunState Status { get; init; }

    /// <summary>The <c>summary</c> property.</summary>
    [JsonPropertyName("summary")]
    public RedTeamRunSummary? Summary { get; init; }

    /// <summary>The <c>trigger</c> property.</summary>
    [JsonPropertyName("trigger")]
    public required RedTeamRunTrigger Trigger { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(RedTeamTrendPoint? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(CreatedAt, other.CreatedAt)
        && global::Hyperfluid.Equality.Equal(FinishedAt, other.FinishedAt)
        && global::Hyperfluid.Equality.Equal(Profile, other.Profile)
        && global::Hyperfluid.Equality.Equal(RunId, other.RunId)
        && global::Hyperfluid.Equality.Equal(Scoped, other.Scoped)
        && global::Hyperfluid.Equality.Equal(SourceCommit, other.SourceCommit)
        && global::Hyperfluid.Equality.Equal(Status, other.Status)
        && global::Hyperfluid.Equality.Equal(Summary, other.Summary)
        && global::Hyperfluid.Equality.Equal(Trigger, other.Trigger)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(CreatedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(FinishedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(Profile));
        hash.Add(global::Hyperfluid.Equality.Hash(RunId));
        hash.Add(global::Hyperfluid.Equality.Hash(Scoped));
        hash.Add(global::Hyperfluid.Equality.Hash(SourceCommit));
        hash.Add(global::Hyperfluid.Equality.Hash(Status));
        hash.Add(global::Hyperfluid.Equality.Hash(Summary));
        hash.Add(global::Hyperfluid.Equality.Hash(Trigger));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

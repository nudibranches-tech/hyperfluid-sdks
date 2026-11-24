// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>RedTeamEnvironmentOverview</c> object.</summary>
public sealed partial record RedTeamEnvironmentOverview
{
    /// <summary>The <c>active_runs</c> property.</summary>
    [JsonPropertyName("active_runs")]
    public required int ActiveRuns { get; init; }

    /// <summary>The <c>harbor_id</c> property.</summary>
    [JsonPropertyName("harbor_id")]
    public required Guid HarborId { get; init; }

    /// <summary>The <c>open_findings</c> property.</summary>
    [JsonPropertyName("open_findings")]
    public required RedTeamVerdictCounts OpenFindings { get; init; }

    /// <summary>The <c>open_severities</c> property.</summary>
    [JsonPropertyName("open_severities")]
    public required RedTeamSeverityCounts OpenSeverities { get; init; }

    /// <summary>The <c>repositories</c> property.</summary>
    [JsonPropertyName("repositories")]
    public required int Repositories { get; init; }

    /// <summary>The <c>runs_this_month</c> property.</summary>
    [JsonPropertyName("runs_this_month")]
    public required int RunsThisMonth { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(RedTeamEnvironmentOverview? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(ActiveRuns, other.ActiveRuns)
        && global::Hyperfluid.Equality.Equal(HarborId, other.HarborId)
        && global::Hyperfluid.Equality.Equal(OpenFindings, other.OpenFindings)
        && global::Hyperfluid.Equality.Equal(OpenSeverities, other.OpenSeverities)
        && global::Hyperfluid.Equality.Equal(Repositories, other.Repositories)
        && global::Hyperfluid.Equality.Equal(RunsThisMonth, other.RunsThisMonth)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(ActiveRuns));
        hash.Add(global::Hyperfluid.Equality.Hash(HarborId));
        hash.Add(global::Hyperfluid.Equality.Hash(OpenFindings));
        hash.Add(global::Hyperfluid.Equality.Hash(OpenSeverities));
        hash.Add(global::Hyperfluid.Equality.Hash(Repositories));
        hash.Add(global::Hyperfluid.Equality.Hash(RunsThisMonth));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

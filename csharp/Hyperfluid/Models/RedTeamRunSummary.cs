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
/// Counts per verdict, per severity and per coverage status, computed by the
/// console from validated rows (never taken from the bundle). The only shape
/// of a run's results <c>red_team:read</c> sees.
/// </summary>
public sealed partial record RedTeamRunSummary
{
    /// <summary>The <c>coverage</c> property.</summary>
    [JsonPropertyName("coverage")]
    public required RedTeamCoverageCounts Coverage { get; init; }

    /// <summary>The <c>secrets_redacted</c> property.</summary>
    [JsonPropertyName("secrets_redacted")]
    public required long SecretsRedacted { get; init; }

    /// <summary>The <c>severities</c> property.</summary>
    [JsonPropertyName("severities")]
    public required RedTeamSeverityCounts Severities { get; init; }

    /// <summary>The <c>verdicts</c> property.</summary>
    [JsonPropertyName("verdicts")]
    public required RedTeamVerdictCounts Verdicts { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(RedTeamRunSummary? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Coverage, other.Coverage)
        && global::Hyperfluid.Equality.Equal(SecretsRedacted, other.SecretsRedacted)
        && global::Hyperfluid.Equality.Equal(Severities, other.Severities)
        && global::Hyperfluid.Equality.Equal(Verdicts, other.Verdicts)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Coverage));
        hash.Add(global::Hyperfluid.Equality.Hash(SecretsRedacted));
        hash.Add(global::Hyperfluid.Equality.Hash(Severities));
        hash.Add(global::Hyperfluid.Equality.Hash(Verdicts));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

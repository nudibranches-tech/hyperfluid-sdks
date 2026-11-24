// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>SeverityAssessment</c> object.</summary>
public sealed partial record SeverityAssessment
{
    /// <summary>The <c>impact</c> property.</summary>
    [JsonPropertyName("impact")]
    public required ScoredReason Impact { get; init; }

    /// <summary>The <c>likelihood</c> property.</summary>
    [JsonPropertyName("likelihood")]
    public required ScoredReason Likelihood { get; init; }

    /// <summary>The <c>overall_severity</c> property.</summary>
    [JsonPropertyName("overall_severity")]
    public required RedTeamSeverity OverallSeverity { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(SeverityAssessment? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Impact, other.Impact)
        && global::Hyperfluid.Equality.Equal(Likelihood, other.Likelihood)
        && global::Hyperfluid.Equality.Equal(OverallSeverity, other.OverallSeverity)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Impact));
        hash.Add(global::Hyperfluid.Equality.Hash(Likelihood));
        hash.Add(global::Hyperfluid.Equality.Hash(OverallSeverity));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

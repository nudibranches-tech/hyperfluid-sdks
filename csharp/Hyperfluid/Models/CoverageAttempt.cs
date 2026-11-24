// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>CoverageAttempt</c> object.</summary>
public sealed partial record CoverageAttempt
{
    /// <summary>The <c>agent_id</c> property.</summary>
    [JsonPropertyName("agent_id")]
    public required string AgentId { get; init; }

    /// <summary>The <c>local_checks</c> property.</summary>
    [JsonPropertyName("local_checks")]
    public required IReadOnlyList<LocalCheck> LocalChecks { get; init; }

    /// <summary>The <c>reassignment_reason</c> property.</summary>
    [JsonPropertyName("reassignment_reason")]
    public required string ReassignmentReason { get; init; }

    /// <summary>The <c>result_fingerprints</c> property.</summary>
    [JsonPropertyName("result_fingerprints")]
    public required IReadOnlyList<string> ResultFingerprints { get; init; }

    /// <summary>The <c>reviewed_paths</c> property.</summary>
    [JsonPropertyName("reviewed_paths")]
    public required IReadOnlyList<string> ReviewedPaths { get; init; }

    /// <summary>The <c>status</c> property.</summary>
    [JsonPropertyName("status")]
    public required AttemptStatus Status { get; init; }

    /// <summary>The <c>unresolved</c> property.</summary>
    [JsonPropertyName("unresolved")]
    public required IReadOnlyList<string> Unresolved { get; init; }

    /// <summary>The <c>wave</c> property.</summary>
    [JsonPropertyName("wave")]
    public required int Wave { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(CoverageAttempt? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(AgentId, other.AgentId)
        && global::Hyperfluid.Equality.Equal(LocalChecks, other.LocalChecks)
        && global::Hyperfluid.Equality.Equal(ReassignmentReason, other.ReassignmentReason)
        && global::Hyperfluid.Equality.Equal(ResultFingerprints, other.ResultFingerprints)
        && global::Hyperfluid.Equality.Equal(ReviewedPaths, other.ReviewedPaths)
        && global::Hyperfluid.Equality.Equal(Status, other.Status)
        && global::Hyperfluid.Equality.Equal(Unresolved, other.Unresolved)
        && global::Hyperfluid.Equality.Equal(Wave, other.Wave)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(AgentId));
        hash.Add(global::Hyperfluid.Equality.Hash(LocalChecks));
        hash.Add(global::Hyperfluid.Equality.Hash(ReassignmentReason));
        hash.Add(global::Hyperfluid.Equality.Hash(ResultFingerprints));
        hash.Add(global::Hyperfluid.Equality.Hash(ReviewedPaths));
        hash.Add(global::Hyperfluid.Equality.Hash(Status));
        hash.Add(global::Hyperfluid.Equality.Hash(Unresolved));
        hash.Add(global::Hyperfluid.Equality.Hash(Wave));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

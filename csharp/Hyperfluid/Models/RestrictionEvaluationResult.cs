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
/// Result of evaluating a single contextual restriction.
/// </summary>
public sealed partial record RestrictionEvaluationResult
{
    /// <summary>
    /// Human-readable explanation.
    /// </summary>
    [JsonPropertyName("reason")]
    public string? Reason { get; init; }

    /// <summary>The <c>restriction_id</c> property.</summary>
    [JsonPropertyName("restriction_id")]
    public required Guid RestrictionId { get; init; }

    /// <summary>The <c>restriction_name</c> property.</summary>
    [JsonPropertyName("restriction_name")]
    public required string RestrictionName { get; init; }

    /// <summary>
    /// Whether the user satisfied the requirement.
    /// </summary>
    [JsonPropertyName("satisfied")]
    public required bool Satisfied { get; init; }

    /// <summary>
    /// Whether the restriction was triggered (data matched selector).
    /// </summary>
    [JsonPropertyName("triggered")]
    public required bool Triggered { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(RestrictionEvaluationResult? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Reason, other.Reason)
        && global::Hyperfluid.Equality.Equal(RestrictionId, other.RestrictionId)
        && global::Hyperfluid.Equality.Equal(RestrictionName, other.RestrictionName)
        && global::Hyperfluid.Equality.Equal(Satisfied, other.Satisfied)
        && global::Hyperfluid.Equality.Equal(Triggered, other.Triggered)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Reason));
        hash.Add(global::Hyperfluid.Equality.Hash(RestrictionId));
        hash.Add(global::Hyperfluid.Equality.Hash(RestrictionName));
        hash.Add(global::Hyperfluid.Equality.Hash(Satisfied));
        hash.Add(global::Hyperfluid.Equality.Hash(Triggered));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

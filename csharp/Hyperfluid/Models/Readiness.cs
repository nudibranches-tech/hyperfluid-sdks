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
/// Whether a Change can be put in use now, and why not.
/// </summary>
public sealed partial record Readiness
{
    /// <summary>
    /// What stops it: <c>not_in_review</c>, <c>approvals_pending</c>, <c>build_missing</c>, a failing invariant...
    /// </summary>
    [JsonPropertyName("blockers")]
    public required IReadOnlyList<string> Blockers { get; init; }

    /// <summary>
    /// Apply (or Ship) would be accepted now.
    /// </summary>
    [JsonPropertyName("can_put_in_use")]
    public required bool CanPutInUse { get; init; }

    /// <summary>The <c>checks</c> property.</summary>
    [JsonPropertyName("checks")]
    public required Coverage Checks { get; init; }

    /// <summary>The <c>evaluation</c> property.</summary>
    [JsonPropertyName("evaluation")]
    public required RulesEvaluation Evaluation { get; init; }

    /// <summary>The <c>gate</c> property.</summary>
    [JsonPropertyName("gate")]
    public required RuleGate Gate { get; init; }

    /// <summary>
    /// The approvals still missing, as the requester reads them ("Needs the administrators: Apps
    /// reachable from outside the organization are checked by the administrators.").
    /// </summary>
    [JsonPropertyName("needs")]
    public required IReadOnlyList<string> Needs { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(Readiness? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Blockers, other.Blockers)
        && global::Hyperfluid.Equality.Equal(CanPutInUse, other.CanPutInUse)
        && global::Hyperfluid.Equality.Equal(Checks, other.Checks)
        && global::Hyperfluid.Equality.Equal(Evaluation, other.Evaluation)
        && global::Hyperfluid.Equality.Equal(Gate, other.Gate)
        && global::Hyperfluid.Equality.Equal(Needs, other.Needs)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Blockers));
        hash.Add(global::Hyperfluid.Equality.Hash(CanPutInUse));
        hash.Add(global::Hyperfluid.Equality.Hash(Checks));
        hash.Add(global::Hyperfluid.Equality.Hash(Evaluation));
        hash.Add(global::Hyperfluid.Equality.Hash(Gate));
        hash.Add(global::Hyperfluid.Equality.Hash(Needs));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

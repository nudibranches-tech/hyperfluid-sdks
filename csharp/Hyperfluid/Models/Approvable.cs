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
/// An approval the catalog's rules ask of the Change that the caller may give right now.
/// </summary>
public sealed partial record Approvable
{
    /// <summary>
    /// Why the rule asks ("Apps reachable from outside are checked by IT").
    /// </summary>
    [JsonPropertyName("reason")]
    public required string Reason { get; init; }

    /// <summary>The <c>rule_id</c> property.</summary>
    [JsonPropertyName("rule_id")]
    public required Guid RuleId { get; init; }

    /// <summary>The <c>rule_version</c> property.</summary>
    [JsonPropertyName("rule_version")]
    public required int RuleVersion { get; init; }

    /// <summary>
    /// What the approval binds to: send it back with the approval.
    /// </summary>
    [JsonPropertyName("subject_hash")]
    public required string SubjectHash { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(Approvable? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Reason, other.Reason)
        && global::Hyperfluid.Equality.Equal(RuleId, other.RuleId)
        && global::Hyperfluid.Equality.Equal(RuleVersion, other.RuleVersion)
        && global::Hyperfluid.Equality.Equal(SubjectHash, other.SubjectHash)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Reason));
        hash.Add(global::Hyperfluid.Equality.Hash(RuleId));
        hash.Add(global::Hyperfluid.Equality.Hash(RuleVersion));
        hash.Add(global::Hyperfluid.Equality.Hash(SubjectHash));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

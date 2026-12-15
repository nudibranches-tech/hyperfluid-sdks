// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>ApproveChangeRequest</c> object.</summary>
public sealed partial record ApproveChangeRequest
{
    /// <summary>
    /// The rule whose approval is given, at the version <c>can_approve</c> gives.
    /// </summary>
    [JsonPropertyName("rule_id")]
    public required Guid RuleId { get; init; }

    /// <summary>The <c>rule_version</c> property.</summary>
    [JsonPropertyName("rule_version")]
    public required int RuleVersion { get; init; }

    /// <summary>
    /// The subject the caller saw: an approval of anything else is 409 <c>approval_not_current</c>.
    /// </summary>
    [JsonPropertyName("subject_hash")]
    public required string SubjectHash { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(ApproveChangeRequest? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(RuleId, other.RuleId)
        && global::Hyperfluid.Equality.Equal(RuleVersion, other.RuleVersion)
        && global::Hyperfluid.Equality.Equal(SubjectHash, other.SubjectHash)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(RuleId));
        hash.Add(global::Hyperfluid.Equality.Hash(RuleVersion));
        hash.Add(global::Hyperfluid.Equality.Hash(SubjectHash));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

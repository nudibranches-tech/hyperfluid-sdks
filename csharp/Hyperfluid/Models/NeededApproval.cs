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
/// An approval a version needs: the rule that asks for it (at the version it was in), who, and why.
/// </summary>
public sealed partial record NeededApproval
{
    /// <summary>The <c>approver</c> property.</summary>
    [JsonPropertyName("approver")]
    public required Approver Approver { get; init; }

    /// <summary>
    /// The oldest version of the rule an approval may have been given under and still count: the
    /// rule's condition and approver have not changed since.
    /// </summary>
    [JsonPropertyName("basis_version")]
    public int? BasisVersion { get; init; }

    /// <summary>The <c>fact</c> property.</summary>
    [JsonPropertyName("fact")]
    public required FactHeld Fact { get; init; }

    /// <summary>The <c>reason</c> property.</summary>
    [JsonPropertyName("reason")]
    public required string Reason { get; init; }

    /// <summary>The <c>resolved</c> property.</summary>
    [JsonPropertyName("resolved")]
    public ResolvedApprover? Resolved { get; init; }

    /// <summary>The <c>rule_id</c> property.</summary>
    [JsonPropertyName("rule_id")]
    public required Guid RuleId { get; init; }

    /// <summary>The <c>rule_version</c> property.</summary>
    [JsonPropertyName("rule_version")]
    public required int RuleVersion { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(NeededApproval? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Approver, other.Approver)
        && global::Hyperfluid.Equality.Equal(BasisVersion, other.BasisVersion)
        && global::Hyperfluid.Equality.Equal(Fact, other.Fact)
        && global::Hyperfluid.Equality.Equal(Reason, other.Reason)
        && global::Hyperfluid.Equality.Equal(Resolved, other.Resolved)
        && global::Hyperfluid.Equality.Equal(RuleId, other.RuleId)
        && global::Hyperfluid.Equality.Equal(RuleVersion, other.RuleVersion)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Approver));
        hash.Add(global::Hyperfluid.Equality.Hash(BasisVersion));
        hash.Add(global::Hyperfluid.Equality.Hash(Fact));
        hash.Add(global::Hyperfluid.Equality.Hash(Reason));
        hash.Add(global::Hyperfluid.Equality.Hash(Resolved));
        hash.Add(global::Hyperfluid.Equality.Hash(RuleId));
        hash.Add(global::Hyperfluid.Equality.Hash(RuleVersion));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

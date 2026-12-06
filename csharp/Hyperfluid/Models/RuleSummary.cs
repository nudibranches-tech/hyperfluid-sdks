// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>RuleSummary</c> object.</summary>
public sealed partial record RuleSummary
{
    /// <summary>
    /// Members other than the viewer, and than the requester, who could also
    /// decide: 0, 1, 2, or 3 for "3 or more". Absent for a requester who
    /// cannot read the environment.
    /// </summary>
    [JsonPropertyName("other_eligible")]
    public int? OtherEligible { get; init; }

    /// <summary>
    /// The platform's floor for the rule, when it has one.
    /// </summary>
    [JsonPropertyName("platform_floor")]
    public int? PlatformFloor { get; init; }

    /// <summary>
    /// Approvers needed today: the stricter of the count taken when the request
    /// was opened and the organization's rule now.
    /// </summary>
    [JsonPropertyName("required_now")]
    public required int RequiredNow { get; init; }

    /// <summary>The <c>rule_key</c> property.</summary>
    [JsonPropertyName("rule_key")]
    public required ApprovalRuleKey RuleKey { get; init; }

    /// <summary>
    /// Why the request counts as sensitive.
    /// </summary>
    [JsonPropertyName("sensitive_reasons")]
    public required IReadOnlyList<RiskTag> SensitiveReasons { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(RuleSummary? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(OtherEligible, other.OtherEligible)
        && global::Hyperfluid.Equality.Equal(PlatformFloor, other.PlatformFloor)
        && global::Hyperfluid.Equality.Equal(RequiredNow, other.RequiredNow)
        && global::Hyperfluid.Equality.Equal(RuleKey, other.RuleKey)
        && global::Hyperfluid.Equality.Equal(SensitiveReasons, other.SensitiveReasons)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(OtherEligible));
        hash.Add(global::Hyperfluid.Equality.Hash(PlatformFloor));
        hash.Add(global::Hyperfluid.Equality.Hash(RequiredNow));
        hash.Add(global::Hyperfluid.Equality.Hash(RuleKey));
        hash.Add(global::Hyperfluid.Equality.Hash(SensitiveReasons));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

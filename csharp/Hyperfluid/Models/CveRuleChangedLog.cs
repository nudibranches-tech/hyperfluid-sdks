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
/// Audit payload for a change of one of the organization's own CVE policy rules.
/// </summary>
public sealed partial record CveRuleChangedLog
{
    /// <summary>The <c>action</c> property.</summary>
    [JsonPropertyName("action")]
    public required CveRuleAction Action { get; init; }

    /// <summary>
    /// The rule's id, named <c>resource_id</c> so the audit-log API's
    /// <c>event-&gt;'data'-&gt;&gt;'resource_id'</c> filter reaches this event.
    /// </summary>
    [JsonPropertyName("resource_id")]
    public required string ResourceId { get; init; }

    /// <summary>
    /// The rule's name after the change; for a deletion, the name it had.
    /// </summary>
    [JsonPropertyName("rule_name")]
    public required string RuleName { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(CveRuleChangedLog? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Action, other.Action)
        && global::Hyperfluid.Equality.Equal(ResourceId, other.ResourceId)
        && global::Hyperfluid.Equality.Equal(RuleName, other.RuleName)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Action));
        hash.Add(global::Hyperfluid.Equality.Hash(ResourceId));
        hash.Add(global::Hyperfluid.Equality.Hash(RuleName));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

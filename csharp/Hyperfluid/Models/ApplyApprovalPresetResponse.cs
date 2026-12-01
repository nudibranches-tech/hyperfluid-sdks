// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>ApplyApprovalPresetResponse</c> object.</summary>
public sealed partial record ApplyApprovalPresetResponse
{
    /// <summary>
    /// One <c>approval_rule_change</c> request per rule whose count differs from the preset.
    /// </summary>
    [JsonPropertyName("requests")]
    public required IReadOnlyList<AccessRequestResponse> Requests { get; init; }

    /// <summary>
    /// The rules already at the preset's count.
    /// </summary>
    [JsonPropertyName("unchanged")]
    public required IReadOnlyList<ApprovalRuleKey> Unchanged { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(ApplyApprovalPresetResponse? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Requests, other.Requests)
        && global::Hyperfluid.Equality.Equal(Unchanged, other.Unchanged)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Requests));
        hash.Add(global::Hyperfluid.Equality.Hash(Unchanged));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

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
/// A rule as an organization sees it.
/// </summary>
public sealed partial record ApprovalRule
{
    /// <summary>
    /// No row is stored for the key: the built-in count applies.
    /// </summary>
    [JsonPropertyName("is_default")]
    public required bool IsDefault { get; init; }

    /// <summary>The <c>key</c> property.</summary>
    [JsonPropertyName("key")]
    public required ApprovalRuleKey Key { get; init; }

    /// <summary>
    /// The count is the one the organization had before two approvers became
    /// the default for sensitive access, and it never chose it.
    /// </summary>
    [JsonPropertyName("legacy_default")]
    public required bool LegacyDefault { get; init; }

    /// <summary>
    /// The fewest approvers the platform team asks of every organization for
    /// this key; absent when the key has no floor.
    /// </summary>
    [JsonPropertyName("platform_floor")]
    public int? PlatformFloor { get; init; }

    /// <summary>
    /// What applies: the organization's rule (or the built-in count), raised
    /// to the platform floor when there is one.
    /// </summary>
    [JsonPropertyName("required_approvals")]
    public required int RequiredApprovals { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(ApprovalRule? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(IsDefault, other.IsDefault)
        && global::Hyperfluid.Equality.Equal(Key, other.Key)
        && global::Hyperfluid.Equality.Equal(LegacyDefault, other.LegacyDefault)
        && global::Hyperfluid.Equality.Equal(PlatformFloor, other.PlatformFloor)
        && global::Hyperfluid.Equality.Equal(RequiredApprovals, other.RequiredApprovals)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(IsDefault));
        hash.Add(global::Hyperfluid.Equality.Hash(Key));
        hash.Add(global::Hyperfluid.Equality.Hash(LegacyDefault));
        hash.Add(global::Hyperfluid.Equality.Hash(PlatformFloor));
        hash.Add(global::Hyperfluid.Equality.Hash(RequiredApprovals));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

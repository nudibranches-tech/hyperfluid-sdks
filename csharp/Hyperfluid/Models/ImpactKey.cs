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
/// One permission the request would confer.
/// </summary>
public sealed partial record ImpactKey
{
    /// <summary>
    /// What the permission lets its holder do; empty for a key the catalog of
    /// this release does not know.
    /// </summary>
    [JsonPropertyName("description")]
    public required string Description { get; init; }

    /// <summary>
    /// The requester already holds the key on the scope for as long as asked.
    /// </summary>
    [JsonPropertyName("held_by_target")]
    public required bool HeldByTarget { get; init; }

    /// <summary>The <c>key</c> property.</summary>
    [JsonPropertyName("key")]
    public required string Key { get; init; }

    /// <summary>
    /// The key mints a credential that keeps working after the access that
    /// created it ends (so an approver must hold it permanently).
    /// </summary>
    [JsonPropertyName("outlives_access")]
    public required bool OutlivesAccess { get; init; }

    /// <summary>
    /// Why the key is risky. No tag on a key the release does not know reads as
    /// "unknown impact" and counts as sensitive.
    /// </summary>
    [JsonPropertyName("risk_tags")]
    public required IReadOnlyList<RiskTag> RiskTags { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(ImpactKey? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Description, other.Description)
        && global::Hyperfluid.Equality.Equal(HeldByTarget, other.HeldByTarget)
        && global::Hyperfluid.Equality.Equal(Key, other.Key)
        && global::Hyperfluid.Equality.Equal(OutlivesAccess, other.OutlivesAccess)
        && global::Hyperfluid.Equality.Equal(RiskTags, other.RiskTags)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Description));
        hash.Add(global::Hyperfluid.Equality.Hash(HeldByTarget));
        hash.Add(global::Hyperfluid.Equality.Hash(Key));
        hash.Add(global::Hyperfluid.Equality.Hash(OutlivesAccess));
        hash.Add(global::Hyperfluid.Equality.Hash(RiskTags));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

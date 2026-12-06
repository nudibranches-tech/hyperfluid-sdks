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
/// How many lines answer each question, over the lines the environment and
/// principal filters keep, whatever the filter of the page.
/// </summary>
public sealed partial record InventoryCounts
{
    /// <summary>The <c>changed_without_request</c> property.</summary>
    [JsonPropertyName("changed_without_request")]
    public required int ChangedWithoutRequest { get; init; }

    /// <summary>The <c>direct_outside_groups</c> property.</summary>
    [JsonPropertyName("direct_outside_groups")]
    public required int DirectOutsideGroups { get; init; }

    /// <summary>The <c>ending_in_7_days</c> property.</summary>
    [JsonPropertyName("ending_in_7_days")]
    public required int EndingIn7Days { get; init; }

    /// <summary>The <c>roles_changed_since_request</c> property.</summary>
    [JsonPropertyName("roles_changed_since_request")]
    public required int RolesChangedSinceRequest { get; init; }

    /// <summary>The <c>sensitive_holders</c> property.</summary>
    [JsonPropertyName("sensitive_holders")]
    public required int SensitiveHolders { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(InventoryCounts? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(ChangedWithoutRequest, other.ChangedWithoutRequest)
        && global::Hyperfluid.Equality.Equal(DirectOutsideGroups, other.DirectOutsideGroups)
        && global::Hyperfluid.Equality.Equal(EndingIn7Days, other.EndingIn7Days)
        && global::Hyperfluid.Equality.Equal(RolesChangedSinceRequest, other.RolesChangedSinceRequest)
        && global::Hyperfluid.Equality.Equal(SensitiveHolders, other.SensitiveHolders)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(ChangedWithoutRequest));
        hash.Add(global::Hyperfluid.Equality.Hash(DirectOutsideGroups));
        hash.Add(global::Hyperfluid.Equality.Hash(EndingIn7Days));
        hash.Add(global::Hyperfluid.Equality.Hash(RolesChangedSinceRequest));
        hash.Add(global::Hyperfluid.Equality.Hash(SensitiveHolders));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

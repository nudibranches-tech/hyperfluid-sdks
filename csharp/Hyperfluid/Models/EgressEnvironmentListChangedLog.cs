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
/// An environment's egress list changed: it follows its organization, or keeps
/// its own list of <c>entries</c> entries.
/// </summary>
public sealed partial record EgressEnvironmentListChangedLog
{
    /// <summary>The <c>entries</c> property.</summary>
    [JsonPropertyName("entries")]
    public required int Entries { get; init; }

    /// <summary>The <c>follows_organization</c> property.</summary>
    [JsonPropertyName("follows_organization")]
    public required bool FollowsOrganization { get; init; }

    /// <summary>The <c>harbor_id</c> property.</summary>
    [JsonPropertyName("harbor_id")]
    public required Guid HarborId { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(EgressEnvironmentListChangedLog? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Entries, other.Entries)
        && global::Hyperfluid.Equality.Equal(FollowsOrganization, other.FollowsOrganization)
        && global::Hyperfluid.Equality.Equal(HarborId, other.HarborId)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Entries));
        hash.Add(global::Hyperfluid.Equality.Hash(FollowsOrganization));
        hash.Add(global::Hyperfluid.Equality.Hash(HarborId));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>HarborEgressResponse</c> object.</summary>
public sealed partial record HarborEgressResponse
{
    /// <summary>The <c>follows_organization</c> property.</summary>
    [JsonPropertyName("follows_organization")]
    public required bool FollowsOrganization { get; init; }

    /// <summary>The <c>items</c> property.</summary>
    [JsonPropertyName("items")]
    public required IReadOnlyList<LevelItemDto> Items { get; init; }

    /// <summary>
    /// The list it names does not exist: the environment holds nothing.
    /// </summary>
    [JsonPropertyName("list_missing")]
    public required bool ListMissing { get; init; }

    /// <summary>
    /// The environment's own list, when it keeps one.
    /// </summary>
    [JsonPropertyName("list_name")]
    public string? ListName { get; init; }

    /// <summary>
    /// The attachable lists (never the environment's own list).
    /// </summary>
    [JsonPropertyName("lists")]
    public required IReadOnlyList<EgressListDto> Lists { get; init; }

    /// <summary>
    /// Entries of the environment's own list the organization does not hold.
    /// </summary>
    [JsonPropertyName("not_covered")]
    public required IReadOnlyList<HarborEgressEntryDto> NotCovered { get; init; }

    /// <summary>The <c>report</c> property.</summary>
    [JsonPropertyName("report")]
    public required EgressLevelReportDto Report { get; init; }

    /// <summary>
    /// The version of the environment's own list as read, when it keeps
    /// one. Give it back as <c>resource_version</c> on the level write (409
    /// <c>concurrent_write</c> when the list changed since).
    /// </summary>
    [JsonPropertyName("resource_version")]
    public string? ResourceVersion { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(HarborEgressResponse? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(FollowsOrganization, other.FollowsOrganization)
        && global::Hyperfluid.Equality.Equal(Items, other.Items)
        && global::Hyperfluid.Equality.Equal(ListMissing, other.ListMissing)
        && global::Hyperfluid.Equality.Equal(ListName, other.ListName)
        && global::Hyperfluid.Equality.Equal(Lists, other.Lists)
        && global::Hyperfluid.Equality.Equal(NotCovered, other.NotCovered)
        && global::Hyperfluid.Equality.Equal(Report, other.Report)
        && global::Hyperfluid.Equality.Equal(ResourceVersion, other.ResourceVersion)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(FollowsOrganization));
        hash.Add(global::Hyperfluid.Equality.Hash(Items));
        hash.Add(global::Hyperfluid.Equality.Hash(ListMissing));
        hash.Add(global::Hyperfluid.Equality.Hash(ListName));
        hash.Add(global::Hyperfluid.Equality.Hash(Lists));
        hash.Add(global::Hyperfluid.Equality.Hash(NotCovered));
        hash.Add(global::Hyperfluid.Equality.Hash(Report));
        hash.Add(global::Hyperfluid.Equality.Hash(ResourceVersion));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

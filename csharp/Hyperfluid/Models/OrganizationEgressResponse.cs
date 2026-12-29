// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>OrganizationEgressResponse</c> object.</summary>
public sealed partial record OrganizationEgressResponse
{
    /// <summary>
    /// Applied rules an environment with its own list dropped: <c>"&lt;environment slug&gt;: &lt;destination&gt;"</c>.
    /// </summary>
    [JsonPropertyName("dropped_applied")]
    public required IReadOnlyList<string> DroppedApplied { get; init; }

    /// <summary>The <c>follows_platform</c> property.</summary>
    [JsonPropertyName("follows_platform")]
    public required bool FollowsPlatform { get; init; }

    /// <summary>The <c>items</c> property.</summary>
    [JsonPropertyName("items")]
    public required IReadOnlyList<LevelItemDto> Items { get; init; }

    /// <summary>
    /// The list it names does not exist: the organization holds nothing.
    /// </summary>
    [JsonPropertyName("list_missing")]
    public required bool ListMissing { get; init; }

    /// <summary>
    /// The organization's own list, when it keeps one.
    /// </summary>
    [JsonPropertyName("list_name")]
    public string? ListName { get; init; }

    /// <summary>
    /// Empty when following the platform.
    /// </summary>
    [JsonPropertyName("offers")]
    public required IReadOnlyList<EgressOfferDto> Offers { get; init; }

    /// <summary>
    /// What the platform opened for this organization alone.
    /// </summary>
    [JsonPropertyName("openings")]
    public required IReadOnlyList<EgressOpeningDto> Openings { get; init; }

    /// <summary>The <c>report</c> property.</summary>
    [JsonPropertyName("report")]
    public required EgressLevelReportDto Report { get; init; }

    /// <summary>
    /// What every workload of the organization reaches, whatever the lists.
    /// </summary>
    [JsonPropertyName("required")]
    public required IReadOnlyList<EgressRequiredRuleDto> Required { get; init; }

    /// <summary>
    /// The version of the organization's own list as read, when it keeps
    /// one. Give it back as <c>resource_version</c> on the level write: a list
    /// that changed since (an entry a reviewer accepted) is not overwritten
    /// (409 <c>concurrent_write</c>).
    /// </summary>
    [JsonPropertyName("resource_version")]
    public string? ResourceVersion { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(OrganizationEgressResponse? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(DroppedApplied, other.DroppedApplied)
        && global::Hyperfluid.Equality.Equal(FollowsPlatform, other.FollowsPlatform)
        && global::Hyperfluid.Equality.Equal(Items, other.Items)
        && global::Hyperfluid.Equality.Equal(ListMissing, other.ListMissing)
        && global::Hyperfluid.Equality.Equal(ListName, other.ListName)
        && global::Hyperfluid.Equality.Equal(Offers, other.Offers)
        && global::Hyperfluid.Equality.Equal(Openings, other.Openings)
        && global::Hyperfluid.Equality.Equal(Report, other.Report)
        && global::Hyperfluid.Equality.Equal(Required, other.Required)
        && global::Hyperfluid.Equality.Equal(ResourceVersion, other.ResourceVersion)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(DroppedApplied));
        hash.Add(global::Hyperfluid.Equality.Hash(FollowsPlatform));
        hash.Add(global::Hyperfluid.Equality.Hash(Items));
        hash.Add(global::Hyperfluid.Equality.Hash(ListMissing));
        hash.Add(global::Hyperfluid.Equality.Hash(ListName));
        hash.Add(global::Hyperfluid.Equality.Hash(Offers));
        hash.Add(global::Hyperfluid.Equality.Hash(Openings));
        hash.Add(global::Hyperfluid.Equality.Hash(Report));
        hash.Add(global::Hyperfluid.Equality.Hash(Required));
        hash.Add(global::Hyperfluid.Equality.Hash(ResourceVersion));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

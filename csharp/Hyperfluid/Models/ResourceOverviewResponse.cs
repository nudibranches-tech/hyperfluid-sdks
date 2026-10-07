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
/// One line of the org overview: the total across the organization plus the
/// slugs of the harbors that hold at least one. <c>harbors</c> is empty and
/// <c>is_org_wide</c> is <c>true</c> for resources that are not harbor-scoped (pipelines,
/// dashboards, model servings) — their list pages are org-wide, so the home
/// card links into the currently selected harbor.
/// </summary>
public sealed partial record ResourceOverviewResponse
{
    /// <summary>
    /// Total across the organization.
    /// </summary>
    [JsonPropertyName("count")]
    public required long Count { get; init; }

    /// <summary>
    /// Distinct slugs of the harbors holding at least one (empty when org-wide).
    /// </summary>
    [JsonPropertyName("harbors")]
    public required IReadOnlyList<string> Harbors { get; init; }

    /// <summary>
    /// <c>true</c> for org-wide resources with no harbor association.
    /// </summary>
    [JsonPropertyName("is_org_wide")]
    public required bool IsOrgWide { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(ResourceOverviewResponse? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Count, other.Count)
        && global::Hyperfluid.Equality.Equal(Harbors, other.Harbors)
        && global::Hyperfluid.Equality.Equal(IsOrgWide, other.IsOrgWide)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Count));
        hash.Add(global::Hyperfluid.Equality.Hash(Harbors));
        hash.Add(global::Hyperfluid.Equality.Hash(IsOrgWide));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

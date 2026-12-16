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
/// What the org home shows, for the calling member only.
/// </summary>
public sealed partial record OrgHomeResponse
{
    /// <summary>
    /// Failing, or in progress for over 30 minutes: counted from creation while a resource created in the last 24 hours is still being created, otherwise from the phase start where the kind records one; failing first, then the most recent phase, at most 20.
    /// </summary>
    [JsonPropertyName("attention")]
    public required IReadOnlyList<AttentionItem> Attention { get; init; }

    /// <summary>
    /// Every resource that is failing or in progress too long, not capped at the 20 listed.
    /// </summary>
    [JsonPropertyName("attention_total")]
    public required long AttentionTotal { get; init; }

    /// <summary>The <c>counts</c> property.</summary>
    [JsonPropertyName("counts")]
    public required IReadOnlyList<KindCount> Counts { get; init; }

    /// <summary>
    /// Resources created in the last 7 days.
    /// </summary>
    [JsonPropertyName("created_this_week")]
    public required long CreatedThisWeek { get; init; }

    /// <summary>
    /// The environments the caller may read.
    /// </summary>
    [JsonPropertyName("environments")]
    public required IReadOnlyList<EnvironmentModel> Environments { get; init; }

    /// <summary>
    /// Whether the organization has any environment at all, readable or not.
    /// </summary>
    [JsonPropertyName("organization_has_environments")]
    public required bool OrganizationHasEnvironments { get; init; }

    /// <summary>
    /// Created in the last 7 days, newest first, at most 10.
    /// </summary>
    [JsonPropertyName("recent")]
    public required IReadOnlyList<RecentItem> Recent { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(OrgHomeResponse? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Attention, other.Attention)
        && global::Hyperfluid.Equality.Equal(AttentionTotal, other.AttentionTotal)
        && global::Hyperfluid.Equality.Equal(Counts, other.Counts)
        && global::Hyperfluid.Equality.Equal(CreatedThisWeek, other.CreatedThisWeek)
        && global::Hyperfluid.Equality.Equal(Environments, other.Environments)
        && global::Hyperfluid.Equality.Equal(OrganizationHasEnvironments, other.OrganizationHasEnvironments)
        && global::Hyperfluid.Equality.Equal(Recent, other.Recent)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Attention));
        hash.Add(global::Hyperfluid.Equality.Hash(AttentionTotal));
        hash.Add(global::Hyperfluid.Equality.Hash(Counts));
        hash.Add(global::Hyperfluid.Equality.Hash(CreatedThisWeek));
        hash.Add(global::Hyperfluid.Equality.Hash(Environments));
        hash.Add(global::Hyperfluid.Equality.Hash(OrganizationHasEnvironments));
        hash.Add(global::Hyperfluid.Equality.Hash(Recent));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

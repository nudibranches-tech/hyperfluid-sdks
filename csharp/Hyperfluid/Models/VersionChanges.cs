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
/// What a version changes since the version in use, as an approver reads it. A <c>*_before</c> field is
/// absent on a first version (nothing in use) and present otherwise, equal or not.
/// </summary>
public sealed partial record VersionChanges
{
    /// <summary>The <c>checks</c> property.</summary>
    [JsonPropertyName("checks")]
    public required Coverage Checks { get; init; }

    /// <summary>
    /// The parts exposed on their public route, so reachable from outside the organization.
    /// </summary>
    [JsonPropertyName("exposed")]
    public required IReadOnlyList<string> Exposed { get; init; }

    /// <summary>The <c>exposed_before</c> property.</summary>
    [JsonPropertyName("exposed_before")]
    public IReadOnlyList<string>? ExposedBefore { get; init; }

    /// <summary>
    /// The release Production runs; absent for a first version.
    /// </summary>
    [JsonPropertyName("in_use_release_id")]
    public Guid? InUseReleaseId { get; init; }

    /// <summary>The <c>items</c> property.</summary>
    [JsonPropertyName("items")]
    public required ItemCounts Items { get; init; }

    /// <summary>
    /// The monthly ceiling of the app's model keys in Production, in credits.
    /// </summary>
    [JsonPropertyName("monthly_credits")]
    public required long MonthlyCredits { get; init; }

    /// <summary>The <c>monthly_credits_before</c> property.</summary>
    [JsonPropertyName("monthly_credits_before")]
    public long? MonthlyCreditsBefore { get; init; }

    /// <summary>
    /// The resources added, removed, or whose model changed.
    /// </summary>
    [JsonPropertyName("resources")]
    public required IReadOnlyList<ResourceChange> Resources { get; init; }

    /// <summary>The <c>screens</c> property.</summary>
    [JsonPropertyName("screens")]
    public required IReadOnlyList<ScreenChange> Screens { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(VersionChanges? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Checks, other.Checks)
        && global::Hyperfluid.Equality.Equal(Exposed, other.Exposed)
        && global::Hyperfluid.Equality.Equal(ExposedBefore, other.ExposedBefore)
        && global::Hyperfluid.Equality.Equal(InUseReleaseId, other.InUseReleaseId)
        && global::Hyperfluid.Equality.Equal(Items, other.Items)
        && global::Hyperfluid.Equality.Equal(MonthlyCredits, other.MonthlyCredits)
        && global::Hyperfluid.Equality.Equal(MonthlyCreditsBefore, other.MonthlyCreditsBefore)
        && global::Hyperfluid.Equality.Equal(Resources, other.Resources)
        && global::Hyperfluid.Equality.Equal(Screens, other.Screens)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Checks));
        hash.Add(global::Hyperfluid.Equality.Hash(Exposed));
        hash.Add(global::Hyperfluid.Equality.Hash(ExposedBefore));
        hash.Add(global::Hyperfluid.Equality.Hash(InUseReleaseId));
        hash.Add(global::Hyperfluid.Equality.Hash(Items));
        hash.Add(global::Hyperfluid.Equality.Hash(MonthlyCredits));
        hash.Add(global::Hyperfluid.Equality.Hash(MonthlyCreditsBefore));
        hash.Add(global::Hyperfluid.Equality.Hash(Resources));
        hash.Add(global::Hyperfluid.Equality.Hash(Screens));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

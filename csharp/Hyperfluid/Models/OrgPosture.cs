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
/// Per-org (or platform/unattributed bucket) aggregate posture tile.
/// </summary>
public sealed partial record OrgPosture
{
    /// <summary>The <c>best_risk_tier</c> property.</summary>
    [JsonPropertyName("best_risk_tier")]
    public required int BestRiskTier { get; init; }

    /// <summary>The <c>critical</c> property.</summary>
    [JsonPropertyName("critical")]
    public required long Critical { get; init; }

    /// <summary>The <c>exposed_with_critical</c> property.</summary>
    [JsonPropertyName("exposed_with_critical")]
    public required long ExposedWithCritical { get; init; }

    /// <summary>The <c>fixable</c> property.</summary>
    [JsonPropertyName("fixable")]
    public required long Fixable { get; init; }

    /// <summary>The <c>high</c> property.</summary>
    [JsonPropertyName("high")]
    public required long High { get; init; }

    /// <summary>The <c>images</c> property.</summary>
    [JsonPropertyName("images")]
    public required long Images { get; init; }

    /// <summary>The <c>name</c> property.</summary>
    [JsonPropertyName("name")]
    public string? Name { get; init; }

    /// <summary>The <c>no_policy</c> property.</summary>
    [JsonPropertyName("no_policy")]
    public required long NoPolicy { get; init; }

    /// <summary>The <c>organization_id</c> property.</summary>
    [JsonPropertyName("organization_id")]
    public Guid? OrganizationId { get; init; }

    /// <summary>
    /// <c>true</c> for the platform bucket, <c>false</c> for unattributed, <c>None</c> for a
    /// real organization.
    /// </summary>
    [JsonPropertyName("platform")]
    public bool? Platform { get; init; }

    /// <summary>The <c>slug</c> property.</summary>
    [JsonPropertyName("slug")]
    public string? Slug { get; init; }

    /// <summary>The <c>stale_scans</c> property.</summary>
    [JsonPropertyName("stale_scans")]
    public required long StaleScans { get; init; }

    /// <summary>The <c>workloads</c> property.</summary>
    [JsonPropertyName("workloads")]
    public required long Workloads { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(OrgPosture? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(BestRiskTier, other.BestRiskTier)
        && global::Hyperfluid.Equality.Equal(Critical, other.Critical)
        && global::Hyperfluid.Equality.Equal(ExposedWithCritical, other.ExposedWithCritical)
        && global::Hyperfluid.Equality.Equal(Fixable, other.Fixable)
        && global::Hyperfluid.Equality.Equal(High, other.High)
        && global::Hyperfluid.Equality.Equal(Images, other.Images)
        && global::Hyperfluid.Equality.Equal(Name, other.Name)
        && global::Hyperfluid.Equality.Equal(NoPolicy, other.NoPolicy)
        && global::Hyperfluid.Equality.Equal(OrganizationId, other.OrganizationId)
        && global::Hyperfluid.Equality.Equal(Platform, other.Platform)
        && global::Hyperfluid.Equality.Equal(Slug, other.Slug)
        && global::Hyperfluid.Equality.Equal(StaleScans, other.StaleScans)
        && global::Hyperfluid.Equality.Equal(Workloads, other.Workloads)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(BestRiskTier));
        hash.Add(global::Hyperfluid.Equality.Hash(Critical));
        hash.Add(global::Hyperfluid.Equality.Hash(ExposedWithCritical));
        hash.Add(global::Hyperfluid.Equality.Hash(Fixable));
        hash.Add(global::Hyperfluid.Equality.Hash(High));
        hash.Add(global::Hyperfluid.Equality.Hash(Images));
        hash.Add(global::Hyperfluid.Equality.Hash(Name));
        hash.Add(global::Hyperfluid.Equality.Hash(NoPolicy));
        hash.Add(global::Hyperfluid.Equality.Hash(OrganizationId));
        hash.Add(global::Hyperfluid.Equality.Hash(Platform));
        hash.Add(global::Hyperfluid.Equality.Hash(Slug));
        hash.Add(global::Hyperfluid.Equality.Hash(StaleScans));
        hash.Add(global::Hyperfluid.Equality.Hash(Workloads));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

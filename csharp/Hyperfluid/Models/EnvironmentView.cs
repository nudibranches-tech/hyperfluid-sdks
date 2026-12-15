// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>EnvironmentView</c> object.</summary>
public sealed partial record EnvironmentView
{
    /// <summary>The <c>access</c> property.</summary>
    [JsonPropertyName("access")]
    public AccessFacts? Access { get; init; }

    /// <summary>
    /// Every app it runs, one per part; empty before a pin of a multi-part release, where
    /// <c>container_app_id</c> is its only app.
    /// </summary>
    [JsonPropertyName("apps")]
    public IReadOnlyList<PlaceAppView>? Apps { get; init; }

    /// <summary>The <c>checks</c> property.</summary>
    [JsonPropertyName("checks")]
    public CheckRun? Checks { get; init; }

    /// <summary>The <c>container_app_id</c> property.</summary>
    [JsonPropertyName("container_app_id")]
    public Guid? ContainerAppId { get; init; }

    /// <summary>The <c>decommission</c> property.</summary>
    [JsonPropertyName("decommission")]
    public DecommissionView? Decommission { get; init; }

    /// <summary>
    /// The Examples of the Spec version the pinned release is made of: a check run reads as "N of
    /// M checked" against it. Absent when nothing is pinned.
    /// </summary>
    [JsonPropertyName("examples")]
    public int? Examples { get; init; }

    /// <summary>The <c>harbor</c> property.</summary>
    [JsonPropertyName("harbor")]
    public EnvironmentHarbor? Harbor { get; init; }

    /// <summary>The <c>kind</c> property.</summary>
    [JsonPropertyName("kind")]
    public required EnvironmentKind Kind { get; init; }

    /// <summary>The <c>observation</c> property.</summary>
    [JsonPropertyName("observation")]
    public required Observation Observation { get; init; }

    /// <summary>The <c>pinned</c> property.</summary>
    [JsonPropertyName("pinned")]
    public ReleaseSummary? Pinned { get; init; }

    /// <summary>The <c>pinned_at</c> property.</summary>
    [JsonPropertyName("pinned_at")]
    public DateTimeOffset? PinnedAt { get; init; }

    /// <summary>The <c>pinned_by</c> property.</summary>
    [JsonPropertyName("pinned_by")]
    public Guid? PinnedBy { get; init; }

    /// <summary>The <c>plan</c> property.</summary>
    [JsonPropertyName("plan")]
    public PinPlan? Plan { get; init; }

    /// <summary>
    /// Its infrastructure (Postgres, buckets), from the ledger.
    /// </summary>
    [JsonPropertyName("resources")]
    public IReadOnlyList<PlaceResourceView>? Resources { get; init; }

    /// <summary>
    /// The release hash the reviewer saw when this release went to Production.
    /// </summary>
    [JsonPropertyName("reviewed_hash")]
    public string? ReviewedHash { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(EnvironmentView? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Access, other.Access)
        && global::Hyperfluid.Equality.Equal(Apps, other.Apps)
        && global::Hyperfluid.Equality.Equal(Checks, other.Checks)
        && global::Hyperfluid.Equality.Equal(ContainerAppId, other.ContainerAppId)
        && global::Hyperfluid.Equality.Equal(Decommission, other.Decommission)
        && global::Hyperfluid.Equality.Equal(Examples, other.Examples)
        && global::Hyperfluid.Equality.Equal(Harbor, other.Harbor)
        && global::Hyperfluid.Equality.Equal(Kind, other.Kind)
        && global::Hyperfluid.Equality.Equal(Observation, other.Observation)
        && global::Hyperfluid.Equality.Equal(Pinned, other.Pinned)
        && global::Hyperfluid.Equality.Equal(PinnedAt, other.PinnedAt)
        && global::Hyperfluid.Equality.Equal(PinnedBy, other.PinnedBy)
        && global::Hyperfluid.Equality.Equal(Plan, other.Plan)
        && global::Hyperfluid.Equality.Equal(Resources, other.Resources)
        && global::Hyperfluid.Equality.Equal(ReviewedHash, other.ReviewedHash)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Access));
        hash.Add(global::Hyperfluid.Equality.Hash(Apps));
        hash.Add(global::Hyperfluid.Equality.Hash(Checks));
        hash.Add(global::Hyperfluid.Equality.Hash(ContainerAppId));
        hash.Add(global::Hyperfluid.Equality.Hash(Decommission));
        hash.Add(global::Hyperfluid.Equality.Hash(Examples));
        hash.Add(global::Hyperfluid.Equality.Hash(Harbor));
        hash.Add(global::Hyperfluid.Equality.Hash(Kind));
        hash.Add(global::Hyperfluid.Equality.Hash(Observation));
        hash.Add(global::Hyperfluid.Equality.Hash(Pinned));
        hash.Add(global::Hyperfluid.Equality.Hash(PinnedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(PinnedBy));
        hash.Add(global::Hyperfluid.Equality.Hash(Plan));
        hash.Add(global::Hyperfluid.Equality.Hash(Resources));
        hash.Add(global::Hyperfluid.Equality.Hash(ReviewedHash));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

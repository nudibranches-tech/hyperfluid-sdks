// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>OrganizationWorkloadView</c> object.</summary>
public sealed partial record OrganizationWorkloadView
{
    /// <summary>
    /// Per-harbor rollup within this view, so a console harbor page doesn't
    /// need a second round trip — computed from <c>workloads</c> above, not a
    /// separate query.
    /// </summary>
    [JsonPropertyName("harbors")]
    public required IReadOnlyList<HarborPosture> Harbors { get; init; }

    /// <summary>The <c>pipeline</c> property.</summary>
    [JsonPropertyName("pipeline")]
    public required ScanPipelineHealth Pipeline { get; init; }

    /// <summary>The <c>posture</c> property.</summary>
    [JsonPropertyName("posture")]
    public required OrgPosture Posture { get; init; }

    /// <summary>
    /// Org/bucket-scoped: <c>%</c> of THIS view's own distinct digests currently
    /// <c>Fresh</c> under the org's effective interval (mirrors the platform-wide
    /// <c>WorkloadSecurityTiles::scanned_within_schedule_pct</c>, narrowed to this
    /// view).
    /// </summary>
    [JsonPropertyName("scanned_within_schedule_pct")]
    public required double ScannedWithinSchedulePct { get; init; }

    /// <summary>
    /// This view's own stale images (narrowed from the platform-wide
    /// <c>WorkloadSecurityOverview.stale</c>), worst-first.
    /// </summary>
    [JsonPropertyName("stale")]
    public required IReadOnlyList<ImagePosture> Stale { get; init; }

    /// <summary>The <c>workloads</c> property.</summary>
    [JsonPropertyName("workloads")]
    public required IReadOnlyList<WorkloadRow> Workloads { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(OrganizationWorkloadView? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Harbors, other.Harbors)
        && global::Hyperfluid.Equality.Equal(Pipeline, other.Pipeline)
        && global::Hyperfluid.Equality.Equal(Posture, other.Posture)
        && global::Hyperfluid.Equality.Equal(ScannedWithinSchedulePct, other.ScannedWithinSchedulePct)
        && global::Hyperfluid.Equality.Equal(Stale, other.Stale)
        && global::Hyperfluid.Equality.Equal(Workloads, other.Workloads)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Harbors));
        hash.Add(global::Hyperfluid.Equality.Hash(Pipeline));
        hash.Add(global::Hyperfluid.Equality.Hash(Posture));
        hash.Add(global::Hyperfluid.Equality.Hash(ScannedWithinSchedulePct));
        hash.Add(global::Hyperfluid.Equality.Hash(Stale));
        hash.Add(global::Hyperfluid.Equality.Hash(Workloads));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

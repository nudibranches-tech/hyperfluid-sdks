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
/// One digest's cross-workload posture, the <c>top_images</c>/<c>stale</c> row shape.
/// </summary>
public sealed partial record ImagePosture
{
    /// <summary>The <c>counts</c> property.</summary>
    [JsonPropertyName("counts")]
    public required VulnerabilityCounts Counts { get; init; }

    /// <summary>The <c>digest</c> property.</summary>
    [JsonPropertyName("digest")]
    public required string Digest { get; init; }

    /// <summary>The <c>fixable</c> property.</summary>
    [JsonPropertyName("fixable")]
    public required FixableCounts Fixable { get; init; }

    /// <summary>The <c>image_ref</c> property.</summary>
    [JsonPropertyName("image_ref")]
    public required string ImageRef { get; init; }

    /// <summary>The <c>organizations</c> property.</summary>
    [JsonPropertyName("organizations")]
    public required IReadOnlyList<OrgRef> Organizations { get; init; }

    /// <summary>The <c>scan_state</c> property.</summary>
    [JsonPropertyName("scan_state")]
    public required ScanState ScanState { get; init; }

    /// <summary>The <c>scanned_at</c> property.</summary>
    [JsonPropertyName("scanned_at")]
    public DateTimeOffset? ScannedAt { get; init; }

    /// <summary>The <c>severity_max</c> property.</summary>
    [JsonPropertyName("severity_max")]
    public string? SeverityMax { get; init; }

    /// <summary>The <c>workloads</c> property.</summary>
    [JsonPropertyName("workloads")]
    public required long Workloads { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(ImagePosture? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Counts, other.Counts)
        && global::Hyperfluid.Equality.Equal(Digest, other.Digest)
        && global::Hyperfluid.Equality.Equal(Fixable, other.Fixable)
        && global::Hyperfluid.Equality.Equal(ImageRef, other.ImageRef)
        && global::Hyperfluid.Equality.Equal(Organizations, other.Organizations)
        && global::Hyperfluid.Equality.Equal(ScanState, other.ScanState)
        && global::Hyperfluid.Equality.Equal(ScannedAt, other.ScannedAt)
        && global::Hyperfluid.Equality.Equal(SeverityMax, other.SeverityMax)
        && global::Hyperfluid.Equality.Equal(Workloads, other.Workloads)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Counts));
        hash.Add(global::Hyperfluid.Equality.Hash(Digest));
        hash.Add(global::Hyperfluid.Equality.Hash(Fixable));
        hash.Add(global::Hyperfluid.Equality.Hash(ImageRef));
        hash.Add(global::Hyperfluid.Equality.Hash(Organizations));
        hash.Add(global::Hyperfluid.Equality.Hash(ScanState));
        hash.Add(global::Hyperfluid.Equality.Hash(ScannedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(SeverityMax));
        hash.Add(global::Hyperfluid.Equality.Hash(Workloads));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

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
/// Backup state of one volume.
/// </summary>
public sealed partial record VolumeBackupCoverageResponse
{
    /// <summary>
    /// The backup target's name while the points go to the one the app or workstation picked.
    /// </summary>
    [JsonPropertyName("backup_target")]
    public string? BackupTarget { get; init; }

    /// <summary>The <c>claim_name</c> property.</summary>
    [JsonPropertyName("claim_name")]
    public required string ClaimName { get; init; }

    /// <summary>
    /// Scheduled runs that failed in a row.
    /// </summary>
    [JsonPropertyName("consecutive_failures")]
    public required int ConsecutiveFailures { get; init; }

    /// <summary>The <c>coverage</c> property.</summary>
    [JsonPropertyName("coverage")]
    public VolumeBackupCoverageState? Coverage { get; init; }

    /// <summary>
    /// A point of this volume is being taken.
    /// </summary>
    [JsonPropertyName("in_flight")]
    public required bool InFlight { get; init; }

    /// <summary>The <c>last_success_at</c> property.</summary>
    [JsonPropertyName("last_success_at")]
    public DateTimeOffset? LastSuccessAt { get; init; }

    /// <summary>The <c>location_kind</c> property.</summary>
    [JsonPropertyName("location_kind")]
    public VolumeBackupLocationKind? LocationKind { get; init; }

    /// <summary>The <c>next_run_at</c> property.</summary>
    [JsonPropertyName("next_run_at")]
    public DateTimeOffset? NextRunAt { get; init; }

    /// <summary>
    /// Completed points of this volume name, deleted ones of earlier volumes included.
    /// </summary>
    [JsonPropertyName("point_count")]
    public required int PointCount { get; init; }

    /// <summary>The <c>source_kind</c> property.</summary>
    [JsonPropertyName("source_kind")]
    public required VolumeBackupSourceKind SourceKind { get; init; }

    /// <summary>The <c>source_name</c> property.</summary>
    [JsonPropertyName("source_name")]
    public required string SourceName { get; init; }

    /// <summary>The <c>uncovered_reason</c> property.</summary>
    [JsonPropertyName("uncovered_reason")]
    public VolumeBackupUncoveredReason? UncoveredReason { get; init; }

    /// <summary>
    /// A workstation's volume: only its owner sees it.
    /// </summary>
    [JsonPropertyName("workspace")]
    public required bool Workspace { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(VolumeBackupCoverageResponse? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(BackupTarget, other.BackupTarget)
        && global::Hyperfluid.Equality.Equal(ClaimName, other.ClaimName)
        && global::Hyperfluid.Equality.Equal(ConsecutiveFailures, other.ConsecutiveFailures)
        && global::Hyperfluid.Equality.Equal(Coverage, other.Coverage)
        && global::Hyperfluid.Equality.Equal(InFlight, other.InFlight)
        && global::Hyperfluid.Equality.Equal(LastSuccessAt, other.LastSuccessAt)
        && global::Hyperfluid.Equality.Equal(LocationKind, other.LocationKind)
        && global::Hyperfluid.Equality.Equal(NextRunAt, other.NextRunAt)
        && global::Hyperfluid.Equality.Equal(PointCount, other.PointCount)
        && global::Hyperfluid.Equality.Equal(SourceKind, other.SourceKind)
        && global::Hyperfluid.Equality.Equal(SourceName, other.SourceName)
        && global::Hyperfluid.Equality.Equal(UncoveredReason, other.UncoveredReason)
        && global::Hyperfluid.Equality.Equal(Workspace, other.Workspace)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(BackupTarget));
        hash.Add(global::Hyperfluid.Equality.Hash(ClaimName));
        hash.Add(global::Hyperfluid.Equality.Hash(ConsecutiveFailures));
        hash.Add(global::Hyperfluid.Equality.Hash(Coverage));
        hash.Add(global::Hyperfluid.Equality.Hash(InFlight));
        hash.Add(global::Hyperfluid.Equality.Hash(LastSuccessAt));
        hash.Add(global::Hyperfluid.Equality.Hash(LocationKind));
        hash.Add(global::Hyperfluid.Equality.Hash(NextRunAt));
        hash.Add(global::Hyperfluid.Equality.Hash(PointCount));
        hash.Add(global::Hyperfluid.Equality.Hash(SourceKind));
        hash.Add(global::Hyperfluid.Equality.Hash(SourceName));
        hash.Add(global::Hyperfluid.Equality.Hash(UncoveredReason));
        hash.Add(global::Hyperfluid.Equality.Hash(Workspace));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

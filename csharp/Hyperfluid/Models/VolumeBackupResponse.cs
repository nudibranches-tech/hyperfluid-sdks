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
/// One restore point.
/// </summary>
public sealed partial record VolumeBackupResponse
{
    /// <summary>
    /// The volume (<c>PersistentVolumeClaim</c>) it was taken from. Points of a volume deleted and
    /// re-created under the same name share it.
    /// </summary>
    [JsonPropertyName("claim_name")]
    public required string ClaimName { get; init; }

    /// <summary>The <c>completed_at</c> property.</summary>
    [JsonPropertyName("completed_at")]
    public DateTimeOffset? CompletedAt { get; init; }

    /// <summary>The <c>created_at</c> property.</summary>
    [JsonPropertyName("created_at")]
    public DateTimeOffset? CreatedAt { get; init; }

    /// <summary>
    /// Why a failed point failed, in plain words.
    /// </summary>
    [JsonPropertyName("error")]
    public string? Error { get; init; }

    /// <summary>
    /// The point is not finished yet.
    /// </summary>
    [JsonPropertyName("in_flight")]
    public required bool InFlight { get; init; }

    /// <summary>The <c>location_kind</c> property.</summary>
    [JsonPropertyName("location_kind")]
    public VolumeBackupLocationKind? LocationKind { get; init; }

    /// <summary>
    /// External points cannot be deleted before this time.
    /// </summary>
    [JsonPropertyName("locked_until")]
    public DateTimeOffset? LockedUntil { get; init; }

    /// <summary>
    /// The point's name, unique in its environment.
    /// </summary>
    [JsonPropertyName("name")]
    public required string Name { get; init; }

    /// <summary>The <c>origin</c> property.</summary>
    [JsonPropertyName("origin")]
    public required VolumeBackupPointOrigin Origin { get; init; }

    /// <summary>The <c>phase</c> property.</summary>
    [JsonPropertyName("phase")]
    public VolumeBackupPointPhase? Phase { get; init; }

    /// <summary>
    /// Size of the volume a restore needs.
    /// </summary>
    [JsonPropertyName("restore_size_bytes")]
    public long? RestoreSizeBytes { get; init; }

    /// <summary>
    /// Bytes the point holds.
    /// </summary>
    [JsonPropertyName("size_bytes")]
    public long? SizeBytes { get; init; }

    /// <summary>
    /// When the volume was captured.
    /// </summary>
    [JsonPropertyName("snapshot_time")]
    public DateTimeOffset? SnapshotTime { get; init; }

    /// <summary>The <c>source_kind</c> property.</summary>
    [JsonPropertyName("source_kind")]
    public required VolumeBackupSourceKind SourceKind { get; init; }

    /// <summary>
    /// The app or workstation, which may no longer exist.
    /// </summary>
    [JsonPropertyName("source_name")]
    public required string SourceName { get; init; }

    /// <summary>
    /// A workstation's point: only its owner sees it.
    /// </summary>
    [JsonPropertyName("workspace")]
    public required bool Workspace { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(VolumeBackupResponse? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(ClaimName, other.ClaimName)
        && global::Hyperfluid.Equality.Equal(CompletedAt, other.CompletedAt)
        && global::Hyperfluid.Equality.Equal(CreatedAt, other.CreatedAt)
        && global::Hyperfluid.Equality.Equal(Error, other.Error)
        && global::Hyperfluid.Equality.Equal(InFlight, other.InFlight)
        && global::Hyperfluid.Equality.Equal(LocationKind, other.LocationKind)
        && global::Hyperfluid.Equality.Equal(LockedUntil, other.LockedUntil)
        && global::Hyperfluid.Equality.Equal(Name, other.Name)
        && global::Hyperfluid.Equality.Equal(Origin, other.Origin)
        && global::Hyperfluid.Equality.Equal(Phase, other.Phase)
        && global::Hyperfluid.Equality.Equal(RestoreSizeBytes, other.RestoreSizeBytes)
        && global::Hyperfluid.Equality.Equal(SizeBytes, other.SizeBytes)
        && global::Hyperfluid.Equality.Equal(SnapshotTime, other.SnapshotTime)
        && global::Hyperfluid.Equality.Equal(SourceKind, other.SourceKind)
        && global::Hyperfluid.Equality.Equal(SourceName, other.SourceName)
        && global::Hyperfluid.Equality.Equal(Workspace, other.Workspace)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(ClaimName));
        hash.Add(global::Hyperfluid.Equality.Hash(CompletedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(CreatedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(Error));
        hash.Add(global::Hyperfluid.Equality.Hash(InFlight));
        hash.Add(global::Hyperfluid.Equality.Hash(LocationKind));
        hash.Add(global::Hyperfluid.Equality.Hash(LockedUntil));
        hash.Add(global::Hyperfluid.Equality.Hash(Name));
        hash.Add(global::Hyperfluid.Equality.Hash(Origin));
        hash.Add(global::Hyperfluid.Equality.Hash(Phase));
        hash.Add(global::Hyperfluid.Equality.Hash(RestoreSizeBytes));
        hash.Add(global::Hyperfluid.Equality.Hash(SizeBytes));
        hash.Add(global::Hyperfluid.Equality.Hash(SnapshotTime));
        hash.Add(global::Hyperfluid.Equality.Hash(SourceKind));
        hash.Add(global::Hyperfluid.Equality.Hash(SourceName));
        hash.Add(global::Hyperfluid.Equality.Hash(Workspace));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

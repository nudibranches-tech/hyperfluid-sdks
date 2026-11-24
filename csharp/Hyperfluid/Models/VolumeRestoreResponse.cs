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
/// One restore.
/// </summary>
public sealed partial record VolumeRestoreResponse
{
    /// <summary>
    /// The restore point it brings back.
    /// </summary>
    [JsonPropertyName("backup_name")]
    public required string BackupName { get; init; }

    /// <summary>
    /// The volume (<c>PersistentVolumeClaim</c>) it creates or replaces.
    /// </summary>
    [JsonPropertyName("claim_name")]
    public required string ClaimName { get; init; }

    /// <summary>The <c>completed_at</c> property.</summary>
    [JsonPropertyName("completed_at")]
    public DateTimeOffset? CompletedAt { get; init; }

    /// <summary>The <c>consumer_kind</c> property.</summary>
    [JsonPropertyName("consumer_kind")]
    public required VolumeBackupSourceKind ConsumerKind { get; init; }

    /// <summary>The <c>consumer_name</c> property.</summary>
    [JsonPropertyName("consumer_name")]
    public required string ConsumerName { get; init; }

    /// <summary>The <c>created_at</c> property.</summary>
    [JsonPropertyName("created_at")]
    public DateTimeOffset? CreatedAt { get; init; }

    /// <summary>
    /// The forge: its database, brought back with the volume.
    /// </summary>
    [JsonPropertyName("database_name")]
    public string? DatabaseName { get; init; }

    /// <summary>
    /// The forge: the instant the volume and the database come back to.
    /// </summary>
    [JsonPropertyName("database_target")]
    public DateTimeOffset? DatabaseTarget { get; init; }

    /// <summary>
    /// Why a failed restore failed, in plain words.
    /// </summary>
    [JsonPropertyName("error")]
    public string? Error { get; init; }

    /// <summary>
    /// The restore failed after the old volume was deleted: the volume stays held, and
    /// <c>DELETE /volume-restores/{name}</c> releases it to start with an empty volume.
    /// </summary>
    [JsonPropertyName("hold_retained")]
    public required bool HoldRetained { get; init; }

    /// <summary>
    /// The restore is not finished yet.
    /// </summary>
    [JsonPropertyName("in_flight")]
    public required bool InFlight { get; init; }

    /// <summary>The <c>mode</c> property.</summary>
    [JsonPropertyName("mode")]
    public required VolumeRestoreMode Mode { get; init; }

    /// <summary>
    /// The restore's name, unique in its environment.
    /// </summary>
    [JsonPropertyName("name")]
    public required string Name { get; init; }

    /// <summary>The <c>phase</c> property.</summary>
    [JsonPropertyName("phase")]
    public VolumeRestorePhase? Phase { get; init; }

    /// <summary>
    /// The point taken of the volume before an <c>InPlace</c> restore replaced it.
    /// </summary>
    [JsonPropertyName("safety_backup_name")]
    public string? SafetyBackupName { get; init; }

    /// <summary>
    /// The forge: what the check found when it did not pass.
    /// </summary>
    [JsonPropertyName("verification")]
    public string? Verification { get; init; }

    /// <summary>
    /// The forge: whether <c>forgejo doctor</c> and <c>git fsck</c> passed; <c>null</c> until checked.
    /// </summary>
    [JsonPropertyName("verified")]
    public bool? Verified { get; init; }

    /// <summary>
    /// A workstation's restore: only the user who asked sees it.
    /// </summary>
    [JsonPropertyName("workspace")]
    public required bool Workspace { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(VolumeRestoreResponse? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(BackupName, other.BackupName)
        && global::Hyperfluid.Equality.Equal(ClaimName, other.ClaimName)
        && global::Hyperfluid.Equality.Equal(CompletedAt, other.CompletedAt)
        && global::Hyperfluid.Equality.Equal(ConsumerKind, other.ConsumerKind)
        && global::Hyperfluid.Equality.Equal(ConsumerName, other.ConsumerName)
        && global::Hyperfluid.Equality.Equal(CreatedAt, other.CreatedAt)
        && global::Hyperfluid.Equality.Equal(DatabaseName, other.DatabaseName)
        && global::Hyperfluid.Equality.Equal(DatabaseTarget, other.DatabaseTarget)
        && global::Hyperfluid.Equality.Equal(Error, other.Error)
        && global::Hyperfluid.Equality.Equal(HoldRetained, other.HoldRetained)
        && global::Hyperfluid.Equality.Equal(InFlight, other.InFlight)
        && global::Hyperfluid.Equality.Equal(Mode, other.Mode)
        && global::Hyperfluid.Equality.Equal(Name, other.Name)
        && global::Hyperfluid.Equality.Equal(Phase, other.Phase)
        && global::Hyperfluid.Equality.Equal(SafetyBackupName, other.SafetyBackupName)
        && global::Hyperfluid.Equality.Equal(Verification, other.Verification)
        && global::Hyperfluid.Equality.Equal(Verified, other.Verified)
        && global::Hyperfluid.Equality.Equal(Workspace, other.Workspace)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(BackupName));
        hash.Add(global::Hyperfluid.Equality.Hash(ClaimName));
        hash.Add(global::Hyperfluid.Equality.Hash(CompletedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(ConsumerKind));
        hash.Add(global::Hyperfluid.Equality.Hash(ConsumerName));
        hash.Add(global::Hyperfluid.Equality.Hash(CreatedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(DatabaseName));
        hash.Add(global::Hyperfluid.Equality.Hash(DatabaseTarget));
        hash.Add(global::Hyperfluid.Equality.Hash(Error));
        hash.Add(global::Hyperfluid.Equality.Hash(HoldRetained));
        hash.Add(global::Hyperfluid.Equality.Hash(InFlight));
        hash.Add(global::Hyperfluid.Equality.Hash(Mode));
        hash.Add(global::Hyperfluid.Equality.Hash(Name));
        hash.Add(global::Hyperfluid.Equality.Hash(Phase));
        hash.Add(global::Hyperfluid.Equality.Hash(SafetyBackupName));
        hash.Add(global::Hyperfluid.Equality.Hash(Verification));
        hash.Add(global::Hyperfluid.Equality.Hash(Verified));
        hash.Add(global::Hyperfluid.Equality.Hash(Workspace));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

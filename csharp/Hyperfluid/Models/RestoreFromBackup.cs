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
/// Optional restore descriptor: bootstrap the new database from an existing
/// backup, or from a source database's continuous archive, instead of
/// initializing it empty.
/// </summary>
/// <remarks>
/// Exactly one source must be named, because the two answer different
/// questions:
/// - <c>backup_id</c> — restore that one backup, as it was taken.
/// - <c>source_instance_id</c> — restore that database's continuous archive. This is
///   the route a <c>target_time</c> needs: CNPG selects the base backup itself from
///   the target, so naming one alongside would be naming a backup CNPG may not
///   use.
/// </remarks>
public sealed partial record RestoreFromBackup
{
    /// <summary>
    /// ID of the <c>ManagedPostgreSQLBackup</c> to restore. Must be <c>Completed</c> and
    /// live in the same harbor as the new database. Mutually exclusive with
    /// <c>source_instance_id</c>.
    /// </summary>
    [JsonPropertyName("backup_id")]
    public Guid? BackupId { get; init; }

    /// <summary>
    /// Stop immediately *before* <c>target_time</c> rather than at it. Only
    /// meaningful with <c>target_time</c>.
    /// </summary>
    [JsonPropertyName("exclusive")]
    public bool? Exclusive { get; init; }

    /// <summary>
    /// ID of the database whose continuous archive to restore from. Must live
    /// in the same harbor as the new database. Mutually exclusive with
    /// <c>backup_id</c>.
    /// </summary>
    [JsonPropertyName("source_instance_id")]
    public Guid? SourceInstanceId { get; init; }

    /// <summary>
    /// Point in time to recover to. Requires <c>source_instance_id</c>, and must
    /// fall inside the source's recovery window
    /// (<c>first_recoverability_point</c> .. now). When absent, recovery replays to
    /// the latest archived WAL.
    /// </summary>
    [JsonPropertyName("target_time")]
    public DateTimeOffset? TargetTime { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(RestoreFromBackup? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(BackupId, other.BackupId)
        && global::Hyperfluid.Equality.Equal(Exclusive, other.Exclusive)
        && global::Hyperfluid.Equality.Equal(SourceInstanceId, other.SourceInstanceId)
        && global::Hyperfluid.Equality.Equal(TargetTime, other.TargetTime)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(BackupId));
        hash.Add(global::Hyperfluid.Equality.Hash(Exclusive));
        hash.Add(global::Hyperfluid.Equality.Hash(SourceInstanceId));
        hash.Add(global::Hyperfluid.Equality.Hash(TargetTime));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

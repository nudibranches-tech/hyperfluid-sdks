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
/// Whether the volumes of an app or a workstation are backed up. At creation, omitting it
/// creates the resource without backups (with them while the <c>volume_backups_required</c> rule is
/// on); on an edit, omitting it leaves the choice unchanged.
/// </summary>
public sealed partial record VolumeBackupInput
{
    /// <summary>
    /// A backup target of the same environment the points go to: ready, the organization's own
    /// (not the environment's default or the platform's), with TLS verified, and on port 443 or
    /// 80 for an explicit endpoint. Omitted: the platform's placement. The whole choice is
    /// replaced on an edit, so omitting it there moves the points back to the platform.
    /// </summary>
    [JsonPropertyName("backup_target_id")]
    public Guid? BackupTargetId { get; init; }

    /// <summary>
    /// <c>true</c> backs the volumes up. <c>false</c> is refused while the organization's
    /// <c>volume_backups_required</c> security rule is on.
    /// </summary>
    [JsonPropertyName("enabled")]
    public required bool Enabled { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(VolumeBackupInput? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(BackupTargetId, other.BackupTargetId)
        && global::Hyperfluid.Equality.Equal(Enabled, other.Enabled)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(BackupTargetId));
        hash.Add(global::Hyperfluid.Equality.Hash(Enabled));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

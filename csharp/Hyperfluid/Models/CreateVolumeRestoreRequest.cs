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
/// <c>POST /volume-restores</c>.
/// </summary>
public sealed partial record CreateVolumeRestoreRequest
{
    /// <summary>
    /// The platform forge only, <c>InPlace</c>: its database comes back to the point's time with the
    /// volume. The forge is stopped by the restore and started again after it.
    /// </summary>
    [JsonPropertyName("align_database")]
    public bool? AlignDatabase { get; init; }

    /// <summary>
    /// The restore point to bring back.
    /// </summary>
    [JsonPropertyName("backup_name")]
    public required string BackupName { get; init; }

    /// <summary>The <c>consumer_kind</c> property.</summary>
    [JsonPropertyName("consumer_kind")]
    public required VolumeBackupSourceKind ConsumerKind { get; init; }

    /// <summary>
    /// The app or workstation. <c>InPlace</c>: the app the point was taken from.
    /// </summary>
    [JsonPropertyName("consumer_name")]
    public required string ConsumerName { get; init; }

    /// <summary>The <c>mode</c> property.</summary>
    [JsonPropertyName("mode")]
    public required VolumeRestoreMode Mode { get; init; }

    /// <summary>
    /// <c>InPlace</c> only: <c>false</c> skips the point taken before the volume is replaced. Omitted,
    /// it is taken.
    /// </summary>
    [JsonPropertyName("safety_backup")]
    public bool? SafetyBackup { get; init; }

    /// <summary>
    /// An app's <c>NewClaim</c>: the name of the new persistence entry, whose volume is
    /// <c>&lt;app&gt;-&lt;volume_name&gt;</c>. Ignored otherwise.
    /// </summary>
    [JsonPropertyName("volume_name")]
    public string? VolumeName { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(CreateVolumeRestoreRequest? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(AlignDatabase, other.AlignDatabase)
        && global::Hyperfluid.Equality.Equal(BackupName, other.BackupName)
        && global::Hyperfluid.Equality.Equal(ConsumerKind, other.ConsumerKind)
        && global::Hyperfluid.Equality.Equal(ConsumerName, other.ConsumerName)
        && global::Hyperfluid.Equality.Equal(Mode, other.Mode)
        && global::Hyperfluid.Equality.Equal(SafetyBackup, other.SafetyBackup)
        && global::Hyperfluid.Equality.Equal(VolumeName, other.VolumeName)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(AlignDatabase));
        hash.Add(global::Hyperfluid.Equality.Hash(BackupName));
        hash.Add(global::Hyperfluid.Equality.Hash(ConsumerKind));
        hash.Add(global::Hyperfluid.Equality.Hash(ConsumerName));
        hash.Add(global::Hyperfluid.Equality.Hash(Mode));
        hash.Add(global::Hyperfluid.Equality.Hash(SafetyBackup));
        hash.Add(global::Hyperfluid.Equality.Hash(VolumeName));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

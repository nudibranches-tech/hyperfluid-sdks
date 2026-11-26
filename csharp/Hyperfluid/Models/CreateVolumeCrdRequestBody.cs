// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>CreateVolumeCrdRequestBody</c> object.</summary>
public sealed partial record CreateVolumeCrdRequestBody
{
    /// <summary>
    /// Optional description, at most 500 characters.
    /// </summary>
    [JsonPropertyName("description")]
    public string? Description { get; init; }

    /// <summary>
    /// Volume name, the <c>HfVolume</c>'s <c>metadata.name</c>: a lowercase DNS-1123
    /// label of 1 to 57 characters, so that <c>hfvol-&lt;name&gt;</c> still fits a
    /// Kubernetes name. Unique in the environment.
    /// </summary>
    [JsonPropertyName("name")]
    public required string Name { get; init; }

    /// <summary>
    /// Size in GiB, 1 to 65536. A volume can only grow afterwards.
    /// </summary>
    [JsonPropertyName("size_gib")]
    public required int SizeGib { get; init; }

    /// <summary>
    /// The volume backend to place the volume on. Absent lets the platform
    /// choose (the environment, organization or platform default).
    /// </summary>
    [JsonPropertyName("volume_backend")]
    public string? VolumeBackend { get; init; }

    /// <summary>The <c>volume_backup</c> property.</summary>
    [JsonPropertyName("volume_backup")]
    public VolumeBackupInput? VolumeBackup { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(CreateVolumeCrdRequestBody? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Description, other.Description)
        && global::Hyperfluid.Equality.Equal(Name, other.Name)
        && global::Hyperfluid.Equality.Equal(SizeGib, other.SizeGib)
        && global::Hyperfluid.Equality.Equal(VolumeBackend, other.VolumeBackend)
        && global::Hyperfluid.Equality.Equal(VolumeBackup, other.VolumeBackup)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Description));
        hash.Add(global::Hyperfluid.Equality.Hash(Name));
        hash.Add(global::Hyperfluid.Equality.Hash(SizeGib));
        hash.Add(global::Hyperfluid.Equality.Hash(VolumeBackend));
        hash.Add(global::Hyperfluid.Equality.Hash(VolumeBackup));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

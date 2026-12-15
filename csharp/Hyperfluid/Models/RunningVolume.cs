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
/// A volume of the app, as read from it.
/// </summary>
public sealed partial record RunningVolume
{
    /// <summary>
    /// Whether anything backs the volume up. A container-app volume has no backup today: always
    /// false, shown as "Backups: none".
    /// </summary>
    [JsonPropertyName("backups")]
    public required bool Backups { get; init; }

    /// <summary>The <c>mount_path</c> property.</summary>
    [JsonPropertyName("mount_path")]
    public required string MountPath { get; init; }

    /// <summary>The <c>name</c> property.</summary>
    [JsonPropertyName("name")]
    public required string Name { get; init; }

    /// <summary>The <c>size</c> property.</summary>
    [JsonPropertyName("size")]
    public required string Size { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(RunningVolume? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Backups, other.Backups)
        && global::Hyperfluid.Equality.Equal(MountPath, other.MountPath)
        && global::Hyperfluid.Equality.Equal(Name, other.Name)
        && global::Hyperfluid.Equality.Equal(Size, other.Size)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Backups));
        hash.Add(global::Hyperfluid.Equality.Hash(MountPath));
        hash.Add(global::Hyperfluid.Equality.Hash(Name));
        hash.Add(global::Hyperfluid.Equality.Hash(Size));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

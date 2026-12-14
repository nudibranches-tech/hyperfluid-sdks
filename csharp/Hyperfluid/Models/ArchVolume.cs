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
/// A disk attached to a part.
/// </summary>
public sealed partial record ArchVolume
{
    /// <summary>
    /// Whether anything backs it up. Nothing does today: "Backups: none".
    /// </summary>
    [JsonPropertyName("backed_up")]
    public required bool BackedUp { get; init; }

    /// <summary>The <c>declared_in</c> property.</summary>
    [JsonPropertyName("declared_in")]
    public required FactOrigin DeclaredIn { get; init; }

    /// <summary>The <c>mount_path</c> property.</summary>
    [JsonPropertyName("mount_path")]
    public required string MountPath { get; init; }

    /// <summary>The <c>name</c> property.</summary>
    [JsonPropertyName("name")]
    public required string Name { get; init; }

    /// <summary>The <c>part</c> property.</summary>
    [JsonPropertyName("part")]
    public required string Part { get; init; }

    /// <summary>The <c>size</c> property.</summary>
    [JsonPropertyName("size")]
    public string? Size { get; init; }

    /// <summary>The <c>size_from</c> property.</summary>
    [JsonPropertyName("size_from")]
    public FactOrigin? SizeFrom { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(ArchVolume? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(BackedUp, other.BackedUp)
        && global::Hyperfluid.Equality.Equal(DeclaredIn, other.DeclaredIn)
        && global::Hyperfluid.Equality.Equal(MountPath, other.MountPath)
        && global::Hyperfluid.Equality.Equal(Name, other.Name)
        && global::Hyperfluid.Equality.Equal(Part, other.Part)
        && global::Hyperfluid.Equality.Equal(Size, other.Size)
        && global::Hyperfluid.Equality.Equal(SizeFrom, other.SizeFrom)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(BackedUp));
        hash.Add(global::Hyperfluid.Equality.Hash(DeclaredIn));
        hash.Add(global::Hyperfluid.Equality.Hash(MountPath));
        hash.Add(global::Hyperfluid.Equality.Hash(Name));
        hash.Add(global::Hyperfluid.Equality.Hash(Part));
        hash.Add(global::Hyperfluid.Equality.Hash(Size));
        hash.Add(global::Hyperfluid.Equality.Hash(SizeFrom));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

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
/// The configuration the guest booted with (ADR-0079 §C8), as the operator
/// mirrors it in the CR's <c>status.applied</c>.
/// </summary>
public sealed partial record VirtualMachineAppliedDto
{
    /// <summary>
    /// The volume the guest booted from instead of its root disk.
    /// </summary>
    [JsonPropertyName("boot_disk")]
    public string? BootDisk { get; init; }

    /// <summary>The <c>boot_order</c> property.</summary>
    [JsonPropertyName("boot_order")]
    public IReadOnlyList<string>? BootOrder { get; init; }

    /// <summary>The <c>cpu</c> property.</summary>
    [JsonPropertyName("cpu")]
    public required string Cpu { get; init; }

    /// <summary>The <c>disk</c> property.</summary>
    [JsonPropertyName("disk")]
    public required string Disk { get; init; }

    /// <summary>The <c>disks</c> property.</summary>
    [JsonPropertyName("disks")]
    public required IReadOnlyList<VirtualMachineAppliedDiskDto> Disks { get; init; }

    /// <summary>
    /// Installer images only: whether the installation media is still
    /// attached to the running guest.
    /// </summary>
    [JsonPropertyName("installer_attached")]
    public bool? InstallerAttached { get; init; }

    /// <summary>The <c>media</c> property.</summary>
    [JsonPropertyName("media")]
    public required IReadOnlyList<VirtualMachineMediaDto> Media { get; init; }

    /// <summary>The <c>memory</c> property.</summary>
    [JsonPropertyName("memory")]
    public required string Memory { get; init; }

    /// <summary>The <c>root_disk_released</c> property.</summary>
    [JsonPropertyName("root_disk_released")]
    public required bool RootDiskReleased { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(VirtualMachineAppliedDto? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(BootDisk, other.BootDisk)
        && global::Hyperfluid.Equality.Equal(BootOrder, other.BootOrder)
        && global::Hyperfluid.Equality.Equal(Cpu, other.Cpu)
        && global::Hyperfluid.Equality.Equal(Disk, other.Disk)
        && global::Hyperfluid.Equality.Equal(Disks, other.Disks)
        && global::Hyperfluid.Equality.Equal(InstallerAttached, other.InstallerAttached)
        && global::Hyperfluid.Equality.Equal(Media, other.Media)
        && global::Hyperfluid.Equality.Equal(Memory, other.Memory)
        && global::Hyperfluid.Equality.Equal(RootDiskReleased, other.RootDiskReleased)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(BootDisk));
        hash.Add(global::Hyperfluid.Equality.Hash(BootOrder));
        hash.Add(global::Hyperfluid.Equality.Hash(Cpu));
        hash.Add(global::Hyperfluid.Equality.Hash(Disk));
        hash.Add(global::Hyperfluid.Equality.Hash(Disks));
        hash.Add(global::Hyperfluid.Equality.Hash(InstallerAttached));
        hash.Add(global::Hyperfluid.Equality.Hash(Media));
        hash.Add(global::Hyperfluid.Equality.Hash(Memory));
        hash.Add(global::Hyperfluid.Equality.Hash(RootDiskReleased));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

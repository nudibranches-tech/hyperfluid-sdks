// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>PatchVirtualMachineCrdRequestBody</c> object.</summary>
public sealed partial record PatchVirtualMachineCrdRequestBody
{
    /// <summary>The <c>boot_disk</c> property.</summary>
    [JsonPropertyName("boot_disk")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<VirtualMachineBootDiskPatch?>))]
    public MaybeUnset<VirtualMachineBootDiskPatch?> BootDisk { get; init; }

    /// <summary>
    /// The boot order, replacing the spec's: <c>rootDisk</c>,
    /// <c>bootDisk</c>, <c>installer</c> or <c>media:&lt;name&gt;</c>, at most 5, distinct. It
    /// sets the boot precedence: boot-layout devices it leaves out still boot
    /// after it, in the built-in order. Staged. <c>[]</c> returns to the built-in
    /// order; absent leaves it untouched.
    /// </summary>
    [JsonPropertyName("boot_order")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<IReadOnlyList<string>?>))]
    public MaybeUnset<IReadOnlyList<string>?> BootOrder { get; init; }

    /// <summary>
    /// Optional description.
    /// </summary>
    [JsonPropertyName("description")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<string?>))]
    public MaybeUnset<string?> Description { get; init; }

    /// <summary>The <c>egress</c> property.</summary>
    [JsonPropertyName("egress")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<WorkloadEgress?>))]
    public MaybeUnset<WorkloadEgress?> Egress { get; init; }

    /// <summary>
    /// The ISO images attached as CD-ROMs (at most 2), replacing the spec's. Staged: applied at the next restart or start, each
    /// imported as soon as it is staged. <c>[]</c> removes them all; absent leaves
    /// them untouched. Images come from the media catalogue
    /// (<c>GET …/virtual-machines/{instance_id}/media-catalog</c>).
    /// </summary>
    [JsonPropertyName("media")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<IReadOnlyList<VirtualMachineMediaDto>?>))]
    public MaybeUnset<IReadOnlyList<VirtualMachineMediaDto>?> Media { get; init; }

    /// <summary>
    /// The ports the guest serves, replacing the declared ones. Only declared
    /// ports are reachable from the rest of the environment. Absent leaves the
    /// declaration untouched; an empty list closes every port. Takes effect
    /// within seconds, without a restart.
    /// </summary>
    [JsonPropertyName("network_ports")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<IReadOnlyList<VirtualMachinePortDto>?>))]
    public MaybeUnset<IReadOnlyList<VirtualMachinePortDto>?> NetworkPorts { get; init; }

    /// <summary>The <c>placement</c> property.</summary>
    [JsonPropertyName("placement")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<PlacementEditDto?>))]
    public MaybeUnset<PlacementEditDto?> Placement { get; init; }

    /// <summary>
    /// Turn port forwarding on (<c>true</c>) or off (<c>false</c>) for this VM. Absent leaves it untouched. <c>true</c> is refused with 403
    /// <c>PORT_FORWARD_DISABLED</c> while the platform keeps port forwarding off.
    /// </summary>
    [JsonPropertyName("port_forward")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<bool?>))]
    public MaybeUnset<bool?> PortForward { get; init; }

    /// <summary>
    /// Set to <c>true</c> to detach the installation media of a VM installed from
    /// an installer image. Takes effect at the next restart.
    /// </summary>
    [JsonPropertyName("remove_install_media")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<bool?>))]
    public MaybeUnset<bool?> RemoveInstallMedia { get; init; }

    /// <summary>The <c>resources</c> property.</summary>
    [JsonPropertyName("resources")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<VirtualMachineResourcesPatch?>))]
    public MaybeUnset<VirtualMachineResourcesPatch?> Resources { get; init; }

    /// <summary>
    /// Set to <c>true</c> to start the VM, <c>false</c> to stop it.
    /// </summary>
    [JsonPropertyName("running")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<bool?>))]
    public MaybeUnset<bool?> Running { get; init; }

    /// <summary>
    /// User-defined tags.
    /// </summary>
    [JsonPropertyName("tags")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<IReadOnlyList<string>?>))]
    public MaybeUnset<IReadOnlyList<string>?> Tags { get; init; }

    /// <summary>The <c>volume_backup</c> property.</summary>
    [JsonPropertyName("volume_backup")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<VolumeBackupInput?>))]
    public MaybeUnset<VolumeBackupInput?> VolumeBackup { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(PatchVirtualMachineCrdRequestBody? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(BootDisk, other.BootDisk)
        && global::Hyperfluid.Equality.Equal(BootOrder, other.BootOrder)
        && global::Hyperfluid.Equality.Equal(Description, other.Description)
        && global::Hyperfluid.Equality.Equal(Egress, other.Egress)
        && global::Hyperfluid.Equality.Equal(Media, other.Media)
        && global::Hyperfluid.Equality.Equal(NetworkPorts, other.NetworkPorts)
        && global::Hyperfluid.Equality.Equal(Placement, other.Placement)
        && global::Hyperfluid.Equality.Equal(PortForward, other.PortForward)
        && global::Hyperfluid.Equality.Equal(RemoveInstallMedia, other.RemoveInstallMedia)
        && global::Hyperfluid.Equality.Equal(Resources, other.Resources)
        && global::Hyperfluid.Equality.Equal(Running, other.Running)
        && global::Hyperfluid.Equality.Equal(Tags, other.Tags)
        && global::Hyperfluid.Equality.Equal(VolumeBackup, other.VolumeBackup)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(BootDisk));
        hash.Add(global::Hyperfluid.Equality.Hash(BootOrder));
        hash.Add(global::Hyperfluid.Equality.Hash(Description));
        hash.Add(global::Hyperfluid.Equality.Hash(Egress));
        hash.Add(global::Hyperfluid.Equality.Hash(Media));
        hash.Add(global::Hyperfluid.Equality.Hash(NetworkPorts));
        hash.Add(global::Hyperfluid.Equality.Hash(Placement));
        hash.Add(global::Hyperfluid.Equality.Hash(PortForward));
        hash.Add(global::Hyperfluid.Equality.Hash(RemoveInstallMedia));
        hash.Add(global::Hyperfluid.Equality.Hash(Resources));
        hash.Add(global::Hyperfluid.Equality.Hash(Running));
        hash.Add(global::Hyperfluid.Equality.Hash(Tags));
        hash.Add(global::Hyperfluid.Equality.Hash(VolumeBackup));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

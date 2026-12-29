// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>VirtualMachineResponse</c> object.</summary>
public sealed partial record VirtualMachineResponse
{
    /// <summary>The <c>applied</c> property.</summary>
    [JsonPropertyName("applied")]
    public VirtualMachineAppliedDto? Applied { get; init; }

    /// <summary>
    /// The volume the virtual machine asks to boot from instead of its root disk (<c>spec.bootDisk</c>),
    /// applied at the next restart. Set by the single-VM read only; absent means the root disk.
    /// </summary>
    [JsonPropertyName("boot_disk")]
    public string? BootDisk { get; init; }

    /// <summary>
    /// The boot order the virtual machine asks for (<c>spec.bootOrder</c>),
    /// applied at the next restart. Set by the single-VM read only; absent
    /// means the built-in order.
    /// </summary>
    [JsonPropertyName("boot_order")]
    public IReadOnlyList<string>? BootOrder { get; init; }

    /// <summary>
    /// Observed guest capabilities: which consoles are attached, whether the
    /// guest agent is connected, and the guest OS when it reports one. Absent
    /// until the platform has seen a <c>VirtualMachineInstance</c>.
    /// </summary>
    [JsonPropertyName("capabilities")]
    public JsonNode? Capabilities { get; init; }

    /// <summary>The <c>conditions</c> property.</summary>
    [JsonPropertyName("conditions")]
    public JsonNode? Conditions { get; init; }

    /// <summary>The <c>cpu</c> property.</summary>
    [JsonPropertyName("cpu")]
    public required string Cpu { get; init; }

    /// <summary>The <c>created_at</c> property.</summary>
    [JsonPropertyName("created_at")]
    public required DateTimeOffset CreatedAt { get; init; }

    /// <summary>The <c>description</c> property.</summary>
    [JsonPropertyName("description")]
    public string? Description { get; init; }

    /// <summary>The <c>desktop</c> property.</summary>
    [JsonPropertyName("desktop")]
    public VirtualMachineDesktopResponse? Desktop { get; init; }

    /// <summary>The <c>disk</c> property.</summary>
    [JsonPropertyName("disk")]
    public required string Disk { get; init; }

    /// <summary>
    /// The volumes attached as extra disks, in the order the platform reports
    /// them. Always present: a VM with no data disk has an empty list.
    /// </summary>
    [JsonPropertyName("disks")]
    public required IReadOnlyList<VirtualMachineDiskDto> Disks { get; init; }

    /// <summary>The <c>egress</c> property.</summary>
    [JsonPropertyName("egress")]
    public WorkloadEgress? Egress { get; init; }

    /// <summary>The <c>egress_status</c> property.</summary>
    [JsonPropertyName("egress_status")]
    public WorkloadEgressStatus? EgressStatus { get; init; }

    /// <summary>The <c>harbor_id</c> property.</summary>
    [JsonPropertyName("harbor_id")]
    public required Guid HarborId { get; init; }

    /// <summary>The <c>id</c> property.</summary>
    [JsonPropertyName("id")]
    public required Guid Id { get; init; }

    /// <summary>The <c>image_key</c> property.</summary>
    [JsonPropertyName("image_key")]
    public required string ImageKey { get; init; }

    /// <summary>The <c>image_source_ref</c> property.</summary>
    [JsonPropertyName("image_source_ref")]
    public required string ImageSourceRef { get; init; }

    /// <summary>
    /// Percentage of the root disk imported so far; present only while the
    /// import runs.
    /// </summary>
    [JsonPropertyName("import_progress")]
    public int? ImportProgress { get; init; }

    /// <summary>The <c>install_media</c> property.</summary>
    [JsonPropertyName("install_media")]
    public InstallMedia? InstallMedia { get; init; }

    /// <summary>The <c>ip_address</c> property.</summary>
    [JsonPropertyName("ip_address")]
    public string? IpAddress { get; init; }

    /// <summary>
    /// The ISO images the virtual machine asks for as CD-ROMs (<c>spec.media</c>),
    /// applied at the next restart. Set by the single-VM read only.
    /// </summary>
    [JsonPropertyName("media")]
    public IReadOnlyList<VirtualMachineMediaDto>? Media { get; init; }

    /// <summary>The <c>memory</c> property.</summary>
    [JsonPropertyName("memory")]
    public required string Memory { get; init; }

    /// <summary>The <c>name</c> property.</summary>
    [JsonPropertyName("name")]
    public required string Name { get; init; }

    /// <summary>The <c>network</c> property.</summary>
    [JsonPropertyName("network")]
    public required VirtualMachineNetworkResponse Network { get; init; }

    /// <summary>The <c>organization_id</c> property.</summary>
    [JsonPropertyName("organization_id")]
    public required Guid OrganizationId { get; init; }

    /// <summary>
    /// Whether the virtual machine has changes only a restart applies (its
    /// <c>RestartRequired</c> condition is True; the reason says which kind).
    /// Absent from an older console.
    /// </summary>
    [JsonPropertyName("pending_restart")]
    public bool? PendingRestart { get; init; }

    /// <summary>The <c>phase</c> property.</summary>
    [JsonPropertyName("phase")]
    public string? Phase { get; init; }

    /// <summary>The <c>placement</c> property.</summary>
    [JsonPropertyName("placement")]
    public WorkloadPlacementView? Placement { get; init; }

    /// <summary>
    /// Whether the owner turned port forwarding on for this VM (<c>spec.portForward</c>), as the
    /// platform last reported it. Tunnels open only while the platform's rules allow them too.
    /// Absent reads as off.
    /// </summary>
    [JsonPropertyName("port_forward")]
    public bool? PortForward { get; init; }

    /// <summary>
    /// Whether the platform allows port forwarding for this VM's organization:
    /// the effective <c>virtual_machines_port_forward</c> security rule, which folds
    /// in the platform-wide <c>port_forward</c> rule and the availability. Off means
    /// a platform administrator must allow it before the owner's flag
    /// (<c>port_forward</c>) can take effect. Read-only, never accepted as input.
    /// An older console does not send it.
    /// </summary>
    [JsonPropertyName("port_forward_allowed")]
    public bool? PortForwardAllowed { get; init; }

    /// <summary>
    /// Whether the root disk was handed over to a volume (<c>spec.rootDisk.released</c>). Set by the
    /// single-VM read only; absent means the virtual machine still owns its root disk.
    /// </summary>
    [JsonPropertyName("root_disk_released")]
    public bool? RootDiskReleased { get; init; }

    /// <summary>The <c>running</c> property.</summary>
    [JsonPropertyName("running")]
    public required bool Running { get; init; }

    /// <summary>The <c>slug</c> property.</summary>
    [JsonPropertyName("slug")]
    public required string Slug { get; init; }

    /// <summary>The <c>tags</c> property.</summary>
    [JsonPropertyName("tags")]
    public required IReadOnlyList<string> Tags { get; init; }

    /// <summary>The <c>updated_at</c> property.</summary>
    [JsonPropertyName("updated_at")]
    public required DateTimeOffset UpdatedAt { get; init; }

    /// <summary>The <c>user_data_secret_name</c> property.</summary>
    [JsonPropertyName("user_data_secret_name")]
    public string? UserDataSecretName { get; init; }

    /// <summary>The <c>vmi_name</c> property.</summary>
    [JsonPropertyName("vmi_name")]
    public string? VmiName { get; init; }

    /// <summary>
    /// Whether the root disk is backed up (<c>spec.volumeBackup</c>). Set by the single-VM read only;
    /// <c>null</c> elsewhere or when the resource could not be read.
    /// </summary>
    [JsonPropertyName("volume_backup_enabled")]
    public bool? VolumeBackupEnabled { get; init; }

    /// <summary>
    /// The backup target (its name) the root disk's points go to, <c>null</c> for the platform's.
    /// </summary>
    [JsonPropertyName("volume_backup_target")]
    public string? VolumeBackupTarget { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(VirtualMachineResponse? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Applied, other.Applied)
        && global::Hyperfluid.Equality.Equal(BootDisk, other.BootDisk)
        && global::Hyperfluid.Equality.Equal(BootOrder, other.BootOrder)
        && global::Hyperfluid.Equality.Equal(Capabilities, other.Capabilities)
        && global::Hyperfluid.Equality.Equal(Conditions, other.Conditions)
        && global::Hyperfluid.Equality.Equal(Cpu, other.Cpu)
        && global::Hyperfluid.Equality.Equal(CreatedAt, other.CreatedAt)
        && global::Hyperfluid.Equality.Equal(Description, other.Description)
        && global::Hyperfluid.Equality.Equal(Desktop, other.Desktop)
        && global::Hyperfluid.Equality.Equal(Disk, other.Disk)
        && global::Hyperfluid.Equality.Equal(Disks, other.Disks)
        && global::Hyperfluid.Equality.Equal(Egress, other.Egress)
        && global::Hyperfluid.Equality.Equal(EgressStatus, other.EgressStatus)
        && global::Hyperfluid.Equality.Equal(HarborId, other.HarborId)
        && global::Hyperfluid.Equality.Equal(Id, other.Id)
        && global::Hyperfluid.Equality.Equal(ImageKey, other.ImageKey)
        && global::Hyperfluid.Equality.Equal(ImageSourceRef, other.ImageSourceRef)
        && global::Hyperfluid.Equality.Equal(ImportProgress, other.ImportProgress)
        && global::Hyperfluid.Equality.Equal(InstallMedia, other.InstallMedia)
        && global::Hyperfluid.Equality.Equal(IpAddress, other.IpAddress)
        && global::Hyperfluid.Equality.Equal(Media, other.Media)
        && global::Hyperfluid.Equality.Equal(Memory, other.Memory)
        && global::Hyperfluid.Equality.Equal(Name, other.Name)
        && global::Hyperfluid.Equality.Equal(Network, other.Network)
        && global::Hyperfluid.Equality.Equal(OrganizationId, other.OrganizationId)
        && global::Hyperfluid.Equality.Equal(PendingRestart, other.PendingRestart)
        && global::Hyperfluid.Equality.Equal(Phase, other.Phase)
        && global::Hyperfluid.Equality.Equal(Placement, other.Placement)
        && global::Hyperfluid.Equality.Equal(PortForward, other.PortForward)
        && global::Hyperfluid.Equality.Equal(PortForwardAllowed, other.PortForwardAllowed)
        && global::Hyperfluid.Equality.Equal(RootDiskReleased, other.RootDiskReleased)
        && global::Hyperfluid.Equality.Equal(Running, other.Running)
        && global::Hyperfluid.Equality.Equal(Slug, other.Slug)
        && global::Hyperfluid.Equality.Equal(Tags, other.Tags)
        && global::Hyperfluid.Equality.Equal(UpdatedAt, other.UpdatedAt)
        && global::Hyperfluid.Equality.Equal(UserDataSecretName, other.UserDataSecretName)
        && global::Hyperfluid.Equality.Equal(VmiName, other.VmiName)
        && global::Hyperfluid.Equality.Equal(VolumeBackupEnabled, other.VolumeBackupEnabled)
        && global::Hyperfluid.Equality.Equal(VolumeBackupTarget, other.VolumeBackupTarget)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Applied));
        hash.Add(global::Hyperfluid.Equality.Hash(BootDisk));
        hash.Add(global::Hyperfluid.Equality.Hash(BootOrder));
        hash.Add(global::Hyperfluid.Equality.Hash(Capabilities));
        hash.Add(global::Hyperfluid.Equality.Hash(Conditions));
        hash.Add(global::Hyperfluid.Equality.Hash(Cpu));
        hash.Add(global::Hyperfluid.Equality.Hash(CreatedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(Description));
        hash.Add(global::Hyperfluid.Equality.Hash(Desktop));
        hash.Add(global::Hyperfluid.Equality.Hash(Disk));
        hash.Add(global::Hyperfluid.Equality.Hash(Disks));
        hash.Add(global::Hyperfluid.Equality.Hash(Egress));
        hash.Add(global::Hyperfluid.Equality.Hash(EgressStatus));
        hash.Add(global::Hyperfluid.Equality.Hash(HarborId));
        hash.Add(global::Hyperfluid.Equality.Hash(Id));
        hash.Add(global::Hyperfluid.Equality.Hash(ImageKey));
        hash.Add(global::Hyperfluid.Equality.Hash(ImageSourceRef));
        hash.Add(global::Hyperfluid.Equality.Hash(ImportProgress));
        hash.Add(global::Hyperfluid.Equality.Hash(InstallMedia));
        hash.Add(global::Hyperfluid.Equality.Hash(IpAddress));
        hash.Add(global::Hyperfluid.Equality.Hash(Media));
        hash.Add(global::Hyperfluid.Equality.Hash(Memory));
        hash.Add(global::Hyperfluid.Equality.Hash(Name));
        hash.Add(global::Hyperfluid.Equality.Hash(Network));
        hash.Add(global::Hyperfluid.Equality.Hash(OrganizationId));
        hash.Add(global::Hyperfluid.Equality.Hash(PendingRestart));
        hash.Add(global::Hyperfluid.Equality.Hash(Phase));
        hash.Add(global::Hyperfluid.Equality.Hash(Placement));
        hash.Add(global::Hyperfluid.Equality.Hash(PortForward));
        hash.Add(global::Hyperfluid.Equality.Hash(PortForwardAllowed));
        hash.Add(global::Hyperfluid.Equality.Hash(RootDiskReleased));
        hash.Add(global::Hyperfluid.Equality.Hash(Running));
        hash.Add(global::Hyperfluid.Equality.Hash(Slug));
        hash.Add(global::Hyperfluid.Equality.Hash(Tags));
        hash.Add(global::Hyperfluid.Equality.Hash(UpdatedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(UserDataSecretName));
        hash.Add(global::Hyperfluid.Equality.Hash(VmiName));
        hash.Add(global::Hyperfluid.Equality.Hash(VolumeBackupEnabled));
        hash.Add(global::Hyperfluid.Equality.Hash(VolumeBackupTarget));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

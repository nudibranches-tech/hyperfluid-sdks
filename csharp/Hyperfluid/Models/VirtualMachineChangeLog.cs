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
/// A change of a VM's configuration made through the console.
/// </summary>
public sealed partial record VirtualMachineChangeLog
{
    /// <summary>The <c>action</c> property.</summary>
    [JsonPropertyName("action")]
    public required VirtualMachineChangeAction Action { get; init; }

    /// <summary>
    /// <c>&lt;kind&gt;:&lt;console id&gt;</c>, as <c>VolumeLifecycleLog.actor</c>.
    /// </summary>
    [JsonPropertyName("actor")]
    public required string Actor { get; init; }

    /// <summary>The <c>after</c> property.</summary>
    [JsonPropertyName("after")]
    public JsonNode? After { get; init; }

    /// <summary>
    /// The changed fields before the write (<c>{cpu, memory, disk}</c>, <c>{media, bootOrder, bootDisk}</c>,
    /// <c>{clipboard, fileTransfer}</c> with <c>null</c> for a flag that was absent).
    /// </summary>
    [JsonPropertyName("before")]
    public JsonNode? Before { get; init; }

    /// <summary>The <c>harbor_id</c> property.</summary>
    [JsonPropertyName("harbor_id")]
    public required Guid HarborId { get; init; }

    /// <summary>The <c>organization_id</c> property.</summary>
    [JsonPropertyName("organization_id")]
    public required Guid OrganizationId { get; init; }

    /// <summary>The <c>virtual_machine_id</c> property.</summary>
    [JsonPropertyName("virtual_machine_id")]
    public required Guid VirtualMachineId { get; init; }

    /// <summary>The <c>virtual_machine_name</c> property.</summary>
    [JsonPropertyName("virtual_machine_name")]
    public required string VirtualMachineName { get; init; }

    /// <summary>
    /// The adopting volume of <c>root_disk_released</c>.
    /// </summary>
    [JsonPropertyName("volume_name")]
    public string? VolumeName { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(VirtualMachineChangeLog? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Action, other.Action)
        && global::Hyperfluid.Equality.Equal(Actor, other.Actor)
        && global::Hyperfluid.Equality.Equal(After, other.After)
        && global::Hyperfluid.Equality.Equal(Before, other.Before)
        && global::Hyperfluid.Equality.Equal(HarborId, other.HarborId)
        && global::Hyperfluid.Equality.Equal(OrganizationId, other.OrganizationId)
        && global::Hyperfluid.Equality.Equal(VirtualMachineId, other.VirtualMachineId)
        && global::Hyperfluid.Equality.Equal(VirtualMachineName, other.VirtualMachineName)
        && global::Hyperfluid.Equality.Equal(VolumeName, other.VolumeName)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Action));
        hash.Add(global::Hyperfluid.Equality.Hash(Actor));
        hash.Add(global::Hyperfluid.Equality.Hash(After));
        hash.Add(global::Hyperfluid.Equality.Hash(Before));
        hash.Add(global::Hyperfluid.Equality.Hash(HarborId));
        hash.Add(global::Hyperfluid.Equality.Hash(OrganizationId));
        hash.Add(global::Hyperfluid.Equality.Hash(VirtualMachineId));
        hash.Add(global::Hyperfluid.Equality.Hash(VirtualMachineName));
        hash.Add(global::Hyperfluid.Equality.Hash(VolumeName));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

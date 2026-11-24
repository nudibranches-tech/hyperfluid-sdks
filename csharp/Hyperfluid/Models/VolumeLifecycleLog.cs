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
/// Audit payload for a volume lifecycle change made through the console. The
/// virtual machine fields are set for <c>attached</c> and <c>detached</c> only, the
/// sizes for <c>created</c> (<c>size_gib</c>) and <c>resized</c> (both).
/// </summary>
public sealed partial record VolumeLifecycleLog
{
    /// <summary>The <c>action</c> property.</summary>
    [JsonPropertyName("action")]
    public required VolumeLifecycleAction Action { get; init; }

    /// <summary>
    /// The principal behind the change as <c>&lt;kind&gt;:&lt;console id&gt;</c>
    /// (<c>user:&lt;uuid&gt;</c>, <c>service_account:&lt;uuid&gt;</c>), the way a service link names
    /// its creator.
    /// </summary>
    [JsonPropertyName("actor")]
    public required string Actor { get; init; }

    /// <summary>The <c>harbor_id</c> property.</summary>
    [JsonPropertyName("harbor_id")]
    public required Guid HarborId { get; init; }

    /// <summary>The <c>organization_id</c> property.</summary>
    [JsonPropertyName("organization_id")]
    public required Guid OrganizationId { get; init; }

    /// <summary>The <c>previous_size_gib</c> property.</summary>
    [JsonPropertyName("previous_size_gib")]
    public int? PreviousSizeGib { get; init; }

    /// <summary>The <c>size_gib</c> property.</summary>
    [JsonPropertyName("size_gib")]
    public int? SizeGib { get; init; }

    /// <summary>The <c>virtual_machine_id</c> property.</summary>
    [JsonPropertyName("virtual_machine_id")]
    public Guid? VirtualMachineId { get; init; }

    /// <summary>The <c>virtual_machine_name</c> property.</summary>
    [JsonPropertyName("virtual_machine_name")]
    public string? VirtualMachineName { get; init; }

    /// <summary>The <c>volume_id</c> property.</summary>
    [JsonPropertyName("volume_id")]
    public required Guid VolumeId { get; init; }

    /// <summary>The <c>volume_name</c> property.</summary>
    [JsonPropertyName("volume_name")]
    public required string VolumeName { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(VolumeLifecycleLog? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Action, other.Action)
        && global::Hyperfluid.Equality.Equal(Actor, other.Actor)
        && global::Hyperfluid.Equality.Equal(HarborId, other.HarborId)
        && global::Hyperfluid.Equality.Equal(OrganizationId, other.OrganizationId)
        && global::Hyperfluid.Equality.Equal(PreviousSizeGib, other.PreviousSizeGib)
        && global::Hyperfluid.Equality.Equal(SizeGib, other.SizeGib)
        && global::Hyperfluid.Equality.Equal(VirtualMachineId, other.VirtualMachineId)
        && global::Hyperfluid.Equality.Equal(VirtualMachineName, other.VirtualMachineName)
        && global::Hyperfluid.Equality.Equal(VolumeId, other.VolumeId)
        && global::Hyperfluid.Equality.Equal(VolumeName, other.VolumeName)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Action));
        hash.Add(global::Hyperfluid.Equality.Hash(Actor));
        hash.Add(global::Hyperfluid.Equality.Hash(HarborId));
        hash.Add(global::Hyperfluid.Equality.Hash(OrganizationId));
        hash.Add(global::Hyperfluid.Equality.Hash(PreviousSizeGib));
        hash.Add(global::Hyperfluid.Equality.Hash(SizeGib));
        hash.Add(global::Hyperfluid.Equality.Hash(VirtualMachineId));
        hash.Add(global::Hyperfluid.Equality.Hash(VirtualMachineName));
        hash.Add(global::Hyperfluid.Equality.Hash(VolumeId));
        hash.Add(global::Hyperfluid.Equality.Hash(VolumeName));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

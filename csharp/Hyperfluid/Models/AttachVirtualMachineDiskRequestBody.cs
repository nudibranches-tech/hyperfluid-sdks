// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>AttachVirtualMachineDiskRequestBody</c> object.</summary>
public sealed partial record AttachVirtualMachineDiskRequestBody
{
    /// <summary>The <c>apply</c> property.</summary>
    [JsonPropertyName("apply")]
    public DiskApplyMode? Apply { get; init; }

    /// <summary>
    /// Why the disk of a desktop that is not yours is changed (1 to 500
    /// characters). Required when the virtual machine is a desktop and the
    /// caller is not its owner, where the change is break-glass (ADR-0078,
    /// C-BG-1) and is audited with it; ignored otherwise.
    /// </summary>
    [JsonPropertyName("reason")]
    public string? Reason { get; init; }

    /// <summary>
    /// What the guest finds the disk by, <c>/dev/disk/by-id/virtio-&lt;serial&gt;</c>:
    /// 1 to 20 characters of letters, digits, <c>_</c>, <c>.</c>, <c>+</c> and <c>-</c>, unique on
    /// the virtual machine. It belongs to the attachment, not to the volume.
    /// </summary>
    [JsonPropertyName("serial")]
    public required string Serial { get; init; }

    /// <summary>
    /// Name of a volume of the virtual machine's environment.
    /// </summary>
    [JsonPropertyName("volume_name")]
    public required string VolumeName { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(AttachVirtualMachineDiskRequestBody? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Apply, other.Apply)
        && global::Hyperfluid.Equality.Equal(Reason, other.Reason)
        && global::Hyperfluid.Equality.Equal(Serial, other.Serial)
        && global::Hyperfluid.Equality.Equal(VolumeName, other.VolumeName)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Apply));
        hash.Add(global::Hyperfluid.Equality.Hash(Reason));
        hash.Add(global::Hyperfluid.Equality.Hash(Serial));
        hash.Add(global::Hyperfluid.Equality.Hash(VolumeName));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

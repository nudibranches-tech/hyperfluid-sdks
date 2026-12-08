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
/// A data disk the guest booted with.
/// </summary>
public sealed partial record VirtualMachineAppliedDiskDto
{
    /// <summary>The <c>serial</c> property.</summary>
    [JsonPropertyName("serial")]
    public required string Serial { get; init; }

    /// <summary>The <c>volume_name</c> property.</summary>
    [JsonPropertyName("volume_name")]
    public required string VolumeName { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(VirtualMachineAppliedDiskDto? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Serial, other.Serial)
        && global::Hyperfluid.Equality.Equal(VolumeName, other.VolumeName)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Serial));
        hash.Add(global::Hyperfluid.Equality.Hash(VolumeName));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

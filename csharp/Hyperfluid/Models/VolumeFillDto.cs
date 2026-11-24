// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>VolumeFillDto</c> object.</summary>
public sealed partial record VolumeFillDto
{
    /// <summary>
    /// The filesystem's capacity in bytes, a little over the volume's size
    /// (the platform adds the file-system overhead).
    /// </summary>
    [JsonPropertyName("capacity_bytes")]
    public long? CapacityBytes { get; init; }

    /// <summary>
    /// The volume's name, as the Volumes list shows it.
    /// </summary>
    [JsonPropertyName("name")]
    public required string Name { get; init; }

    /// <summary>
    /// Bytes used on the volume's filesystem: the guest disk image's blocks,
    /// so roughly what the guest has written (space it frees inside is only
    /// returned if it discards).
    /// </summary>
    [JsonPropertyName("used_bytes")]
    public long? UsedBytes { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(VolumeFillDto? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(CapacityBytes, other.CapacityBytes)
        && global::Hyperfluid.Equality.Equal(Name, other.Name)
        && global::Hyperfluid.Equality.Equal(UsedBytes, other.UsedBytes)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(CapacityBytes));
        hash.Add(global::Hyperfluid.Equality.Hash(Name));
        hash.Add(global::Hyperfluid.Equality.Hash(UsedBytes));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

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
/// An ISO attached to a virtual machine as a CD-ROM (ADR-0079 D6).
/// </summary>
public sealed partial record VirtualMachineMediaDto
{
    /// <summary>
    /// Object key of the ISO in that source.
    /// </summary>
    [JsonPropertyName("image_key")]
    public required string ImageKey { get; init; }

    /// <summary>
    /// The image source the ISO is read from; absent means <c>default</c>.
    /// </summary>
    [JsonPropertyName("image_source_ref")]
    public string? ImageSourceRef { get; init; }

    /// <summary>
    /// Name of the entry, unique on the virtual machine; the boot-order entry
    /// is <c>media:&lt;name&gt;</c>.
    /// </summary>
    [JsonPropertyName("name")]
    public required string Name { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(VirtualMachineMediaDto? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(ImageKey, other.ImageKey)
        && global::Hyperfluid.Equality.Equal(ImageSourceRef, other.ImageSourceRef)
        && global::Hyperfluid.Equality.Equal(Name, other.Name)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(ImageKey));
        hash.Add(global::Hyperfluid.Equality.Hash(ImageSourceRef));
        hash.Add(global::Hyperfluid.Equality.Hash(Name));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

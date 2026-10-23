// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>CreateVirtualMachineCrdRequestBody</c> object.</summary>
public sealed partial record CreateVirtualMachineCrdRequestBody
{
    /// <summary>
    /// Number of vCPUs, e.g. "2".
    /// </summary>
    [JsonPropertyName("cpu")]
    public required string Cpu { get; init; }

    /// <summary>
    /// Optional description (DB-only).
    /// </summary>
    [JsonPropertyName("description")]
    public string? Description { get; init; }

    /// <summary>
    /// Root disk size, e.g. "40Gi".
    /// </summary>
    [JsonPropertyName("disk")]
    public required string Disk { get; init; }

    /// <summary>
    /// Object key of an enabled image of that source, from the image catalog.
    /// </summary>
    [JsonPropertyName("image_key")]
    public required string ImageKey { get; init; }

    /// <summary>
    /// Name of the platform image source, from the image catalog.
    /// </summary>
    [JsonPropertyName("image_source_ref")]
    public required string ImageSourceRef { get; init; }

    /// <summary>
    /// Guest memory, e.g. "4Gi".
    /// </summary>
    [JsonPropertyName("memory")]
    public required string Memory { get; init; }

    /// <summary>
    /// VM name, used as the CRD metadata.name. Must be a valid DNS label.
    /// </summary>
    [JsonPropertyName("name")]
    public required string Name { get; init; }

    /// <summary>
    /// Whether the VM should be running after creation.
    /// </summary>
    [JsonPropertyName("running")]
    public bool? Running { get; init; }

    /// <summary>
    /// User-defined tags (DB-only).
    /// </summary>
    [JsonPropertyName("tags")]
    public IReadOnlyList<string>? Tags { get; init; }

    /// <summary>
    /// Name of a secret-manager entry holding cloud-init user-data. Consumed
    /// once at first boot, so it cannot be changed afterwards.
    /// </summary>
    [JsonPropertyName("user_data_secret_name")]
    public string? UserDataSecretName { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(CreateVirtualMachineCrdRequestBody? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Cpu, other.Cpu)
        && global::Hyperfluid.Equality.Equal(Description, other.Description)
        && global::Hyperfluid.Equality.Equal(Disk, other.Disk)
        && global::Hyperfluid.Equality.Equal(ImageKey, other.ImageKey)
        && global::Hyperfluid.Equality.Equal(ImageSourceRef, other.ImageSourceRef)
        && global::Hyperfluid.Equality.Equal(Memory, other.Memory)
        && global::Hyperfluid.Equality.Equal(Name, other.Name)
        && global::Hyperfluid.Equality.Equal(Running, other.Running)
        && global::Hyperfluid.Equality.Equal(Tags, other.Tags)
        && global::Hyperfluid.Equality.Equal(UserDataSecretName, other.UserDataSecretName)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Cpu));
        hash.Add(global::Hyperfluid.Equality.Hash(Description));
        hash.Add(global::Hyperfluid.Equality.Hash(Disk));
        hash.Add(global::Hyperfluid.Equality.Hash(ImageKey));
        hash.Add(global::Hyperfluid.Equality.Hash(ImageSourceRef));
        hash.Add(global::Hyperfluid.Equality.Hash(Memory));
        hash.Add(global::Hyperfluid.Equality.Hash(Name));
        hash.Add(global::Hyperfluid.Equality.Hash(Running));
        hash.Add(global::Hyperfluid.Equality.Hash(Tags));
        hash.Add(global::Hyperfluid.Equality.Hash(UserDataSecretName));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

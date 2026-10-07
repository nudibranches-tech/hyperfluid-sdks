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
/// The persistent volumes of a container app, one entry per
/// <c>spec.persistence</c> entry in spec order — an app without persistence gets
/// an empty list, not an error.
/// </summary>
public sealed partial record ContainerAppVolumesResponse
{
    /// <summary>The <c>resource_id</c> property.</summary>
    [JsonPropertyName("resource_id")]
    public required string ResourceId { get; init; }

    /// <summary>The <c>volumes</c> property.</summary>
    [JsonPropertyName("volumes")]
    public required IReadOnlyList<ContainerAppVolumeUsageDto> Volumes { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(ContainerAppVolumesResponse? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(ResourceId, other.ResourceId)
        && global::Hyperfluid.Equality.Equal(Volumes, other.Volumes)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(ResourceId));
        hash.Add(global::Hyperfluid.Equality.Hash(Volumes));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

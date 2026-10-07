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
/// Legacy path: resolve via DataContainerBucket UUID.
/// </summary>
public sealed partial record CopyDestinationConfigDataContainerVariant
{
    /// <summary>
    /// Data Container ID for the destination bucket (DataDock is resolved automatically)
    /// </summary>
    [JsonPropertyName("data_container_id")]
    public required Guid DataContainerId { get; init; }

    /// <summary>
    /// Optional prefix path within the destination bucket
    /// </summary>
    [JsonPropertyName("destination_prefix")]
    public string? DestinationPrefix { get; init; }

    /// <summary>The <c>type</c> property.</summary>
    [JsonPropertyName("type")]
    public string Type { get; init; } = "data_container";

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(CopyDestinationConfigDataContainerVariant? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(DataContainerId, other.DataContainerId)
        && global::Hyperfluid.Equality.Equal(DestinationPrefix, other.DestinationPrefix)
        && global::Hyperfluid.Equality.Equal(Type, other.Type)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(DataContainerId));
        hash.Add(global::Hyperfluid.Equality.Hash(DestinationPrefix));
        hash.Add(global::Hyperfluid.Equality.Hash(Type));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

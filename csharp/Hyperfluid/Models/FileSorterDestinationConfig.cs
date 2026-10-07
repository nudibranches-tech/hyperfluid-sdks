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
/// FileSorter destination configuration (S3 bucket for sorted files)
/// </summary>
public sealed partial record FileSorterDestinationConfig
{
    /// <summary>
    /// Base prefix for sorted files
    /// </summary>
    [JsonPropertyName("base_prefix")]
    public string? BasePrefix { get; init; }

    /// <summary>
    /// Data Container ID for the destination bucket (null = use source bucket)
    /// </summary>
    [JsonPropertyName("data_container_id")]
    public Guid? DataContainerId { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(FileSorterDestinationConfig? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(BasePrefix, other.BasePrefix)
        && global::Hyperfluid.Equality.Equal(DataContainerId, other.DataContainerId)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(BasePrefix));
        hash.Add(global::Hyperfluid.Equality.Hash(DataContainerId));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

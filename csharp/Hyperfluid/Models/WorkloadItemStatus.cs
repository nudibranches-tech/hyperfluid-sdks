// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>WorkloadItemStatus</c> object.</summary>
public sealed partial record WorkloadItemStatus
{
    /// <summary>The <c>destination</c> property.</summary>
    [JsonPropertyName("destination")]
    public required string Destination { get; init; }

    /// <summary>The <c>heldByEnvironment</c> property.</summary>
    [JsonPropertyName("heldByEnvironment")]
    public required bool HeldByEnvironment { get; init; }

    /// <summary>The <c>key</c> property.</summary>
    [JsonPropertyName("key")]
    public required string Key { get; init; }

    /// <summary>
    /// List name, or "(environment)" for what the environment applies.
    /// </summary>
    [JsonPropertyName("list")]
    public required string List { get; init; }

    /// <summary>The <c>status</c> property.</summary>
    [JsonPropertyName("status")]
    public required ItemStatus Status { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(WorkloadItemStatus? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Destination, other.Destination)
        && global::Hyperfluid.Equality.Equal(HeldByEnvironment, other.HeldByEnvironment)
        && global::Hyperfluid.Equality.Equal(Key, other.Key)
        && global::Hyperfluid.Equality.Equal(List, other.List)
        && global::Hyperfluid.Equality.Equal(Status, other.Status)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Destination));
        hash.Add(global::Hyperfluid.Equality.Hash(HeldByEnvironment));
        hash.Add(global::Hyperfluid.Equality.Hash(Key));
        hash.Add(global::Hyperfluid.Equality.Hash(List));
        hash.Add(global::Hyperfluid.Equality.Hash(Status));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

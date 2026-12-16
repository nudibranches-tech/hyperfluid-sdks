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
/// How many resources of one kind, in one environment, are in each state.
/// </summary>
public sealed partial record KindCount
{
    /// <summary>The <c>failing</c> property.</summary>
    [JsonPropertyName("failing")]
    public required long Failing { get; init; }

    /// <summary>
    /// <c>null</c> for a kind that belongs to no environment.
    /// </summary>
    [JsonPropertyName("harbor_id")]
    public Guid? HarborId { get; init; }

    /// <summary>The <c>in_progress</c> property.</summary>
    [JsonPropertyName("in_progress")]
    public required long InProgress { get; init; }

    /// <summary>The <c>kind</c> property.</summary>
    [JsonPropertyName("kind")]
    public required InventoryKind Kind { get; init; }

    /// <summary>The <c>running</c> property.</summary>
    [JsonPropertyName("running")]
    public required long Running { get; init; }

    /// <summary>The <c>stopped</c> property.</summary>
    [JsonPropertyName("stopped")]
    public required long Stopped { get; init; }

    /// <summary>The <c>unknown</c> property.</summary>
    [JsonPropertyName("unknown")]
    public required long Unknown { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(KindCount? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Failing, other.Failing)
        && global::Hyperfluid.Equality.Equal(HarborId, other.HarborId)
        && global::Hyperfluid.Equality.Equal(InProgress, other.InProgress)
        && global::Hyperfluid.Equality.Equal(Kind, other.Kind)
        && global::Hyperfluid.Equality.Equal(Running, other.Running)
        && global::Hyperfluid.Equality.Equal(Stopped, other.Stopped)
        && global::Hyperfluid.Equality.Equal(Unknown, other.Unknown)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Failing));
        hash.Add(global::Hyperfluid.Equality.Hash(HarborId));
        hash.Add(global::Hyperfluid.Equality.Hash(InProgress));
        hash.Add(global::Hyperfluid.Equality.Hash(Kind));
        hash.Add(global::Hyperfluid.Equality.Hash(Running));
        hash.Add(global::Hyperfluid.Equality.Hash(Stopped));
        hash.Add(global::Hyperfluid.Equality.Hash(Unknown));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

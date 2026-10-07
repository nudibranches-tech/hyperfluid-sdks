// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>WorkloadDetail</c> object.</summary>
public sealed partial record WorkloadDetail
{
    /// <summary>The <c>containers</c> property.</summary>
    [JsonPropertyName("containers")]
    public required IReadOnlyList<ContainerRow> Containers { get; init; }

    /// <summary>The <c>images</c> property.</summary>
    [JsonPropertyName("images")]
    public required IReadOnlyList<ImageScanDetail> Images { get; init; }

    /// <summary>The <c>network</c> property.</summary>
    [JsonPropertyName("network")]
    public required DeclaredNetwork Network { get; init; }

    /// <summary>The <c>observed</c> property.</summary>
    [JsonPropertyName("observed")]
    public required ObservedFlows Observed { get; init; }

    /// <summary>The <c>workload</c> property.</summary>
    [JsonPropertyName("workload")]
    public required WorkloadRow Workload { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(WorkloadDetail? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Containers, other.Containers)
        && global::Hyperfluid.Equality.Equal(Images, other.Images)
        && global::Hyperfluid.Equality.Equal(Network, other.Network)
        && global::Hyperfluid.Equality.Equal(Observed, other.Observed)
        && global::Hyperfluid.Equality.Equal(Workload, other.Workload)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Containers));
        hash.Add(global::Hyperfluid.Equality.Hash(Images));
        hash.Add(global::Hyperfluid.Equality.Hash(Network));
        hash.Add(global::Hyperfluid.Equality.Hash(Observed));
        hash.Add(global::Hyperfluid.Equality.Hash(Workload));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

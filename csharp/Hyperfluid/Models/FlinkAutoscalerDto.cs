// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>FlinkAutoscalerDto</c> object.</summary>
public sealed partial record FlinkAutoscalerDto
{
    /// <summary>The <c>max_parallelism</c> property.</summary>
    [JsonPropertyName("max_parallelism")]
    public required int MaxParallelism { get; init; }

    /// <summary>The <c>min_parallelism</c> property.</summary>
    [JsonPropertyName("min_parallelism")]
    public int? MinParallelism { get; init; }

    /// <summary>The <c>target_utilization_percent</c> property.</summary>
    [JsonPropertyName("target_utilization_percent")]
    public int? TargetUtilizationPercent { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(FlinkAutoscalerDto? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(MaxParallelism, other.MaxParallelism)
        && global::Hyperfluid.Equality.Equal(MinParallelism, other.MinParallelism)
        && global::Hyperfluid.Equality.Equal(TargetUtilizationPercent, other.TargetUtilizationPercent)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(MaxParallelism));
        hash.Add(global::Hyperfluid.Equality.Hash(MinParallelism));
        hash.Add(global::Hyperfluid.Equality.Hash(TargetUtilizationPercent));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

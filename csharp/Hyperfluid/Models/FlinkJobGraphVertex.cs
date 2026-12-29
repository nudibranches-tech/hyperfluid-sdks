// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>FlinkJobGraphVertex</c> object.</summary>
public sealed partial record FlinkJobGraphVertex
{
    /// <summary>
    /// <c>ok</c>, <c>low</c> or <c>high</c>; absent while Flink has not sampled the vertex.
    /// </summary>
    [JsonPropertyName("backpressure")]
    public string? Backpressure { get; init; }

    /// <summary>The <c>id</c> property.</summary>
    [JsonPropertyName("id")]
    public required string Id { get; init; }

    /// <summary>The <c>name</c> property.</summary>
    [JsonPropertyName("name")]
    public required string Name { get; init; }

    /// <summary>The <c>parallelism</c> property.</summary>
    [JsonPropertyName("parallelism")]
    public required long Parallelism { get; init; }

    /// <summary>The <c>records_in</c> property.</summary>
    [JsonPropertyName("records_in")]
    public required long RecordsIn { get; init; }

    /// <summary>The <c>records_out</c> property.</summary>
    [JsonPropertyName("records_out")]
    public required long RecordsOut { get; init; }

    /// <summary>The <c>status</c> property.</summary>
    [JsonPropertyName("status")]
    public required string Status { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(FlinkJobGraphVertex? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Backpressure, other.Backpressure)
        && global::Hyperfluid.Equality.Equal(Id, other.Id)
        && global::Hyperfluid.Equality.Equal(Name, other.Name)
        && global::Hyperfluid.Equality.Equal(Parallelism, other.Parallelism)
        && global::Hyperfluid.Equality.Equal(RecordsIn, other.RecordsIn)
        && global::Hyperfluid.Equality.Equal(RecordsOut, other.RecordsOut)
        && global::Hyperfluid.Equality.Equal(Status, other.Status)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Backpressure));
        hash.Add(global::Hyperfluid.Equality.Hash(Id));
        hash.Add(global::Hyperfluid.Equality.Hash(Name));
        hash.Add(global::Hyperfluid.Equality.Hash(Parallelism));
        hash.Add(global::Hyperfluid.Equality.Hash(RecordsIn));
        hash.Add(global::Hyperfluid.Equality.Hash(RecordsOut));
        hash.Add(global::Hyperfluid.Equality.Hash(Status));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

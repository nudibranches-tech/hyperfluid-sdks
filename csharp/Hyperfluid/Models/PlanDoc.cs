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
/// The hashed Plan.
/// </summary>
public sealed partial record PlanDoc
{
    /// <summary>The <c>change_slug</c> property.</summary>
    [JsonPropertyName("change_slug")]
    public required string ChangeSlug { get; init; }

    /// <summary>The <c>data</c> property.</summary>
    [JsonPropertyName("data")]
    public required IReadOnlyList<DataChange> Data { get; init; }

    /// <summary>The <c>edges</c> property.</summary>
    [JsonPropertyName("edges")]
    public required IReadOnlyList<PlanEdge> Edges { get; init; }

    /// <summary>The <c>tasks</c> property.</summary>
    [JsonPropertyName("tasks")]
    public required IReadOnlyList<PlanTaskDoc> Tasks { get; init; }

    /// <summary>The <c>touched</c> property.</summary>
    [JsonPropertyName("touched")]
    public required IReadOnlyList<Touched> Touched { get; init; }

    /// <summary>The <c>v</c> property.</summary>
    [JsonPropertyName("v")]
    public required int V { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(PlanDoc? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(ChangeSlug, other.ChangeSlug)
        && global::Hyperfluid.Equality.Equal(Data, other.Data)
        && global::Hyperfluid.Equality.Equal(Edges, other.Edges)
        && global::Hyperfluid.Equality.Equal(Tasks, other.Tasks)
        && global::Hyperfluid.Equality.Equal(Touched, other.Touched)
        && global::Hyperfluid.Equality.Equal(V, other.V)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(ChangeSlug));
        hash.Add(global::Hyperfluid.Equality.Hash(Data));
        hash.Add(global::Hyperfluid.Equality.Hash(Edges));
        hash.Add(global::Hyperfluid.Equality.Hash(Tasks));
        hash.Add(global::Hyperfluid.Equality.Hash(Touched));
        hash.Add(global::Hyperfluid.Equality.Hash(V));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

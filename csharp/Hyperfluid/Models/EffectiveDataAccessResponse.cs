// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>EffectiveDataAccessResponse</c> object.</summary>
public sealed partial record EffectiveDataAccessResponse
{
    /// <summary>The <c>catalog</c> property.</summary>
    [JsonPropertyName("catalog")]
    public required string Catalog { get; init; }

    /// <summary>The <c>data_dock_id</c> property.</summary>
    [JsonPropertyName("data_dock_id")]
    public required Guid DataDockId { get; init; }

    /// <summary>The <c>schema</c> property.</summary>
    [JsonPropertyName("schema")]
    public required string Schema { get; init; }

    /// <summary>The <c>table</c> property.</summary>
    [JsonPropertyName("table")]
    public required string Table { get; init; }

    /// <summary>
    /// One decision per verb, in the order describe, select, insert, update,
    /// delete, annotate, alter, create, drop.
    /// </summary>
    [JsonPropertyName("verbs")]
    public required IReadOnlyList<DataVerbDecision> Verbs { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(EffectiveDataAccessResponse? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Catalog, other.Catalog)
        && global::Hyperfluid.Equality.Equal(DataDockId, other.DataDockId)
        && global::Hyperfluid.Equality.Equal(Schema, other.Schema)
        && global::Hyperfluid.Equality.Equal(Table, other.Table)
        && global::Hyperfluid.Equality.Equal(Verbs, other.Verbs)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Catalog));
        hash.Add(global::Hyperfluid.Equality.Hash(DataDockId));
        hash.Add(global::Hyperfluid.Equality.Hash(Schema));
        hash.Add(global::Hyperfluid.Equality.Hash(Table));
        hash.Add(global::Hyperfluid.Equality.Hash(Verbs));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

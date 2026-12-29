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
/// A data dock the agent may read.
/// </summary>
public sealed partial record AiAgentDataSourceDto
{
    /// <summary>
    /// A data dock of the agent's own environment.
    /// </summary>
    [JsonPropertyName("data_dock_id")]
    public required Guid DataDockId { get; init; }

    /// <summary>
    /// The data dock's slug. Read from the data dock: the value sent in a request
    /// is ignored.
    /// </summary>
    [JsonPropertyName("slug")]
    public required string Slug { get; init; }

    /// <summary>
    /// Fully-qualified tables (<c>catalog.schema.table</c>) the agent may read in
    /// this dock. Omitted or empty means the whole dock, which is what every
    /// agent created before this field gets.
    /// </summary>
    [JsonPropertyName("tables")]
    public IReadOnlyList<string>? Tables { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(AiAgentDataSourceDto? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(DataDockId, other.DataDockId)
        && global::Hyperfluid.Equality.Equal(Slug, other.Slug)
        && global::Hyperfluid.Equality.Equal(Tables, other.Tables)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(DataDockId));
        hash.Add(global::Hyperfluid.Equality.Hash(Slug));
        hash.Add(global::Hyperfluid.Equality.Hash(Tables));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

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
/// Context Enricher pipeline request: enrich Iceberg table with L0/L1 abstracts via LLM.
/// Reads content (L2) from a source table, writes enriched rows (content + L0 + L1) to a destination table.
/// Enables lineage: object storage → OCR → ice_raw → hippocampe → ice_enriched
/// </summary>
public sealed partial record CreateContextEnricherPipelineRequest
{
    /// <summary>The <c>classification</c> property.</summary>
    [JsonPropertyName("classification")]
    public required ClassificationConfig Classification { get; init; }

    /// <summary>The <c>destination</c> property.</summary>
    [JsonPropertyName("destination")]
    public required MetadataStorageConfig Destination { get; init; }

    /// <summary>The <c>pipeline</c> property.</summary>
    [JsonPropertyName("pipeline")]
    public required PipelineMetadata Pipeline { get; init; }

    /// <summary>The <c>source</c> property.</summary>
    [JsonPropertyName("source")]
    public required MetadataStorageConfig Source { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(CreateContextEnricherPipelineRequest? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Classification, other.Classification)
        && global::Hyperfluid.Equality.Equal(Destination, other.Destination)
        && global::Hyperfluid.Equality.Equal(Pipeline, other.Pipeline)
        && global::Hyperfluid.Equality.Equal(Source, other.Source)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Classification));
        hash.Add(global::Hyperfluid.Equality.Hash(Destination));
        hash.Add(global::Hyperfluid.Equality.Hash(Pipeline));
        hash.Add(global::Hyperfluid.Equality.Hash(Source));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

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
/// FileRouter: S3-to-S3 routing based on labels
/// </summary>
public sealed partial record CreatePipelineRequestV2FileRouterVariant
{
    /// <summary>The <c>default_route</c> property.</summary>
    [JsonPropertyName("default_route")]
    public DestinationConfig? DefaultRoute { get; init; }

    /// <summary>The <c>pipeline</c> property.</summary>
    [JsonPropertyName("pipeline")]
    public required PipelineMetadata Pipeline { get; init; }

    /// <summary>
    /// Routing rules: label -&gt; list of destinations
    /// </summary>
    [JsonPropertyName("routing_rules")]
    public required IReadOnlyDictionary<string, IReadOnlyList<DestinationConfig>> RoutingRules { get; init; }

    /// <summary>The <c>source</c> property.</summary>
    [JsonPropertyName("source")]
    public required FileSorterSourceConfig Source { get; init; }

    /// <summary>The <c>type</c> property.</summary>
    [JsonPropertyName("type")]
    public string Type { get; init; } = "file_router";

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(CreatePipelineRequestV2FileRouterVariant? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(DefaultRoute, other.DefaultRoute)
        && global::Hyperfluid.Equality.Equal(Pipeline, other.Pipeline)
        && global::Hyperfluid.Equality.Equal(RoutingRules, other.RoutingRules)
        && global::Hyperfluid.Equality.Equal(Source, other.Source)
        && global::Hyperfluid.Equality.Equal(Type, other.Type)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(DefaultRoute));
        hash.Add(global::Hyperfluid.Equality.Hash(Pipeline));
        hash.Add(global::Hyperfluid.Equality.Hash(RoutingRules));
        hash.Add(global::Hyperfluid.Equality.Hash(Source));
        hash.Add(global::Hyperfluid.Equality.Hash(Type));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

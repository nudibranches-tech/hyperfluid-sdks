// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>BifrostFeatureStatusResponse</c> object.</summary>
public sealed partial record BifrostFeatureStatusResponse
{
    /// <summary>The <c>full_text_search_enabled</c> property.</summary>
    [JsonPropertyName("full_text_search_enabled")]
    public required bool FullTextSearchEnabled { get; init; }

    /// <summary>The <c>graphql_enabled</c> property.</summary>
    [JsonPropertyName("graphql_enabled")]
    public required bool GraphqlEnabled { get; init; }

    /// <summary>The <c>mcp_enabled</c> property.</summary>
    [JsonPropertyName("mcp_enabled")]
    public required bool McpEnabled { get; init; }

    /// <summary>The <c>openapi_enabled</c> property.</summary>
    [JsonPropertyName("openapi_enabled")]
    public required bool OpenapiEnabled { get; init; }

    /// <summary>The <c>postgresql_enabled</c> property.</summary>
    [JsonPropertyName("postgresql_enabled")]
    public required bool PostgresqlEnabled { get; init; }

    /// <summary>The <c>vector_search_enabled</c> property.</summary>
    [JsonPropertyName("vector_search_enabled")]
    public required bool VectorSearchEnabled { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(BifrostFeatureStatusResponse? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(FullTextSearchEnabled, other.FullTextSearchEnabled)
        && global::Hyperfluid.Equality.Equal(GraphqlEnabled, other.GraphqlEnabled)
        && global::Hyperfluid.Equality.Equal(McpEnabled, other.McpEnabled)
        && global::Hyperfluid.Equality.Equal(OpenapiEnabled, other.OpenapiEnabled)
        && global::Hyperfluid.Equality.Equal(PostgresqlEnabled, other.PostgresqlEnabled)
        && global::Hyperfluid.Equality.Equal(VectorSearchEnabled, other.VectorSearchEnabled)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(FullTextSearchEnabled));
        hash.Add(global::Hyperfluid.Equality.Hash(GraphqlEnabled));
        hash.Add(global::Hyperfluid.Equality.Hash(McpEnabled));
        hash.Add(global::Hyperfluid.Equality.Hash(OpenapiEnabled));
        hash.Add(global::Hyperfluid.Equality.Hash(PostgresqlEnabled));
        hash.Add(global::Hyperfluid.Equality.Hash(VectorSearchEnabled));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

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
/// The whole environment map for a harbor: nodes (services) + edges (links),
/// built from a single SQL query. Only the services the caller may read are
/// listed, and only the links with an end among them.
/// </summary>
public sealed partial record EnvironmentMapResponse
{
    /// <summary>The <c>links</c> property.</summary>
    [JsonPropertyName("links")]
    public required IReadOnlyList<ServiceLinkResponse> Links { get; init; }

    /// <summary>The <c>services</c> property.</summary>
    [JsonPropertyName("services")]
    public required IReadOnlyList<EnvironmentMapNode> Services { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(EnvironmentMapResponse? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Links, other.Links)
        && global::Hyperfluid.Equality.Equal(Services, other.Services)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Links));
        hash.Add(global::Hyperfluid.Equality.Hash(Services));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

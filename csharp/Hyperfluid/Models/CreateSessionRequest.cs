// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>CreateSessionRequest</c> object.</summary>
public sealed partial record CreateSessionRequest
{
    /// <summary>
    /// Id of a <c>CatalogItem</c> returned from the catalog endpoint.
    /// </summary>
    [JsonPropertyName("catalog_id")]
    public required string CatalogId { get; init; }

    /// <summary>The <c>workspace</c> property.</summary>
    [JsonPropertyName("workspace")]
    public SessionWorkspaceRequest? Workspace { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(CreateSessionRequest? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(CatalogId, other.CatalogId)
        && global::Hyperfluid.Equality.Equal(Workspace, other.Workspace)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(CatalogId));
        hash.Add(global::Hyperfluid.Equality.Hash(Workspace));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

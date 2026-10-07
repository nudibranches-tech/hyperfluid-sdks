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
/// CRD status summary for a single <c>TrinoCatalog</c>, as returned by
/// <c>GET /api/v1/data-docks/{data_dock_id}/catalogs</c>.
/// </summary>
/// <remarks>
/// Carries the connector <c>kind</c> and the current operator reconcile <c>phase</c>
/// that the Trino metadata endpoint (<c>/catalog</c>) does not expose, letting the
/// SQL Engine Catalogs UI show type + status badges.
/// </remarks>
public sealed partial record DataDockCatalogInfo
{
    /// <summary>
    /// Connector kind as a lowercase string (e.g. <c>"iceberg"</c>, <c>"tpch"</c>).
    /// Derived from <c>spec.type</c> via [<c>TrinoCatalogType</c>]'s <c>Display</c> impl.
    /// </summary>
    [JsonPropertyName("kind")]
    public required string Kind { get; init; }

    /// <summary>
    /// Human-readable operator message (<c>status.message</c>), or <c>null</c>.
    /// </summary>
    [JsonPropertyName("message")]
    public string? Message { get; init; }

    /// <summary>
    /// Catalog name (<c>spec.name</c> on the <c>TrinoCatalog</c> CR).
    /// </summary>
    [JsonPropertyName("name")]
    public required string Name { get; init; }

    /// <summary>
    /// Current reconcile phase (<c>status.phase</c>), or <c>null</c> if the operator
    /// has not yet written a status (CR just applied, no reconcile yet).
    /// </summary>
    [JsonPropertyName("phase")]
    public string? Phase { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(DataDockCatalogInfo? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Kind, other.Kind)
        && global::Hyperfluid.Equality.Equal(Message, other.Message)
        && global::Hyperfluid.Equality.Equal(Name, other.Name)
        && global::Hyperfluid.Equality.Equal(Phase, other.Phase)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Kind));
        hash.Add(global::Hyperfluid.Equality.Hash(Message));
        hash.Add(global::Hyperfluid.Equality.Hash(Name));
        hash.Add(global::Hyperfluid.Equality.Hash(Phase));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

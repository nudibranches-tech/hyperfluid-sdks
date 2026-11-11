// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>ManagedPostgresqlExtensionsResponse</c> object.</summary>
public sealed partial record ManagedPostgresqlExtensionsResponse
{
    /// <summary>
    /// The instance's engine: <c>postgresql</c>, <c>postgis</c> or <c>timescaledb</c>.
    /// </summary>
    [JsonPropertyName("engine")]
    public required string Engine { get; init; }

    /// <summary>
    /// The whole catalog, in a stable order, each entry joined with this
    /// instance's declaration and observed state.
    /// </summary>
    [JsonPropertyName("extensions")]
    public required IReadOnlyList<ExtensionCatalogItem> Extensions { get; init; }

    /// <summary>
    /// Observed entries that are not in the catalog (a manifest applied to the
    /// cluster named something the platform does not offer). Always <c>failed</c>.
    /// </summary>
    [JsonPropertyName("uncatalogued")]
    public required IReadOnlyList<ExtensionStatus> Uncatalogued { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(ManagedPostgresqlExtensionsResponse? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Engine, other.Engine)
        && global::Hyperfluid.Equality.Equal(Extensions, other.Extensions)
        && global::Hyperfluid.Equality.Equal(Uncatalogued, other.Uncatalogued)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Engine));
        hash.Add(global::Hyperfluid.Equality.Hash(Extensions));
        hash.Add(global::Hyperfluid.Equality.Hash(Uncatalogued));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

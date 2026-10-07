// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>TrinoMetadata</c> object.</summary>
public sealed partial record TrinoMetadata
{
    /// <summary>The <c>catalogs</c> property.</summary>
    [JsonPropertyName("catalogs")]
    public required IReadOnlyList<TrinoCatalog> Catalogs { get; init; }

    /// <summary>
    /// The catalogs that could not be introspected, and why.
    /// </summary>
    /// <remarks>
    /// Introspection is one query per catalog and one catalog is one external
    /// system, so a single unreachable connector used to fail the entire call
    /// and leave the schema browser with nothing (#4331). Failures land here
    /// instead: every catalog that answered is still returned, and the ones
    /// that did not are *named* rather than silently absent — a catalog missing
    /// from <c>catalogs</c> with nothing in this list genuinely has no content.
    /// </remarks>
    [JsonPropertyName("failed_catalogs")]
    public IReadOnlyList<CatalogIntrospectionFailure>? FailedCatalogs { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(TrinoMetadata? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Catalogs, other.Catalogs)
        && global::Hyperfluid.Equality.Equal(FailedCatalogs, other.FailedCatalogs)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Catalogs));
        hash.Add(global::Hyperfluid.Equality.Hash(FailedCatalogs));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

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
/// One catalog that did not answer, and the reason it did not.
/// </summary>
public sealed partial record CatalogIntrospectionFailure
{
    /// <summary>The <c>catalog_name</c> property.</summary>
    [JsonPropertyName("catalog_name")]
    public required string CatalogName { get; init; }

    /// <summary>
    /// Operator-facing explanation. Already enriched by the time it leaves the
    /// console for the kinds that have an actionable remedy — see [<c>kind</c>].
    /// </summary>
    /// <remarks>
    /// [<c>kind</c>]: CatalogIntrospectionFailure::kind
    /// </remarks>
    [JsonPropertyName("error")]
    public required string Error { get; init; }

    /// <summary>The <c>kind</c> property.</summary>
    [JsonPropertyName("kind")]
    public required CatalogFailureKind Kind { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(CatalogIntrospectionFailure? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(CatalogName, other.CatalogName)
        && global::Hyperfluid.Equality.Equal(Error, other.Error)
        && global::Hyperfluid.Equality.Equal(Kind, other.Kind)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(CatalogName));
        hash.Add(global::Hyperfluid.Equality.Hash(Error));
        hash.Add(global::Hyperfluid.Equality.Hash(Kind));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

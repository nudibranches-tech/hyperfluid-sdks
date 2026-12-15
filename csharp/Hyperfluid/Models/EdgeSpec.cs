// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>EdgeSpec</c> object.</summary>
public sealed partial record EdgeSpec
{
    /// <summary>The <c>provides</c> property.</summary>
    [JsonPropertyName("provides")]
    public IReadOnlyList<Edge>? Provides { get; init; }

    /// <summary>The <c>stores_in</c> property.</summary>
    [JsonPropertyName("stores_in")]
    public IReadOnlyList<Edge>? StoresIn { get; init; }

    /// <summary>The <c>uses</c> property.</summary>
    [JsonPropertyName("uses")]
    public IReadOnlyList<Edge>? Uses { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(EdgeSpec? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Provides, other.Provides)
        && global::Hyperfluid.Equality.Equal(StoresIn, other.StoresIn)
        && global::Hyperfluid.Equality.Equal(Uses, other.Uses)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Provides));
        hash.Add(global::Hyperfluid.Equality.Hash(StoresIn));
        hash.Add(global::Hyperfluid.Equality.Hash(Uses));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

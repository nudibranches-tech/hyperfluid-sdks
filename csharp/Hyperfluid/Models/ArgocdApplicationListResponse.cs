// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>ArgocdApplicationListResponse</c> object.</summary>
public sealed partial record ArgocdApplicationListResponse
{
    /// <summary>The <c>connection</c> property.</summary>
    [JsonPropertyName("connection")]
    public required ArgocdConnectionSummary Connection { get; init; }

    /// <summary>The <c>counters</c> property.</summary>
    [JsonPropertyName("counters")]
    public required ArgocdCounters Counters { get; init; }

    /// <summary>The <c>items</c> property.</summary>
    [JsonPropertyName("items")]
    public required IReadOnlyList<ArgocdApplicationSummary> Items { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(ArgocdApplicationListResponse? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Connection, other.Connection)
        && global::Hyperfluid.Equality.Equal(Counters, other.Counters)
        && global::Hyperfluid.Equality.Equal(Items, other.Items)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Connection));
        hash.Add(global::Hyperfluid.Equality.Hash(Counters));
        hash.Add(global::Hyperfluid.Equality.Hash(Items));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

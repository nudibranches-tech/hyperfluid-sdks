// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>EdgeActionResponse</c> object.</summary>
public sealed partial record EdgeActionResponse
{
    /// <summary>The <c>cut</c> property.</summary>
    [JsonPropertyName("cut")]
    public EdgeCut? Cut { get; init; }

    /// <summary>The <c>edge_id</c> property.</summary>
    [JsonPropertyName("edge_id")]
    public required Guid EdgeId { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(EdgeActionResponse? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Cut, other.Cut)
        && global::Hyperfluid.Equality.Equal(EdgeId, other.EdgeId)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Cut));
        hash.Add(global::Hyperfluid.Equality.Hash(EdgeId));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

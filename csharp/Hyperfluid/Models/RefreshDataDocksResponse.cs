// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>RefreshDataDocksResponse</c> object.</summary>
public sealed partial record RefreshDataDocksResponse
{
    /// <summary>The <c>message</c> property.</summary>
    [JsonPropertyName("message")]
    public required string Message { get; init; }

    /// <summary>The <c>refreshed_count</c> property.</summary>
    [JsonPropertyName("refreshed_count")]
    public required int RefreshedCount { get; init; }

    /// <summary>The <c>total_count</c> property.</summary>
    [JsonPropertyName("total_count")]
    public required int TotalCount { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(RefreshDataDocksResponse? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Message, other.Message)
        && global::Hyperfluid.Equality.Equal(RefreshedCount, other.RefreshedCount)
        && global::Hyperfluid.Equality.Equal(TotalCount, other.TotalCount)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Message));
        hash.Add(global::Hyperfluid.Equality.Hash(RefreshedCount));
        hash.Add(global::Hyperfluid.Equality.Hash(TotalCount));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

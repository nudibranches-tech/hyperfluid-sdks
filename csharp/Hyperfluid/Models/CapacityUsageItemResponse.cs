// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>CapacityUsageItemResponse</c> object.</summary>
public sealed partial record CapacityUsageItemResponse
{
    /// <summary>The <c>current</c> property.</summary>
    [JsonPropertyName("current")]
    public required long Current { get; init; }

    /// <summary>The <c>dimension</c> property.</summary>
    [JsonPropertyName("dimension")]
    public required QuotaCapacityDimension Dimension { get; init; }

    /// <summary>The <c>limit</c> property.</summary>
    [JsonPropertyName("limit")]
    public required long Limit { get; init; }

    /// <summary>
    /// Usage percentage (0-100+) based on post-admission value (current + requested),
    /// or -1 if unlimited (limit &lt; 0).
    /// </summary>
    [JsonPropertyName("percentage")]
    public required double Percentage { get; init; }

    /// <summary>The <c>requested</c> property.</summary>
    [JsonPropertyName("requested")]
    public required long Requested { get; init; }

    /// <summary>The <c>status</c> property.</summary>
    [JsonPropertyName("status")]
    public required QuotaStatus Status { get; init; }

    /// <summary>
    /// Canonical display unit for the dimension's values (millicores / MiB / GiB).
    /// </summary>
    [JsonPropertyName("unit")]
    public required string Unit { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(CapacityUsageItemResponse? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Current, other.Current)
        && global::Hyperfluid.Equality.Equal(Dimension, other.Dimension)
        && global::Hyperfluid.Equality.Equal(Limit, other.Limit)
        && global::Hyperfluid.Equality.Equal(Percentage, other.Percentage)
        && global::Hyperfluid.Equality.Equal(Requested, other.Requested)
        && global::Hyperfluid.Equality.Equal(Status, other.Status)
        && global::Hyperfluid.Equality.Equal(Unit, other.Unit)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Current));
        hash.Add(global::Hyperfluid.Equality.Hash(Dimension));
        hash.Add(global::Hyperfluid.Equality.Hash(Limit));
        hash.Add(global::Hyperfluid.Equality.Hash(Percentage));
        hash.Add(global::Hyperfluid.Equality.Hash(Requested));
        hash.Add(global::Hyperfluid.Equality.Hash(Status));
        hash.Add(global::Hyperfluid.Equality.Hash(Unit));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

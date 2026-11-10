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
/// An org admin's budget for one harbor (<c>harbor_storage_budgets.budget</c>),
/// inside the organization's limits. GiB values, <c>-1</c> = unlimited, absent =
/// the harbor shares the organization's limits at that level.
/// </summary>
public sealed partial record HarborStorageBudget
{
    /// <summary>
    /// GiB per backend id.
    /// </summary>
    [JsonPropertyName("by_backend")]
    public IReadOnlyDictionary<string, long>? ByBackend { get; init; }

    /// <summary>
    /// GiB per product.
    /// </summary>
    [JsonPropertyName("by_product")]
    public IReadOnlyDictionary<string, long>? ByProduct { get; init; }

    /// <summary>
    /// GiB across every counted volume of the harbor.
    /// </summary>
    [JsonPropertyName("total_gb")]
    public long? TotalGb { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(HarborStorageBudget? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(ByBackend, other.ByBackend)
        && global::Hyperfluid.Equality.Equal(ByProduct, other.ByProduct)
        && global::Hyperfluid.Equality.Equal(TotalGb, other.TotalGb)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(ByBackend));
        hash.Add(global::Hyperfluid.Equality.Hash(ByProduct));
        hash.Add(global::Hyperfluid.Equality.Hash(TotalGb));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

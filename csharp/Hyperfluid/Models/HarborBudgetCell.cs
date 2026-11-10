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
/// One harbor budget cell, with the organization's limit at the same level.
/// </summary>
public sealed partial record HarborBudgetCell
{
    /// <summary>The <c>backend</c> property.</summary>
    [JsonPropertyName("backend")]
    public string? Backend { get; init; }

    /// <summary>
    /// The budget, GiB, <c>-1</c> = unlimited.
    /// </summary>
    [JsonPropertyName("budget")]
    public required long Budget { get; init; }

    /// <summary>
    /// The organization's limit is the tighter one, so it clips the budget
    /// (an org limit lowered below a budget never rewrites the budget).
    /// </summary>
    [JsonPropertyName("clipped")]
    public required bool Clipped { get; init; }

    /// <summary>
    /// <c>min(budget, organization limit)</c>: what actually bounds the harbor at
    /// this level. <c>-1</c> = unlimited.
    /// </summary>
    [JsonPropertyName("effective")]
    public required long Effective { get; init; }

    /// <summary>
    /// <c>total_gb</c>, <c>by_backend.&lt;backend&gt;</c> or <c>by_product.&lt;Product&gt;</c>.
    /// </summary>
    [JsonPropertyName("key")]
    public required string Key { get; init; }

    /// <summary>
    /// The organization's effective limit at the same level, when it has one
    /// (<c>-1</c> = unlimited). <c>total_gb</c> has none: it counts Kafka, which
    /// <c>max_storage_gb</c> does not, so the two are not compared.
    /// </summary>
    [JsonPropertyName("organization_limit")]
    public long? OrganizationLimit { get; init; }

    /// <summary>The <c>over_limit</c> property.</summary>
    [JsonPropertyName("over_limit")]
    public required bool OverLimit { get; init; }

    /// <summary>The <c>product</c> property.</summary>
    [JsonPropertyName("product")]
    public VolumeProduct? Product { get; init; }

    /// <summary>The <c>scope</c> property.</summary>
    [JsonPropertyName("scope")]
    public required StorageLimitScope Scope { get; init; }

    /// <summary>The <c>status</c> property.</summary>
    [JsonPropertyName("status")]
    public required QuotaStatus Status { get; init; }

    /// <summary>
    /// GiB the harbor holds at this level.
    /// </summary>
    [JsonPropertyName("usage")]
    public required long Usage { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(HarborBudgetCell? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Backend, other.Backend)
        && global::Hyperfluid.Equality.Equal(Budget, other.Budget)
        && global::Hyperfluid.Equality.Equal(Clipped, other.Clipped)
        && global::Hyperfluid.Equality.Equal(Effective, other.Effective)
        && global::Hyperfluid.Equality.Equal(Key, other.Key)
        && global::Hyperfluid.Equality.Equal(OrganizationLimit, other.OrganizationLimit)
        && global::Hyperfluid.Equality.Equal(OverLimit, other.OverLimit)
        && global::Hyperfluid.Equality.Equal(Product, other.Product)
        && global::Hyperfluid.Equality.Equal(Scope, other.Scope)
        && global::Hyperfluid.Equality.Equal(Status, other.Status)
        && global::Hyperfluid.Equality.Equal(Usage, other.Usage)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Backend));
        hash.Add(global::Hyperfluid.Equality.Hash(Budget));
        hash.Add(global::Hyperfluid.Equality.Hash(Clipped));
        hash.Add(global::Hyperfluid.Equality.Hash(Effective));
        hash.Add(global::Hyperfluid.Equality.Hash(Key));
        hash.Add(global::Hyperfluid.Equality.Hash(OrganizationLimit));
        hash.Add(global::Hyperfluid.Equality.Hash(OverLimit));
        hash.Add(global::Hyperfluid.Equality.Hash(Product));
        hash.Add(global::Hyperfluid.Equality.Hash(Scope));
        hash.Add(global::Hyperfluid.Equality.Hash(Status));
        hash.Add(global::Hyperfluid.Equality.Hash(Usage));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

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
/// The matrix of one organization.
/// </summary>
public sealed partial record StorageLimitMatrix
{
    /// <summary>
    /// Every backend a row is shown for, in order: the cluster's backends,
    /// then any other backend a limit or a volume names.
    /// </summary>
    [JsonPropertyName("backends")]
    public required IReadOnlyList<string> Backends { get; init; }

    /// <summary>The <c>cells</c> property.</summary>
    [JsonPropertyName("cells")]
    public required IReadOnlyList<StorageLimitCell> Cells { get; init; }

    /// <summary>
    /// One entry per budgeted harbor.
    /// </summary>
    [JsonPropertyName("harbors")]
    public required IReadOnlyList<HarborBudgetView> Harbors { get; init; }

    /// <summary>The <c>organization_id</c> property.</summary>
    [JsonPropertyName("organization_id")]
    public required Guid OrganizationId { get; init; }

    /// <summary>
    /// The products counted in storage limits.
    /// </summary>
    [JsonPropertyName("products")]
    public required IReadOnlyList<VolumeProduct> Products { get; init; }

    /// <summary>
    /// GiB of volumes whose backend is not resolved yet (a legacy class, or a
    /// row the operator has not registered). They count in every level that
    /// names no backend.
    /// </summary>
    [JsonPropertyName("unplaced_gib")]
    public required long UnplacedGib { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(StorageLimitMatrix? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Backends, other.Backends)
        && global::Hyperfluid.Equality.Equal(Cells, other.Cells)
        && global::Hyperfluid.Equality.Equal(Harbors, other.Harbors)
        && global::Hyperfluid.Equality.Equal(OrganizationId, other.OrganizationId)
        && global::Hyperfluid.Equality.Equal(Products, other.Products)
        && global::Hyperfluid.Equality.Equal(UnplacedGib, other.UnplacedGib)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Backends));
        hash.Add(global::Hyperfluid.Equality.Hash(Cells));
        hash.Add(global::Hyperfluid.Equality.Hash(Harbors));
        hash.Add(global::Hyperfluid.Equality.Hash(OrganizationId));
        hash.Add(global::Hyperfluid.Equality.Hash(Products));
        hash.Add(global::Hyperfluid.Equality.Hash(UnplacedGib));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

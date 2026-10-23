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
/// Response for <c>POST /api/v1/harbors/{harbor_id}/sql-engine/enable</c>.
/// </summary>
/// <remarks>
/// Returned immediately after the CRDs are applied; the operator reconciles
/// asynchronously. <c>catalog_name</c> is <c>null</c> when <c>seed_demo_catalog</c> was
/// <c>false</c>.
/// </remarks>
public sealed partial record EnableSqlEngineResponse
{
    /// <summary>
    /// Name of the Iceberg catalog CRD that was created, or <c>null</c> when
    /// <c>seed_demo_catalog</c> was <c>false</c>.
    /// </summary>
    [JsonPropertyName("catalog_name")]
    public string? CatalogName { get; init; }

    /// <summary>
    /// Slug of the DataDock CRD that was created.
    /// </summary>
    [JsonPropertyName("data_dock_slug")]
    public required string DataDockSlug { get; init; }

    /// <summary>
    /// ADR-0048 D6/P10: set when the demo bucket name is already taken by a
    /// DIFFERENT (harbor, zone) — the slug of the harbor that actually owns
    /// it. The demo catalog is skipped (no catalog, best-effort), but the
    /// <c>/enable</c> call itself still succeeds. <c>null</c> on a clean create, or on
    /// an idempotent re-run of this harbor's own <c>default</c>-zone demo bucket.
    /// </summary>
    [JsonPropertyName("demo_bucket_conflict")]
    public string? DemoBucketConflict { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(EnableSqlEngineResponse? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(CatalogName, other.CatalogName)
        && global::Hyperfluid.Equality.Equal(DataDockSlug, other.DataDockSlug)
        && global::Hyperfluid.Equality.Equal(DemoBucketConflict, other.DemoBucketConflict)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(CatalogName));
        hash.Add(global::Hyperfluid.Equality.Hash(DataDockSlug));
        hash.Add(global::Hyperfluid.Equality.Hash(DemoBucketConflict));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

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
/// One cell of the organization's limits.
/// </summary>
public sealed partial record StorageLimitCell
{
    /// <summary>The <c>backend</c> property.</summary>
    [JsonPropertyName("backend")]
    public string? Backend { get; init; }

    /// <summary>
    /// What applies, <c>-1</c> = unlimited. Absent: no limit at this cell.
    /// </summary>
    [JsonPropertyName("effective")]
    public long? Effective { get; init; }

    /// <summary>
    /// The key names a backend this cluster does not have: the limit is
    /// inert (a plan is platform-wide, so this is legal, just worth a look).
    /// </summary>
    [JsonPropertyName("inert")]
    public required bool Inert { get; init; }

    /// <summary>
    /// The key in <c>storage_limits</c>, e.g. <c>by_backend.ceph-block</c>.
    /// </summary>
    [JsonPropertyName("key")]
    public required string Key { get; init; }

    /// <summary>
    /// Usage is above the effective limit (a limit lowered below what is in
    /// use). Nothing is deleted; the cell just cannot grow.
    /// </summary>
    [JsonPropertyName("over_limit")]
    public required bool OverLimit { get; init; }

    /// <summary>
    /// The organization's override, <c>-1</c> = unlimited. Absent: none, or the
    /// view carries no plan provenance.
    /// </summary>
    [JsonPropertyName("override_limit")]
    public long? OverrideLimit { get; init; }

    /// <summary>
    /// The plan's value, <c>-1</c> = unlimited. Absent: the plan sets none, or the
    /// view carries no plan provenance.
    /// </summary>
    [JsonPropertyName("plan")]
    public long? Plan { get; init; }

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
    /// <c>GiB</c> or <c>volumes</c>.
    /// </summary>
    [JsonPropertyName("unit")]
    public required string Unit { get; init; }

    /// <summary>
    /// What is in use at this cell. Absent for <c>max_volume_gb</c> (a per-volume
    /// ceiling has no running total).
    /// </summary>
    [JsonPropertyName("usage")]
    public long? Usage { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(StorageLimitCell? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Backend, other.Backend)
        && global::Hyperfluid.Equality.Equal(Effective, other.Effective)
        && global::Hyperfluid.Equality.Equal(Inert, other.Inert)
        && global::Hyperfluid.Equality.Equal(Key, other.Key)
        && global::Hyperfluid.Equality.Equal(OverLimit, other.OverLimit)
        && global::Hyperfluid.Equality.Equal(OverrideLimit, other.OverrideLimit)
        && global::Hyperfluid.Equality.Equal(Plan, other.Plan)
        && global::Hyperfluid.Equality.Equal(Product, other.Product)
        && global::Hyperfluid.Equality.Equal(Scope, other.Scope)
        && global::Hyperfluid.Equality.Equal(Status, other.Status)
        && global::Hyperfluid.Equality.Equal(Unit, other.Unit)
        && global::Hyperfluid.Equality.Equal(Usage, other.Usage)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Backend));
        hash.Add(global::Hyperfluid.Equality.Hash(Effective));
        hash.Add(global::Hyperfluid.Equality.Hash(Inert));
        hash.Add(global::Hyperfluid.Equality.Hash(Key));
        hash.Add(global::Hyperfluid.Equality.Hash(OverLimit));
        hash.Add(global::Hyperfluid.Equality.Hash(OverrideLimit));
        hash.Add(global::Hyperfluid.Equality.Hash(Plan));
        hash.Add(global::Hyperfluid.Equality.Hash(Product));
        hash.Add(global::Hyperfluid.Equality.Hash(Scope));
        hash.Add(global::Hyperfluid.Equality.Hash(Status));
        hash.Add(global::Hyperfluid.Equality.Hash(Unit));
        hash.Add(global::Hyperfluid.Equality.Hash(Usage));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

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
/// One placement a tenant may choose.
/// </summary>
public sealed partial record PlacementGroupOption
{
    /// <summary>
    /// Written by the platform administrator, shown as is. Absent for the
    /// shared pool.
    /// </summary>
    [JsonPropertyName("description")]
    public string? Description { get; init; }

    /// <summary>
    /// Written by the platform administrator. Absent for the shared pool,
    /// whose name the console takes from its translations.
    /// </summary>
    [JsonPropertyName("display_name")]
    public string? DisplayName { get; init; }

    /// <summary>
    /// The id a create or an edit sends as <c>placement_group</c>; <c>shared-pool</c>
    /// for the shared pool.
    /// </summary>
    [JsonPropertyName("id")]
    public required string Id { get; init; }

    /// <summary>
    /// What a new workload of the asked product gets when the tenant chooses
    /// nothing. Always <c>false</c> without a product.
    /// </summary>
    [JsonPropertyName("is_default")]
    public required bool IsDefault { get; init; }

    /// <summary>
    /// Machines a workload placed there can land on. Machines shared with another group and closed
    /// machines are left out.
    /// </summary>
    [JsonPropertyName("machine_count")]
    public required int MachineCount { get; init; }

    /// <summary>
    /// Whether this option is the built-in shared pool.
    /// </summary>
    [JsonPropertyName("shared_pool")]
    public required bool SharedPool { get; init; }

    /// <summary>
    /// Distinct zones among those machines.
    /// </summary>
    [JsonPropertyName("zone_count")]
    public required int ZoneCount { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(PlacementGroupOption? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Description, other.Description)
        && global::Hyperfluid.Equality.Equal(DisplayName, other.DisplayName)
        && global::Hyperfluid.Equality.Equal(Id, other.Id)
        && global::Hyperfluid.Equality.Equal(IsDefault, other.IsDefault)
        && global::Hyperfluid.Equality.Equal(MachineCount, other.MachineCount)
        && global::Hyperfluid.Equality.Equal(SharedPool, other.SharedPool)
        && global::Hyperfluid.Equality.Equal(ZoneCount, other.ZoneCount)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Description));
        hash.Add(global::Hyperfluid.Equality.Hash(DisplayName));
        hash.Add(global::Hyperfluid.Equality.Hash(Id));
        hash.Add(global::Hyperfluid.Equality.Hash(IsDefault));
        hash.Add(global::Hyperfluid.Equality.Hash(MachineCount));
        hash.Add(global::Hyperfluid.Equality.Hash(SharedPool));
        hash.Add(global::Hyperfluid.Equality.Hash(ZoneCount));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

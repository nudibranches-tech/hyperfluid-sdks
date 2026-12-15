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
/// The preset of a catalog, its AI model, its run limits, whether its Builder splits work across
/// parallel agents, and the forge organization that holds its
/// repositories.
/// The catalog's harbor is the one whose forge and registry it uses (ADR-0060 D12): it is the
/// route's, never a setting.
/// </summary>
public sealed partial record CatalogSettings
{
    /// <summary>
    /// The organization on the forge that holds its repositories.
    /// </summary>
    [JsonPropertyName("forge_org")]
    public string? ForgeOrg { get; init; }

    /// <summary>The <c>model</c> property.</summary>
    [JsonPropertyName("model")]
    public AiModel? Model { get; init; }

    /// <summary>
    /// Whether the Builder may split its work across parallel worker sub-agents. Absent until the
    /// catalog sets it, which is off: a model served one request at a time only queues them. Stored
    /// as NULL when unset and resolved ([<c>CatalogSettings::parallel_workers</c>]) when a run starts.
    /// </summary>
    [JsonPropertyName("parallel_workers")]
    public bool? ParallelWorkers { get; init; }

    /// <summary>The <c>preset</c> property.</summary>
    [JsonPropertyName("preset")]
    public required Preset Preset { get; init; }

    /// <summary>The <c>run_limits</c> property.</summary>
    [JsonPropertyName("run_limits")]
    public RunLimits? RunLimits { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(CatalogSettings? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(ForgeOrg, other.ForgeOrg)
        && global::Hyperfluid.Equality.Equal(Model, other.Model)
        && global::Hyperfluid.Equality.Equal(ParallelWorkers, other.ParallelWorkers)
        && global::Hyperfluid.Equality.Equal(Preset, other.Preset)
        && global::Hyperfluid.Equality.Equal(RunLimits, other.RunLimits)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(ForgeOrg));
        hash.Add(global::Hyperfluid.Equality.Hash(Model));
        hash.Add(global::Hyperfluid.Equality.Hash(ParallelWorkers));
        hash.Add(global::Hyperfluid.Equality.Hash(Preset));
        hash.Add(global::Hyperfluid.Equality.Hash(RunLimits));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

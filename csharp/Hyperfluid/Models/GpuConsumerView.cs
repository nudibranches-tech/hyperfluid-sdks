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
/// A GPU consumer on a node. Attribution (workload name, namespace, org) is
/// present only when the caller may see it; otherwise <c>redacted</c> is <c>true</c> and
/// the identifying fields are <c>null</c> — the UI renders "in use by another
/// tenant". The <c>gpu_count</c> is always present so allocation totals balance.
/// </summary>
public sealed partial record GpuConsumerView
{
    /// <summary>
    /// GPUs this consumer holds on the node.
    /// </summary>
    [JsonPropertyName("gpu_count")]
    public required int GpuCount { get; init; }

    /// <summary>
    /// Consumer namespace — <c>null</c> when redacted.
    /// </summary>
    [JsonPropertyName("namespace")]
    public string? Namespace { get; init; }

    /// <summary>
    /// Owning organization id — <c>null</c> when redacted.
    /// </summary>
    [JsonPropertyName("organization_id")]
    public string? OrganizationId { get; init; }

    /// <summary>
    /// Owner kind (InferenceService | ModelServing | DevWorkstation |
    /// Deployment | Pod) — <c>null</c> when redacted.
    /// </summary>
    [JsonPropertyName("owner_kind")]
    public string? OwnerKind { get; init; }

    /// <summary>
    /// Owner workload name — <c>null</c> when redacted.
    /// </summary>
    [JsonPropertyName("owner_name")]
    public string? OwnerName { get; init; }

    /// <summary>
    /// <c>true</c> when this consumer belongs to another tenant and its attribution
    /// has been redacted.
    /// </summary>
    [JsonPropertyName("redacted")]
    public required bool Redacted { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(GpuConsumerView? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(GpuCount, other.GpuCount)
        && global::Hyperfluid.Equality.Equal(Namespace, other.Namespace)
        && global::Hyperfluid.Equality.Equal(OrganizationId, other.OrganizationId)
        && global::Hyperfluid.Equality.Equal(OwnerKind, other.OwnerKind)
        && global::Hyperfluid.Equality.Equal(OwnerName, other.OwnerName)
        && global::Hyperfluid.Equality.Equal(Redacted, other.Redacted)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(GpuCount));
        hash.Add(global::Hyperfluid.Equality.Hash(Namespace));
        hash.Add(global::Hyperfluid.Equality.Hash(OrganizationId));
        hash.Add(global::Hyperfluid.Equality.Hash(OwnerKind));
        hash.Add(global::Hyperfluid.Equality.Hash(OwnerName));
        hash.Add(global::Hyperfluid.Equality.Hash(Redacted));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

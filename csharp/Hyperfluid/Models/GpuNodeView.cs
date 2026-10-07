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
/// One GPU node's inventory + allocation, projected from <c>GpuNode.status</c>.
/// </summary>
public sealed partial record GpuNodeView
{
    /// <summary>
    /// Allocatable GPUs (<c>Node.status.allocatable[key]</c>).
    /// </summary>
    [JsonPropertyName("allocatable")]
    public required int Allocatable { get; init; }

    /// <summary>
    /// GPUs claimed by scheduled workloads on this node.
    /// </summary>
    [JsonPropertyName("allocated")]
    public required int Allocated { get; init; }

    /// <summary>
    /// Total GPUs on the node (<c>Node.status.capacity[key]</c>).
    /// </summary>
    [JsonPropertyName("capacity")]
    public required int Capacity { get; init; }

    /// <summary>
    /// Workloads consuming GPUs on this node, tenancy-redacted (see
    /// [<c>GpuConsumerView</c>]).
    /// </summary>
    [JsonPropertyName("consumers")]
    public required IReadOnlyList<GpuConsumerView> Consumers { get; init; }

    /// <summary>
    /// Free GPUs (<c>allocatable − allocated</c>).
    /// </summary>
    [JsonPropertyName("free")]
    public required int Free { get; init; }

    /// <summary>
    /// GPU extended-resource key, e.g. "amd.com/gpu".
    /// </summary>
    [JsonPropertyName("gpu_resource_key")]
    public required string GpuResourceKey { get; init; }

    /// <summary>
    /// When the operator last observed this node (RFC3339).
    /// </summary>
    [JsonPropertyName("last_observed")]
    public string? LastObserved { get; init; }

    /// <summary>
    /// Node name (== <c>GpuNode</c> CR name).
    /// </summary>
    [JsonPropertyName("node_name")]
    public required string NodeName { get; init; }

    /// <summary>
    /// GPU product model (from the <c>*.product-name</c> label).
    /// </summary>
    [JsonPropertyName("product_name")]
    public string? ProductName { get; init; }

    /// <summary>
    /// Node Ready &amp; not cordoned / NoSchedule-tainted.
    /// </summary>
    [JsonPropertyName("schedulable")]
    public required bool Schedulable { get; init; }

    /// <summary>
    /// Node taints, e.g. ["chimera-hdi=true:NoSchedule"].
    /// </summary>
    [JsonPropertyName("taints")]
    public required IReadOnlyList<string> Taints { get; init; }

    /// <summary>
    /// Vendor: "amd" | "nvidia".
    /// </summary>
    [JsonPropertyName("vendor")]
    public string? Vendor { get; init; }

    /// <summary>
    /// Per-device VRAM (from the <c>*.vram</c> label).
    /// </summary>
    [JsonPropertyName("vram_per_device")]
    public string? VramPerDevice { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(GpuNodeView? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Allocatable, other.Allocatable)
        && global::Hyperfluid.Equality.Equal(Allocated, other.Allocated)
        && global::Hyperfluid.Equality.Equal(Capacity, other.Capacity)
        && global::Hyperfluid.Equality.Equal(Consumers, other.Consumers)
        && global::Hyperfluid.Equality.Equal(Free, other.Free)
        && global::Hyperfluid.Equality.Equal(GpuResourceKey, other.GpuResourceKey)
        && global::Hyperfluid.Equality.Equal(LastObserved, other.LastObserved)
        && global::Hyperfluid.Equality.Equal(NodeName, other.NodeName)
        && global::Hyperfluid.Equality.Equal(ProductName, other.ProductName)
        && global::Hyperfluid.Equality.Equal(Schedulable, other.Schedulable)
        && global::Hyperfluid.Equality.Equal(Taints, other.Taints)
        && global::Hyperfluid.Equality.Equal(Vendor, other.Vendor)
        && global::Hyperfluid.Equality.Equal(VramPerDevice, other.VramPerDevice)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Allocatable));
        hash.Add(global::Hyperfluid.Equality.Hash(Allocated));
        hash.Add(global::Hyperfluid.Equality.Hash(Capacity));
        hash.Add(global::Hyperfluid.Equality.Hash(Consumers));
        hash.Add(global::Hyperfluid.Equality.Hash(Free));
        hash.Add(global::Hyperfluid.Equality.Hash(GpuResourceKey));
        hash.Add(global::Hyperfluid.Equality.Hash(LastObserved));
        hash.Add(global::Hyperfluid.Equality.Hash(NodeName));
        hash.Add(global::Hyperfluid.Equality.Hash(ProductName));
        hash.Add(global::Hyperfluid.Equality.Hash(Schedulable));
        hash.Add(global::Hyperfluid.Equality.Hash(Taints));
        hash.Add(global::Hyperfluid.Equality.Hash(Vendor));
        hash.Add(global::Hyperfluid.Equality.Hash(VramPerDevice));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

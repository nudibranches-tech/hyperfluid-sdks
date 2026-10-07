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
/// Quantities of your own, inside the platform bounds. Kubernetes quantity
/// strings: CPU as cores (<c>"2"</c>) or millicores (<c>"1500m"</c>), memory and
/// disk with a binary suffix (<c>"6Gi"</c>). Rejected with a 400 naming the
/// bound when outside <c>custom_bounds</c>.
/// </summary>
public sealed partial record RunnerFlavorDtoCustomVariant
{
    /// <summary>
    /// Runner container CPU; the Docker sidecar gets half.
    /// </summary>
    [JsonPropertyName("cpu")]
    public required string Cpu { get; init; }

    /// <summary>
    /// Docker data root size (image layers, build cache).
    /// </summary>
    [JsonPropertyName("disk")]
    public required string Disk { get; init; }

    /// <summary>The <c>kind</c> property.</summary>
    [JsonPropertyName("kind")]
    public string Kind { get; init; } = "custom";

    /// <summary>
    /// Runner container memory; the Docker sidecar gets the same, so the
    /// pod costs twice this.
    /// </summary>
    [JsonPropertyName("memory")]
    public required string Memory { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(RunnerFlavorDtoCustomVariant? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Cpu, other.Cpu)
        && global::Hyperfluid.Equality.Equal(Disk, other.Disk)
        && global::Hyperfluid.Equality.Equal(Kind, other.Kind)
        && global::Hyperfluid.Equality.Equal(Memory, other.Memory)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Cpu));
        hash.Add(global::Hyperfluid.Equality.Hash(Disk));
        hash.Add(global::Hyperfluid.Equality.Hash(Kind));
        hash.Add(global::Hyperfluid.Equality.Hash(Memory));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

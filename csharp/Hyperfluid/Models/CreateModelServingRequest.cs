// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>CreateModelServingRequest</c> object.</summary>
public sealed partial record CreateModelServingRequest
{
    /// <summary>
    /// CPU request as a Kubernetes quantity (e.g. "4" or "500m"). Absent
    /// requests 2 cores. A transcription model on CPU takes its thread count
    /// from it.
    /// </summary>
    [JsonPropertyName("cpu")]
    public string? Cpu { get; init; }

    /// <summary>The <c>decision</c> property.</summary>
    [JsonPropertyName("decision")]
    public DecisionServingConfig? Decision { get; init; }

    /// <summary>
    /// Human-readable display name
    /// </summary>
    [JsonPropertyName("display_name")]
    public required string DisplayName { get; init; }

    /// <summary>
    /// GPU count
    /// </summary>
    [JsonPropertyName("gpu")]
    public int? Gpu { get; init; }

    /// <summary>
    /// Maximum model context length (optional, for generation models)
    /// </summary>
    [JsonPropertyName("max_model_len")]
    public int? MaxModelLen { get; init; }

    /// <summary>
    /// Memory request (e.g. "8Gi")
    /// </summary>
    [JsonPropertyName("memory")]
    public string? Memory { get; init; }

    /// <summary>
    /// Model identifier (e.g. "meta-llama/Llama-3.1-8B-Instruct")
    /// </summary>
    [JsonPropertyName("model_id")]
    public required string ModelId { get; init; }

    /// <summary>The <c>model_type</c> property.</summary>
    [JsonPropertyName("model_type")]
    public required ModelType ModelType { get; init; }

    /// <summary>The <c>runtime</c> property.</summary>
    [JsonPropertyName("runtime")]
    public required ModelRuntime Runtime { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(CreateModelServingRequest? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Cpu, other.Cpu)
        && global::Hyperfluid.Equality.Equal(Decision, other.Decision)
        && global::Hyperfluid.Equality.Equal(DisplayName, other.DisplayName)
        && global::Hyperfluid.Equality.Equal(Gpu, other.Gpu)
        && global::Hyperfluid.Equality.Equal(MaxModelLen, other.MaxModelLen)
        && global::Hyperfluid.Equality.Equal(Memory, other.Memory)
        && global::Hyperfluid.Equality.Equal(ModelId, other.ModelId)
        && global::Hyperfluid.Equality.Equal(ModelType, other.ModelType)
        && global::Hyperfluid.Equality.Equal(Runtime, other.Runtime)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Cpu));
        hash.Add(global::Hyperfluid.Equality.Hash(Decision));
        hash.Add(global::Hyperfluid.Equality.Hash(DisplayName));
        hash.Add(global::Hyperfluid.Equality.Hash(Gpu));
        hash.Add(global::Hyperfluid.Equality.Hash(MaxModelLen));
        hash.Add(global::Hyperfluid.Equality.Hash(Memory));
        hash.Add(global::Hyperfluid.Equality.Hash(ModelId));
        hash.Add(global::Hyperfluid.Equality.Hash(ModelType));
        hash.Add(global::Hyperfluid.Equality.Hash(Runtime));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

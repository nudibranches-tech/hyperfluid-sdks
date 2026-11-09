// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>ModelServingResponse</c> object.</summary>
public sealed partial record ModelServingResponse
{
    /// <summary>The <c>config</c> property.</summary>
    [JsonPropertyName("config")]
    public required ModelConfig Config { get; init; }

    /// <summary>
    /// The decision surfaces this serving exposes, as published by the
    /// operator (decision servings only; <c>None</c> otherwise).
    /// </summary>
    [JsonPropertyName("decision_surfaces")]
    public IReadOnlyList<DecisionSurface>? DecisionSurfaces { get; init; }

    /// <summary>
    /// Human-readable display name
    /// </summary>
    [JsonPropertyName("display_name")]
    public required string DisplayName { get; init; }

    /// <summary>
    /// <c>false</c> when the workload has been stopped (#3712) — still listed,
    /// still deletable, holding no GPU.
    /// </summary>
    [JsonPropertyName("enabled")]
    public required bool Enabled { get; init; }

    /// <summary>
    /// OpenAI-compatible endpoint
    /// </summary>
    [JsonPropertyName("endpoint")]
    public string? Endpoint { get; init; }

    /// <summary>
    /// The human sentence behind [<c>Self::phase</c>]. For an unschedulable pod
    /// this is the SCHEDULER's own message, carried verbatim so the console
    /// can show it without kubectl (#3711).
    /// </summary>
    [JsonPropertyName("message")]
    public string? Message { get; init; }

    /// <summary>
    /// Model identifier
    /// </summary>
    [JsonPropertyName("model_id")]
    public required string ModelId { get; init; }

    /// <summary>The <c>model_type</c> property.</summary>
    [JsonPropertyName("model_type")]
    public required ModelType ModelType { get; init; }

    /// <summary>
    /// CRD resource name
    /// </summary>
    [JsonPropertyName("name")]
    public required string Name { get; init; }

    /// <summary>The <c>phase</c> property.</summary>
    [JsonPropertyName("phase")]
    public ModelServingPhase? Phase { get; init; }

    /// <summary>
    /// Ready replicas
    /// </summary>
    [JsonPropertyName("ready_replicas")]
    public required int ReadyReplicas { get; init; }

    /// <summary>
    /// Machine-readable reason behind [<c>Self::phase</c>] — <c>Unschedulable</c>,
    /// <c>GpuBudgetExceeded</c>, <c>NotEntitled</c>… <c>None</c> while nothing is wrong.
    /// </summary>
    [JsonPropertyName("reason")]
    public string? Reason { get; init; }

    /// <summary>The <c>resources</c> property.</summary>
    [JsonPropertyName("resources")]
    public required ModelResources Resources { get; init; }

    /// <summary>The <c>runtime</c> property.</summary>
    [JsonPropertyName("runtime")]
    public required ModelRuntime Runtime { get; init; }

    /// <summary>
    /// Total desired replicas
    /// </summary>
    [JsonPropertyName("total_replicas")]
    public required int TotalReplicas { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(ModelServingResponse? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Config, other.Config)
        && global::Hyperfluid.Equality.Equal(DecisionSurfaces, other.DecisionSurfaces)
        && global::Hyperfluid.Equality.Equal(DisplayName, other.DisplayName)
        && global::Hyperfluid.Equality.Equal(Enabled, other.Enabled)
        && global::Hyperfluid.Equality.Equal(Endpoint, other.Endpoint)
        && global::Hyperfluid.Equality.Equal(Message, other.Message)
        && global::Hyperfluid.Equality.Equal(ModelId, other.ModelId)
        && global::Hyperfluid.Equality.Equal(ModelType, other.ModelType)
        && global::Hyperfluid.Equality.Equal(Name, other.Name)
        && global::Hyperfluid.Equality.Equal(Phase, other.Phase)
        && global::Hyperfluid.Equality.Equal(ReadyReplicas, other.ReadyReplicas)
        && global::Hyperfluid.Equality.Equal(Reason, other.Reason)
        && global::Hyperfluid.Equality.Equal(Resources, other.Resources)
        && global::Hyperfluid.Equality.Equal(Runtime, other.Runtime)
        && global::Hyperfluid.Equality.Equal(TotalReplicas, other.TotalReplicas)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Config));
        hash.Add(global::Hyperfluid.Equality.Hash(DecisionSurfaces));
        hash.Add(global::Hyperfluid.Equality.Hash(DisplayName));
        hash.Add(global::Hyperfluid.Equality.Hash(Enabled));
        hash.Add(global::Hyperfluid.Equality.Hash(Endpoint));
        hash.Add(global::Hyperfluid.Equality.Hash(Message));
        hash.Add(global::Hyperfluid.Equality.Hash(ModelId));
        hash.Add(global::Hyperfluid.Equality.Hash(ModelType));
        hash.Add(global::Hyperfluid.Equality.Hash(Name));
        hash.Add(global::Hyperfluid.Equality.Hash(Phase));
        hash.Add(global::Hyperfluid.Equality.Hash(ReadyReplicas));
        hash.Add(global::Hyperfluid.Equality.Hash(Reason));
        hash.Add(global::Hyperfluid.Equality.Hash(Resources));
        hash.Add(global::Hyperfluid.Equality.Hash(Runtime));
        hash.Add(global::Hyperfluid.Equality.Hash(TotalReplicas));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

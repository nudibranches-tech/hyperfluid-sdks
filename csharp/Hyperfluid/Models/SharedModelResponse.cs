// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>SharedModelResponse</c> object.</summary>
public sealed partial record SharedModelResponse
{
    /// <summary>
    /// Flavor-only: the highest-weight ready target's shared-model name (the
    /// one shown to users as "active").
    /// </summary>
    [JsonPropertyName("active_model")]
    public string? ActiveModel { get; init; }

    /// <summary>
    /// Served context window; a flavor carries its active target's.
    /// </summary>
    [JsonPropertyName("context_tokens")]
    public int? ContextTokens { get; init; }

    /// <summary>
    /// CPU resources
    /// </summary>
    [JsonPropertyName("cpu")]
    public required string Cpu { get; init; }

    /// <summary>
    /// Price of one decision in micro-credits, as the gateway bills it: the
    /// serving's own price, else the gateway default for a decision model. A
    /// decision flavor carries its active target's. <c>null</c> when no decision
    /// price applies to the row.
    /// </summary>
    [JsonPropertyName("decision_price_micro_credits")]
    public long? DecisionPriceMicroCredits { get; init; }

    /// <summary>
    /// Decision surfaces the serving declares (<c>systemone</c>, <c>chat-logprobs</c>,
    /// <c>score</c>); a decision flavor carries its active target's. Empty for a
    /// model that declares none — a generation model still answers decisions
    /// through <c>chat-logprobs</c> without declaring it. <c>serde(default)</c> so a
    /// gateway that predates decision models parses as "none declared".
    /// </summary>
    [JsonPropertyName("decision_surfaces")]
    public IReadOnlyList<DecisionSurface>? DecisionSurfaces { get; init; }

    /// <summary>
    /// The effort that runs when a request names none, one of
    /// <c>reasoning_efforts</c>; a flavor carries its active target's. <c>null</c> when
    /// the model declares no default. <c>serde(default)</c> for a gateway that
    /// predates the field.
    /// </summary>
    [JsonPropertyName("default_reasoning_effort")]
    public string? DefaultReasoningEffort { get; init; }

    /// <summary>
    /// Endpoint URL
    /// </summary>
    [JsonPropertyName("endpoint")]
    public string? Endpoint { get; init; }

    /// <summary>
    /// GPU count — one container's limit, so a per-pod figure. Multiply by
    /// <c>replicas</c> for what the model occupies cluster-wide.
    /// </summary>
    [JsonPropertyName("gpu")]
    public required int Gpu { get; init; }

    /// <summary>
    /// <c>"model"</c> for a raw shared model, <c>"flavor"</c> for a platform-owned
    /// <c>ModelFlavor</c> binding (ADR-0032). Existing entries carry <c>kind:
    /// "model"</c> and <c>None</c> for the fields below, so this stays
    /// backward-compatible for callers that don't know about flavors yet.
    /// </summary>
    [JsonPropertyName("kind")]
    public required string Kind { get; init; }

    /// <summary>
    /// Output limit the serving reports to clients (a flavor carries its
    /// active target's); <c>null</c> when unknown. <c>serde(default)</c> for a gateway
    /// that predates the field.
    /// </summary>
    [JsonPropertyName("max_output_tokens")]
    public int? MaxOutputTokens { get; init; }

    /// <summary>
    /// Autoscaler ceiling (<c>spec.scaling.maxReplicas</c>, or a classic
    /// InferenceService's <c>predictor.maxReplicas</c>); <c>null</c> when the pod count
    /// is fixed.
    /// </summary>
    [JsonPropertyName("max_replicas")]
    public int? MaxReplicas { get; init; }

    /// <summary>
    /// Memory resources
    /// </summary>
    [JsonPropertyName("memory")]
    public required string Memory { get; init; }

    /// <summary>
    /// Model type (generation, embedding, ocr)
    /// </summary>
    [JsonPropertyName("model_type")]
    public required string ModelType { get; init; }

    /// <summary>
    /// InferenceService name (or external-model name), or a flavor's public
    /// routing name when <c>kind == "flavor"</c>
    /// </summary>
    [JsonPropertyName("name")]
    public required string Name { get; init; }

    /// <summary>
    /// Current phase (Ready, Provisioning, Failed) — or a flavor's phase
    /// (Bound, Degraded, Unbound) when <c>kind == "flavor"</c>
    /// </summary>
    [JsonPropertyName("phase")]
    public required string Phase { get; init; }

    /// <summary>The <c>protocol</c> property.</summary>
    [JsonPropertyName("protocol")]
    public ModelProtocol? Protocol { get; init; }

    /// <summary>
    /// Quantization label of the served weights (<c>FP8</c>, <c>AWQ</c>, <c>Q4_K_M</c>…); a
    /// flavor carries its active target's. <c>null</c> when unknown. <c>serde(default)</c>
    /// for a gateway that predates the field.
    /// </summary>
    [JsonPropertyName("quantization")]
    public string? Quantization { get; init; }

    /// <summary>
    /// Reasoning efforts the serving declares (a flavor carries its active
    /// target's); empty = no effort menu. <c>serde(default)</c> for a gateway that
    /// predates the field.
    /// </summary>
    [JsonPropertyName("reasoning_efforts")]
    public IReadOnlyList<string>? ReasoningEfforts { get; init; }

    /// <summary>The <c>reasoning_kind</c> property.</summary>
    [JsonPropertyName("reasoning_kind")]
    public ReasoningKind? ReasoningKind { get; init; }

    /// <summary>
    /// Pods behind the serving: <c>1</c> for the ordinary single-pod serving, <c>0</c>
    /// for one scaled to zero, the autoscaler's floor when <c>max_replicas</c> is
    /// set. <c>null</c> when there is no serving to measure — an externally-hosted
    /// model, or a <c>kind: "flavor"</c> row, which names a binding rather than a
    /// deployment.
    /// </summary>
    [JsonPropertyName("replicas")]
    public int? Replicas { get; init; }

    /// <summary>
    /// Inference engine (<c>vllm</c>, <c>sglang</c>, <c>tgi</c>, …), <c>external</c> for a model
    /// hosted off-cluster, or <c>unknown</c> when the serving's spec names none.
    /// </summary>
    [JsonPropertyName("runtime")]
    public required string Runtime { get; init; }

    /// <summary>
    /// Whether the platform can actually serve traffic to this model.
    /// </summary>
    /// <remarks>
    /// <para>
    /// The default is <c>true</c>, NOT <c>serde</c>'s default for a <c>bool</c>. This struct
    /// also parses the gateway's catalog JSON, and during a rollout the
    /// gateway may still be a build that predates the field: defaulting to
    /// <c>false</c> there would mark every model unservable at once and empty every
    /// picker in the console. "Assume usable unless told otherwise" is the
    /// only safe direction for a compatibility default.
    /// </para>
    /// <para>
    /// This is a read-only response DTO, not a CRD spec — the platform rule
    /// against persisting a default into a <c>spec</c> does not apply: nothing here
    /// is ever written back to Kubernetes.
    /// </para>
    /// </remarks>
    [JsonPropertyName("servable")]
    public bool? Servable { get; init; }

    /// <summary>
    /// Served model name (the OpenAI <c>model</c> id)
    /// </summary>
    [JsonPropertyName("served_model_name")]
    public string? ServedModelName { get; init; }

    /// <summary>
    /// Whether the model advertises tool calling; a flavor carries its active
    /// target's.
    /// </summary>
    [JsonPropertyName("tool_calling")]
    public bool? ToolCalling { get; init; }

    /// <summary>
    /// Price of one second of transcribed audio in micro-credits, as the
    /// gateway bills it: the serving's own price, else the gateway default.
    /// <c>null</c> on every row that is not a transcription model, and on a
    /// transcription row of a gateway that predates the field. <c>0</c> is a price:
    /// it means the model is free, not that none applies.
    /// </summary>
    [JsonPropertyName("transcription_price_micro_credits_per_second")]
    public long? TranscriptionPriceMicroCreditsPerSecond { get; init; }

    /// <summary>
    /// Free-text detail for an administrator, when the platform has something
    /// specific to add beyond the code. <c>null</c> unless the gateway filled it in.
    /// </summary>
    [JsonPropertyName("unservable_detail")]
    public string? UnservableDetail { get; init; }

    /// <summary>
    /// Stable machine code for why not (<c>unsupported_protocol</c> /
    /// <c>unknown_protocol</c>), <c>null</c> when <c>servable</c>. The console translates the
    /// code; the operator branches on it.
    /// </summary>
    [JsonPropertyName("unservable_reason")]
    public string? UnservableReason { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(SharedModelResponse? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(ActiveModel, other.ActiveModel)
        && global::Hyperfluid.Equality.Equal(ContextTokens, other.ContextTokens)
        && global::Hyperfluid.Equality.Equal(Cpu, other.Cpu)
        && global::Hyperfluid.Equality.Equal(DecisionPriceMicroCredits, other.DecisionPriceMicroCredits)
        && global::Hyperfluid.Equality.Equal(DecisionSurfaces, other.DecisionSurfaces)
        && global::Hyperfluid.Equality.Equal(DefaultReasoningEffort, other.DefaultReasoningEffort)
        && global::Hyperfluid.Equality.Equal(Endpoint, other.Endpoint)
        && global::Hyperfluid.Equality.Equal(Gpu, other.Gpu)
        && global::Hyperfluid.Equality.Equal(Kind, other.Kind)
        && global::Hyperfluid.Equality.Equal(MaxOutputTokens, other.MaxOutputTokens)
        && global::Hyperfluid.Equality.Equal(MaxReplicas, other.MaxReplicas)
        && global::Hyperfluid.Equality.Equal(Memory, other.Memory)
        && global::Hyperfluid.Equality.Equal(ModelType, other.ModelType)
        && global::Hyperfluid.Equality.Equal(Name, other.Name)
        && global::Hyperfluid.Equality.Equal(Phase, other.Phase)
        && global::Hyperfluid.Equality.Equal(Protocol, other.Protocol)
        && global::Hyperfluid.Equality.Equal(Quantization, other.Quantization)
        && global::Hyperfluid.Equality.Equal(ReasoningEfforts, other.ReasoningEfforts)
        && global::Hyperfluid.Equality.Equal(ReasoningKind, other.ReasoningKind)
        && global::Hyperfluid.Equality.Equal(Replicas, other.Replicas)
        && global::Hyperfluid.Equality.Equal(Runtime, other.Runtime)
        && global::Hyperfluid.Equality.Equal(Servable, other.Servable)
        && global::Hyperfluid.Equality.Equal(ServedModelName, other.ServedModelName)
        && global::Hyperfluid.Equality.Equal(ToolCalling, other.ToolCalling)
        && global::Hyperfluid.Equality.Equal(
            TranscriptionPriceMicroCreditsPerSecond,
            other.TranscriptionPriceMicroCreditsPerSecond
        )
        && global::Hyperfluid.Equality.Equal(UnservableDetail, other.UnservableDetail)
        && global::Hyperfluid.Equality.Equal(UnservableReason, other.UnservableReason)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(ActiveModel));
        hash.Add(global::Hyperfluid.Equality.Hash(ContextTokens));
        hash.Add(global::Hyperfluid.Equality.Hash(Cpu));
        hash.Add(global::Hyperfluid.Equality.Hash(DecisionPriceMicroCredits));
        hash.Add(global::Hyperfluid.Equality.Hash(DecisionSurfaces));
        hash.Add(global::Hyperfluid.Equality.Hash(DefaultReasoningEffort));
        hash.Add(global::Hyperfluid.Equality.Hash(Endpoint));
        hash.Add(global::Hyperfluid.Equality.Hash(Gpu));
        hash.Add(global::Hyperfluid.Equality.Hash(Kind));
        hash.Add(global::Hyperfluid.Equality.Hash(MaxOutputTokens));
        hash.Add(global::Hyperfluid.Equality.Hash(MaxReplicas));
        hash.Add(global::Hyperfluid.Equality.Hash(Memory));
        hash.Add(global::Hyperfluid.Equality.Hash(ModelType));
        hash.Add(global::Hyperfluid.Equality.Hash(Name));
        hash.Add(global::Hyperfluid.Equality.Hash(Phase));
        hash.Add(global::Hyperfluid.Equality.Hash(Protocol));
        hash.Add(global::Hyperfluid.Equality.Hash(Quantization));
        hash.Add(global::Hyperfluid.Equality.Hash(ReasoningEfforts));
        hash.Add(global::Hyperfluid.Equality.Hash(ReasoningKind));
        hash.Add(global::Hyperfluid.Equality.Hash(Replicas));
        hash.Add(global::Hyperfluid.Equality.Hash(Runtime));
        hash.Add(global::Hyperfluid.Equality.Hash(Servable));
        hash.Add(global::Hyperfluid.Equality.Hash(ServedModelName));
        hash.Add(global::Hyperfluid.Equality.Hash(ToolCalling));
        hash.Add(global::Hyperfluid.Equality.Hash(TranscriptionPriceMicroCreditsPerSecond));
        hash.Add(global::Hyperfluid.Equality.Hash(UnservableDetail));
        hash.Add(global::Hyperfluid.Equality.Hash(UnservableReason));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}

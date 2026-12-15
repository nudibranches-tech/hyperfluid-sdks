// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeInteger,
  decodeList,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import { type DecisionSurface, DecisionSurfaceSerializer } from "./decisionSurface.js";
import { type ModelProtocol, ModelProtocolSerializer } from "./modelProtocol.js";
import { type ReasoningKind, ReasoningKindSerializer } from "./reasoningKind.js";

export interface SharedModelResponse {
  /**
   * Flavor-only: the highest-weight ready target's shared-model name (the
   * one shown to users as "active").
   */
  activeModel?: string | null | undefined;
  /** Served context window; a flavor carries its active target's. */
  contextTokens?: number | null | undefined;
  /** CPU resources */
  cpu: string;
  /**
   * Price of one decision in micro-credits, as the gateway bills it: the
   * serving's own price, else the gateway default for a decision model. A
   * decision flavor carries its active target's. `null` when no decision
   * price applies to the row.
   */
  decisionPriceMicroCredits?: number | null | undefined;
  /**
   * Decision surfaces the serving declares (`systemone`, `chat-logprobs`,
   * `score`); a decision flavor carries its active target's. Empty for a
   * model that declares none — a generation model still answers decisions
   * through `chat-logprobs` without declaring it. `serde(default)` so a
   * gateway that predates decision models parses as "none declared".
   */
  decisionSurfaces?: (DecisionSurface | (string & {}))[] | undefined;
  /**
   * The effort that runs when a request names none, one of
   * `reasoning_efforts`; a flavor carries its active target's. `null` when
   * the model declares no default. `serde(default)` for a gateway that
   * predates the field.
   */
  defaultReasoningEffort?: string | null | undefined;
  /** Endpoint URL */
  endpoint?: string | null | undefined;
  /**
   * GPU count — one container's limit, so a per-pod figure. Multiply by
   * `replicas` for what the model occupies cluster-wide.
   */
  gpu: number;
  /**
   * `"model"` for a raw shared model, `"flavor"` for a platform-owned
   * `ModelFlavor` binding (ADR-0032). Existing entries carry `kind:
   * "model"` and `None` for the fields below, so this stays
   * backward-compatible for callers that don't know about flavors yet.
   */
  kind: string;
  /**
   * Output limit the serving reports to clients (a flavor carries its
   * active target's); `null` when unknown. `serde(default)` for a gateway
   * that predates the field.
   */
  maxOutputTokens?: number | null | undefined;
  /**
   * Autoscaler ceiling (`spec.scaling.maxReplicas`, or a classic
   * InferenceService's `predictor.maxReplicas`); `null` when the pod count
   * is fixed.
   */
  maxReplicas?: number | null | undefined;
  /** Memory resources */
  memory: string;
  /** Model type (generation, embedding, ocr) */
  modelType: string;
  /**
   * InferenceService name (or external-model name), or a flavor's public
   * routing name when `kind == "flavor"`
   */
  name: string;
  /**
   * Current phase (Ready, Provisioning, Failed) — or a flavor's phase
   * (Bound, Degraded, Unbound) when `kind == "flavor"`
   */
  phase: string;
  protocol?: (ModelProtocol | (string & {})) | undefined;
  /**
   * Quantization label of the served weights (`FP8`, `AWQ`, `Q4_K_M`…); a
   * flavor carries its active target's. `null` when unknown. `serde(default)`
   * for a gateway that predates the field.
   */
  quantization?: string | null | undefined;
  /**
   * Reasoning efforts the serving declares (a flavor carries its active
   * target's); empty = no effort menu. `serde(default)` for a gateway that
   * predates the field.
   */
  reasoningEfforts?: string[] | undefined;
  reasoningKind?: (ReasoningKind | (string & {})) | null | undefined;
  /**
   * Pods behind the serving: `1` for the ordinary single-pod serving, `0`
   * for one scaled to zero, the autoscaler's floor when `max_replicas` is
   * set. `null` when there is no serving to measure — an externally-hosted
   * model, or a `kind: "flavor"` row, which names a binding rather than a
   * deployment.
   */
  replicas?: number | null | undefined;
  /**
   * Inference engine (`vllm`, `sglang`, `tgi`, …), `external` for a model
   * hosted off-cluster, or `unknown` when the serving's spec names none.
   */
  runtime: string;
  /**
   * Whether the platform can actually serve traffic to this model.
   *
   * The default is `true`, NOT `serde`'s default for a `bool`. This struct
   * also parses the gateway's catalog JSON, and during a rollout the
   * gateway may still be a build that predates the field: defaulting to
   * `false` there would mark every model unservable at once and empty every
   * picker in the console. "Assume usable unless told otherwise" is the
   * only safe direction for a compatibility default.
   *
   * This is a read-only response DTO, not a CRD spec — the platform rule
   * against persisting a default into a `spec` does not apply: nothing here
   * is ever written back to Kubernetes.
   */
  servable?: boolean | undefined;
  /** Served model name (the OpenAI `model` id) */
  servedModelName?: string | null | undefined;
  /**
   * Whether the model advertises tool calling; a flavor carries its active
   * target's.
   */
  toolCalling?: boolean | null | undefined;
  /**
   * Price of one second of transcribed audio in micro-credits, as the
   * gateway bills it: the serving's own price, else the gateway default.
   * `null` on every row that is not a transcription model, and on a
   * transcription row of a gateway that predates the field. `0` is a price:
   * it means the model is free, not that none applies.
   */
  transcriptionPriceMicroCreditsPerSecond?: number | null | undefined;
  /**
   * Free-text detail for an administrator, when the platform has something
   * specific to add beyond the code. `null` unless the gateway filled it in.
   */
  unservableDetail?: string | null | undefined;
  /**
   * Stable machine code for why not (`unsupported_protocol` /
   * `unknown_protocol`), `null` when `servable`. The console translates the
   * code; the operator branches on it.
   */
  unservableReason?: string | null | undefined;
}

/** Converts `SharedModelResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const SharedModelResponseSerializer = {
  parse(json: any, path = "$"): SharedModelResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "active_model",
        "context_tokens",
        "cpu",
        "decision_price_micro_credits",
        "decision_surfaces",
        "default_reasoning_effort",
        "endpoint",
        "gpu",
        "kind",
        "max_output_tokens",
        "max_replicas",
        "memory",
        "model_type",
        "name",
        "phase",
        "protocol",
        "quantization",
        "reasoning_efforts",
        "reasoning_kind",
        "replicas",
        "runtime",
        "servable",
        "served_model_name",
        "tool_calling",
        "transcription_price_micro_credits_per_second",
        "unservable_detail",
        "unservable_reason",
      ]),
      activeModel:
        json["active_model"] != null
          ? decodeString(json["active_model"], path, "active_model")
          : json["active_model"],
      contextTokens:
        json["context_tokens"] != null
          ? decodeInteger(json["context_tokens"], path, "context_tokens")
          : json["context_tokens"],
      cpu: decodeString(json["cpu"], path, "cpu"),
      decisionPriceMicroCredits:
        json["decision_price_micro_credits"] != null
          ? decodeInteger(
              json["decision_price_micro_credits"],
              path,
              "decision_price_micro_credits"
            )
          : json["decision_price_micro_credits"],
      decisionSurfaces:
        json["decision_surfaces"] != null
          ? decodeList(
              json["decision_surfaces"],
              path,
              "decision_surfaces",
              (item: any, p: string, i: number) =>
                DecisionSurfaceSerializer.parse(item, decodePath(p, i))
            )
          : undefined,
      defaultReasoningEffort:
        json["default_reasoning_effort"] != null
          ? decodeString(
              json["default_reasoning_effort"],
              path,
              "default_reasoning_effort"
            )
          : json["default_reasoning_effort"],
      endpoint:
        json["endpoint"] != null
          ? decodeString(json["endpoint"], path, "endpoint")
          : json["endpoint"],
      gpu: decodeInteger(json["gpu"], path, "gpu"),
      kind: decodeString(json["kind"], path, "kind"),
      maxOutputTokens:
        json["max_output_tokens"] != null
          ? decodeInteger(json["max_output_tokens"], path, "max_output_tokens")
          : json["max_output_tokens"],
      maxReplicas:
        json["max_replicas"] != null
          ? decodeInteger(json["max_replicas"], path, "max_replicas")
          : json["max_replicas"],
      memory: decodeString(json["memory"], path, "memory"),
      modelType: decodeString(json["model_type"], path, "model_type"),
      name: decodeString(json["name"], path, "name"),
      phase: decodeString(json["phase"], path, "phase"),
      protocol:
        json["protocol"] != null
          ? ModelProtocolSerializer.parse(json["protocol"], decodePath(path, "protocol"))
          : undefined,
      quantization:
        json["quantization"] != null
          ? decodeString(json["quantization"], path, "quantization")
          : json["quantization"],
      reasoningEfforts:
        json["reasoning_efforts"] != null
          ? decodeList(
              json["reasoning_efforts"],
              path,
              "reasoning_efforts",
              (item: any, p: string, i: number) => decodeString(item, p, i)
            )
          : undefined,
      reasoningKind:
        json["reasoning_kind"] != null
          ? ReasoningKindSerializer.parse(
              json["reasoning_kind"],
              decodePath(path, "reasoning_kind")
            )
          : json["reasoning_kind"],
      replicas:
        json["replicas"] != null
          ? decodeInteger(json["replicas"], path, "replicas")
          : json["replicas"],
      runtime: decodeString(json["runtime"], path, "runtime"),
      servable:
        json["servable"] != null
          ? decodeBoolean(json["servable"], path, "servable")
          : undefined,
      servedModelName:
        json["served_model_name"] != null
          ? decodeString(json["served_model_name"], path, "served_model_name")
          : json["served_model_name"],
      toolCalling:
        json["tool_calling"] != null
          ? decodeBoolean(json["tool_calling"], path, "tool_calling")
          : json["tool_calling"],
      transcriptionPriceMicroCreditsPerSecond:
        json["transcription_price_micro_credits_per_second"] != null
          ? decodeInteger(
              json["transcription_price_micro_credits_per_second"],
              path,
              "transcription_price_micro_credits_per_second"
            )
          : json["transcription_price_micro_credits_per_second"],
      unservableDetail:
        json["unservable_detail"] != null
          ? decodeString(json["unservable_detail"], path, "unservable_detail")
          : json["unservable_detail"],
      unservableReason:
        json["unservable_reason"] != null
          ? decodeString(json["unservable_reason"], path, "unservable_reason")
          : json["unservable_reason"],
    };
  },

  serialize(value: SharedModelResponse): any {
    return {
      ...extraProperties(value, [
        "activeModel",
        "contextTokens",
        "cpu",
        "decisionPriceMicroCredits",
        "decisionSurfaces",
        "defaultReasoningEffort",
        "endpoint",
        "gpu",
        "kind",
        "maxOutputTokens",
        "maxReplicas",
        "memory",
        "modelType",
        "name",
        "phase",
        "protocol",
        "quantization",
        "reasoningEfforts",
        "reasoningKind",
        "replicas",
        "runtime",
        "servable",
        "servedModelName",
        "toolCalling",
        "transcriptionPriceMicroCreditsPerSecond",
        "unservableDetail",
        "unservableReason",
      ]),
      active_model: value.activeModel,
      context_tokens: value.contextTokens,
      cpu: value.cpu,
      decision_price_micro_credits: value.decisionPriceMicroCredits,
      decision_surfaces:
        value.decisionSurfaces != null
          ? value.decisionSurfaces.map((item: any) =>
              DecisionSurfaceSerializer.serialize(item)
            )
          : undefined,
      default_reasoning_effort: value.defaultReasoningEffort,
      endpoint: value.endpoint,
      gpu: value.gpu,
      kind: value.kind,
      max_output_tokens: value.maxOutputTokens,
      max_replicas: value.maxReplicas,
      memory: value.memory,
      model_type: value.modelType,
      name: value.name,
      phase: value.phase,
      protocol:
        value.protocol != null
          ? ModelProtocolSerializer.serialize(value.protocol)
          : undefined,
      quantization: value.quantization,
      reasoning_efforts: value.reasoningEfforts,
      reasoning_kind:
        value.reasoningKind != null
          ? ReasoningKindSerializer.serialize(value.reasoningKind)
          : value.reasoningKind,
      replicas: value.replicas,
      runtime: value.runtime,
      servable: value.servable,
      served_model_name: value.servedModelName,
      tool_calling: value.toolCalling,
      transcription_price_micro_credits_per_second:
        value.transcriptionPriceMicroCreditsPerSecond,
      unservable_detail: value.unservableDetail,
      unservable_reason: value.unservableReason,
    };
  },
};

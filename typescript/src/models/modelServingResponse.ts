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
import { type ModelConfig, ModelConfigSerializer } from "./modelConfig.js";
import { type ModelResources, ModelResourcesSerializer } from "./modelResources.js";
import { type ModelRuntime, ModelRuntimeSerializer } from "./modelRuntime.js";
import {
  type ModelServingPhase,
  ModelServingPhaseSerializer,
} from "./modelServingPhase.js";
import { type ModelType, ModelTypeSerializer } from "./modelType.js";

export interface ModelServingResponse {
  config: ModelConfig;
  /**
   * The decision surfaces this serving exposes, as published by the
   * operator (decision servings only; `None` otherwise).
   */
  decisionSurfaces?: (DecisionSurface | (string & {}))[] | null | undefined;
  /** Human-readable display name */
  displayName: string;
  /**
   * `false` when the workload has been stopped (#3712) — still listed,
   * still deletable, holding no GPU.
   */
  enabled: boolean;
  /** OpenAI-compatible endpoint */
  endpoint?: string | null | undefined;
  /**
   * The human sentence behind [`Self::phase`]. For an unschedulable pod
   * this is the SCHEDULER's own message, carried verbatim so the console
   * can show it without kubectl (#3711).
   */
  message?: string | null | undefined;
  /** Model identifier */
  modelId: string;
  modelType: ModelType | (string & {});
  /** CRD resource name */
  name: string;
  phase?: (ModelServingPhase | (string & {})) | null | undefined;
  /** Ready replicas */
  readyReplicas: number;
  /**
   * Machine-readable reason behind [`Self::phase`] — `Unschedulable`,
   * `GpuBudgetExceeded`, `NotEntitled`… `None` while nothing is wrong.
   */
  reason?: string | null | undefined;
  resources: ModelResources;
  runtime: ModelRuntime | (string & {});
  /** Total desired replicas */
  totalReplicas: number;
}

/** Converts `ModelServingResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const ModelServingResponseSerializer = {
  parse(json: any, path = "$"): ModelServingResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "config",
        "decision_surfaces",
        "display_name",
        "enabled",
        "endpoint",
        "message",
        "model_id",
        "model_type",
        "name",
        "phase",
        "ready_replicas",
        "reason",
        "resources",
        "runtime",
        "total_replicas",
      ]),
      config: ModelConfigSerializer.parse(json["config"], decodePath(path, "config")),
      decisionSurfaces:
        json["decision_surfaces"] != null
          ? decodeList(
              json["decision_surfaces"],
              path,
              "decision_surfaces",
              (item: any, p: string, i: number) =>
                DecisionSurfaceSerializer.parse(item, decodePath(p, i))
            )
          : json["decision_surfaces"],
      displayName: decodeString(json["display_name"], path, "display_name"),
      enabled: decodeBoolean(json["enabled"], path, "enabled"),
      endpoint:
        json["endpoint"] != null
          ? decodeString(json["endpoint"], path, "endpoint")
          : json["endpoint"],
      message:
        json["message"] != null
          ? decodeString(json["message"], path, "message")
          : json["message"],
      modelId: decodeString(json["model_id"], path, "model_id"),
      modelType: ModelTypeSerializer.parse(
        json["model_type"],
        decodePath(path, "model_type")
      ),
      name: decodeString(json["name"], path, "name"),
      phase:
        json["phase"] != null
          ? ModelServingPhaseSerializer.parse(json["phase"], decodePath(path, "phase"))
          : json["phase"],
      readyReplicas: decodeInteger(json["ready_replicas"], path, "ready_replicas"),
      reason:
        json["reason"] != null
          ? decodeString(json["reason"], path, "reason")
          : json["reason"],
      resources: ModelResourcesSerializer.parse(
        json["resources"],
        decodePath(path, "resources")
      ),
      runtime: ModelRuntimeSerializer.parse(json["runtime"], decodePath(path, "runtime")),
      totalReplicas: decodeInteger(json["total_replicas"], path, "total_replicas"),
    };
  },

  serialize(value: ModelServingResponse): any {
    return {
      ...extraProperties(value, [
        "config",
        "decisionSurfaces",
        "displayName",
        "enabled",
        "endpoint",
        "message",
        "modelId",
        "modelType",
        "name",
        "phase",
        "readyReplicas",
        "reason",
        "resources",
        "runtime",
        "totalReplicas",
      ]),
      config: ModelConfigSerializer.serialize(value.config),
      decision_surfaces:
        value.decisionSurfaces != null
          ? value.decisionSurfaces.map((item: any) =>
              DecisionSurfaceSerializer.serialize(item)
            )
          : value.decisionSurfaces,
      display_name: value.displayName,
      enabled: value.enabled,
      endpoint: value.endpoint,
      message: value.message,
      model_id: value.modelId,
      model_type: ModelTypeSerializer.serialize(value.modelType),
      name: value.name,
      phase:
        value.phase != null
          ? ModelServingPhaseSerializer.serialize(value.phase)
          : value.phase,
      ready_replicas: value.readyReplicas,
      reason: value.reason,
      resources: ModelResourcesSerializer.serialize(value.resources),
      runtime: ModelRuntimeSerializer.serialize(value.runtime),
      total_replicas: value.totalReplicas,
    };
  },
};

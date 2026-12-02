// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeDateTime,
  decodeInteger,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import {
  type ArgocdOperationPhase,
  ArgocdOperationPhaseSerializer,
} from "./argocdOperationPhase.js";

export interface ArgocdOperationInfo {
  finishedAt?: Date | null | undefined;
  /** Argo CD's text, sanitized. */
  message?: string | null | undefined;
  phase: ArgocdOperationPhase | (string & {});
  resourcesDone?: number | null | undefined;
  resourcesTotal?: number | null | undefined;
  revision?: string | null | undefined;
  startedAt?: Date | null | undefined;
}

/** Converts `ArgocdOperationInfo` values from (`parse`) and to (`serialize`) their JSON form. */
export const ArgocdOperationInfoSerializer = {
  parse(json: any, path = "$"): ArgocdOperationInfo {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "finished_at",
        "message",
        "phase",
        "resources_done",
        "resources_total",
        "revision",
        "started_at",
      ]),
      finishedAt:
        json["finished_at"] != null
          ? decodeDateTime(json["finished_at"], path, "finished_at")
          : json["finished_at"],
      message:
        json["message"] != null
          ? decodeString(json["message"], path, "message")
          : json["message"],
      phase: ArgocdOperationPhaseSerializer.parse(
        json["phase"],
        decodePath(path, "phase")
      ),
      resourcesDone:
        json["resources_done"] != null
          ? decodeInteger(json["resources_done"], path, "resources_done")
          : json["resources_done"],
      resourcesTotal:
        json["resources_total"] != null
          ? decodeInteger(json["resources_total"], path, "resources_total")
          : json["resources_total"],
      revision:
        json["revision"] != null
          ? decodeString(json["revision"], path, "revision")
          : json["revision"],
      startedAt:
        json["started_at"] != null
          ? decodeDateTime(json["started_at"], path, "started_at")
          : json["started_at"],
    };
  },

  serialize(value: ArgocdOperationInfo): any {
    return {
      ...extraProperties(value, [
        "finishedAt",
        "message",
        "phase",
        "resourcesDone",
        "resourcesTotal",
        "revision",
        "startedAt",
      ]),
      finished_at: value.finishedAt,
      message: value.message,
      phase: ArgocdOperationPhaseSerializer.serialize(value.phase),
      resources_done: value.resourcesDone,
      resources_total: value.resourcesTotal,
      revision: value.revision,
      started_at: value.startedAt,
    };
  },
};

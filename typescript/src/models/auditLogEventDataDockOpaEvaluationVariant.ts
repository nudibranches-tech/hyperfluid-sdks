// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import { type OpaDecisionLog, OpaDecisionLogSerializer } from "./opaDecisionLog.js";

export interface AuditLogEventDataDockOpaEvaluationVariant {
  data: OpaDecisionLog;
  type: "data_dock_opa_evaluation";
}

/** Converts `AuditLogEventDataDockOpaEvaluationVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const AuditLogEventDataDockOpaEvaluationVariantSerializer = {
  parse(json: any, path = "$"): AuditLogEventDataDockOpaEvaluationVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["data", "type"]),
      data: OpaDecisionLogSerializer.parse(json["data"], decodePath(path, "data")),
      type:
        json["type"] != null
          ? (decodeString(json["type"], path, "type") as "data_dock_opa_evaluation")
          : "data_dock_opa_evaluation",
    };
  },

  serialize(value: AuditLogEventDataDockOpaEvaluationVariant): any {
    return {
      ...extraProperties(value, ["data", "type"]),
      data: OpaDecisionLogSerializer.serialize(value.data),
      type: value.type ?? "data_dock_opa_evaluation",
    };
  },
};

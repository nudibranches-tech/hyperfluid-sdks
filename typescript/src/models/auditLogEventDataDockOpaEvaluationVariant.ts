// this file is @generated
import { extraProperties } from "../json.js";
import { type OpaDecisionLog, OpaDecisionLogSerializer } from "./opaDecisionLog.js";

export interface AuditLogEventDataDockOpaEvaluationVariant {
  data: OpaDecisionLog;
  type: "data_dock_opa_evaluation";
}

/** Converts `AuditLogEventDataDockOpaEvaluationVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const AuditLogEventDataDockOpaEvaluationVariantSerializer = {
  parse(json: any): AuditLogEventDataDockOpaEvaluationVariant {
    return {
      ...extraProperties(json, ["data", "type"]),
      data: OpaDecisionLogSerializer.parse(json["data"]),
      type: json["type"] ?? "data_dock_opa_evaluation",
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

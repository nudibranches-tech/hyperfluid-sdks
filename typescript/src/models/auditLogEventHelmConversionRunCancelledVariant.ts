// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type HelmConversionRunCancelledLog,
  HelmConversionRunCancelledLogSerializer,
} from "./helmConversionRunCancelledLog.js";
/** A Helm Conversion run was cancelled by a member. */
export interface AuditLogEventHelmConversionRunCancelledVariant {
  data: HelmConversionRunCancelledLog;
  type: "helm_conversion_run_cancelled";
}

/** Converts `AuditLogEventHelmConversionRunCancelledVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const AuditLogEventHelmConversionRunCancelledVariantSerializer = {
  parse(json: any, path = "$"): AuditLogEventHelmConversionRunCancelledVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["data", "type"]),
      data: HelmConversionRunCancelledLogSerializer.parse(
        json["data"],
        decodePath(path, "data")
      ),
      type:
        json["type"] != null
          ? (decodeString(json["type"], path, "type") as "helm_conversion_run_cancelled")
          : "helm_conversion_run_cancelled",
    };
  },

  serialize(value: AuditLogEventHelmConversionRunCancelledVariant): any {
    return {
      ...extraProperties(value, ["data", "type"]),
      data: HelmConversionRunCancelledLogSerializer.serialize(value.data),
      type: value.type ?? "helm_conversion_run_cancelled",
    };
  },
};

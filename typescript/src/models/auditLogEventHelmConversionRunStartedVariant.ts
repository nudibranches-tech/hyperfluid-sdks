// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type HelmConversionRunStartedLog,
  HelmConversionRunStartedLogSerializer,
} from "./helmConversionRunStartedLog.js";
/** A Helm Conversion run was started. Names every secret the run will use, so each use of the organization's credentials names who asked. */
export interface AuditLogEventHelmConversionRunStartedVariant {
  data: HelmConversionRunStartedLog;
  type: "helm_conversion_run_started";
}

/** Converts `AuditLogEventHelmConversionRunStartedVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const AuditLogEventHelmConversionRunStartedVariantSerializer = {
  parse(json: any, path = "$"): AuditLogEventHelmConversionRunStartedVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["data", "type"]),
      data: HelmConversionRunStartedLogSerializer.parse(
        json["data"],
        decodePath(path, "data")
      ),
      type:
        json["type"] != null
          ? (decodeString(json["type"], path, "type") as "helm_conversion_run_started")
          : "helm_conversion_run_started",
    };
  },

  serialize(value: AuditLogEventHelmConversionRunStartedVariant): any {
    return {
      ...extraProperties(value, ["data", "type"]),
      data: HelmConversionRunStartedLogSerializer.serialize(value.data),
      type: value.type ?? "helm_conversion_run_started",
    };
  },
};

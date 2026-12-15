// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type YggdrasilProcessLog,
  YggdrasilProcessLogSerializer,
} from "./yggdrasilProcessLog.js";
/**
 * A step of Yggdrasil's engineering process (ADR-0060 D13.6): an approval or its dismissal,
 * an apply queued, done or sent back, a release cut, a sign-off, a pin, a Return, a run of
 * the Builder started. The record of truth, which outlives the Change and the product; the
 * Change's activity is a display copy.
 */
export interface AuditLogEventYggdrasilProcessVariant {
  data: YggdrasilProcessLog;
  type: "yggdrasil_process";
}

/** Converts `AuditLogEventYggdrasilProcessVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const AuditLogEventYggdrasilProcessVariantSerializer = {
  parse(json: any, path = "$"): AuditLogEventYggdrasilProcessVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["data", "type"]),
      data: YggdrasilProcessLogSerializer.parse(json["data"], decodePath(path, "data")),
      type:
        json["type"] != null
          ? (decodeString(json["type"], path, "type") as "yggdrasil_process")
          : "yggdrasil_process",
    };
  },

  serialize(value: AuditLogEventYggdrasilProcessVariant): any {
    return {
      ...extraProperties(value, ["data", "type"]),
      data: YggdrasilProcessLogSerializer.serialize(value.data),
      type: value.type ?? "yggdrasil_process",
    };
  },
};

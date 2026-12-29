// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type RuntimeSecurityAlertLog,
  RuntimeSecurityAlertLogSerializer,
} from "./runtimeSecurityAlertLog.js";
/** A runtime-security detection fired on a node. */
export interface AuditLogEventRuntimeSecurityAlertVariant {
  data: RuntimeSecurityAlertLog;
  type: "runtime_security_alert";
}

/** Converts `AuditLogEventRuntimeSecurityAlertVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const AuditLogEventRuntimeSecurityAlertVariantSerializer = {
  parse(json: any, path = "$"): AuditLogEventRuntimeSecurityAlertVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["data", "type"]),
      data: RuntimeSecurityAlertLogSerializer.parse(
        json["data"],
        decodePath(path, "data")
      ),
      type:
        json["type"] != null
          ? (decodeString(json["type"], path, "type") as "runtime_security_alert")
          : "runtime_security_alert",
    };
  },

  serialize(value: AuditLogEventRuntimeSecurityAlertVariant): any {
    return {
      ...extraProperties(value, ["data", "type"]),
      data: RuntimeSecurityAlertLogSerializer.serialize(value.data),
      type: value.type ?? "runtime_security_alert",
    };
  },
};

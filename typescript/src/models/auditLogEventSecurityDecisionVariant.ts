// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type SecurityDecisionLog,
  SecurityDecisionLogSerializer,
} from "./securityDecisionLog.js";

export interface AuditLogEventSecurityDecisionVariant {
  data: SecurityDecisionLog;
  type: "security_decision";
}

/** Converts `AuditLogEventSecurityDecisionVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const AuditLogEventSecurityDecisionVariantSerializer = {
  parse(json: any, path = "$"): AuditLogEventSecurityDecisionVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["data", "type"]),
      data: SecurityDecisionLogSerializer.parse(json["data"], decodePath(path, "data")),
      type:
        json["type"] != null
          ? (decodeString(json["type"], path, "type") as "security_decision")
          : "security_decision",
    };
  },

  serialize(value: AuditLogEventSecurityDecisionVariant): any {
    return {
      ...extraProperties(value, ["data", "type"]),
      data: SecurityDecisionLogSerializer.serialize(value.data),
      type: value.type ?? "security_decision",
    };
  },
};

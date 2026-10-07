// this file is @generated
import { extraProperties } from "../json.js";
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
  parse(json: any): AuditLogEventSecurityDecisionVariant {
    return {
      ...extraProperties(json, ["data", "type"]),
      data: SecurityDecisionLogSerializer.parse(json["data"]),
      type: json["type"] ?? "security_decision",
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

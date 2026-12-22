// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type SecurityRuleChangedLog,
  SecurityRuleChangedLogSerializer,
} from "./securityRuleChangedLog.js";
/**
 * A member changed one of the organization's own security rules from the console (the
 * retention of deferred inference, ADR-0100). Written after the change, best-effort like
 * the other rows that follow a write already made. The actor is the request's `oauth_id`.
 */
export interface AuditLogEventSecurityRuleChangedVariant {
  data: SecurityRuleChangedLog;
  type: "security_rule_changed";
}

/** Converts `AuditLogEventSecurityRuleChangedVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const AuditLogEventSecurityRuleChangedVariantSerializer = {
  parse(json: any, path = "$"): AuditLogEventSecurityRuleChangedVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["data", "type"]),
      data: SecurityRuleChangedLogSerializer.parse(
        json["data"],
        decodePath(path, "data")
      ),
      type:
        json["type"] != null
          ? (decodeString(json["type"], path, "type") as "security_rule_changed")
          : "security_rule_changed",
    };
  },

  serialize(value: AuditLogEventSecurityRuleChangedVariant): any {
    return {
      ...extraProperties(value, ["data", "type"]),
      data: SecurityRuleChangedLogSerializer.serialize(value.data),
      type: value.type ?? "security_rule_changed",
    };
  },
};

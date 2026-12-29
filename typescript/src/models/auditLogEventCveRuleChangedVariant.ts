// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type CveRuleChangedLog,
  CveRuleChangedLogSerializer,
} from "./cveRuleChangedLog.js";
/**
 * A member created, updated or deleted one of the organization's own CVE policy rules. The actor is the request's `oauth_id`. A platform administrator's change,
 * to an organization's rule included, is a `PlatformAdminAction`.
 */
export interface AuditLogEventCveRuleChangedVariant {
  data: CveRuleChangedLog;
  type: "cve_rule_changed";
}

/** Converts `AuditLogEventCveRuleChangedVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const AuditLogEventCveRuleChangedVariantSerializer = {
  parse(json: any, path = "$"): AuditLogEventCveRuleChangedVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["data", "type"]),
      data: CveRuleChangedLogSerializer.parse(json["data"], decodePath(path, "data")),
      type:
        json["type"] != null
          ? (decodeString(json["type"], path, "type") as "cve_rule_changed")
          : "cve_rule_changed",
    };
  },

  serialize(value: AuditLogEventCveRuleChangedVariant): any {
    return {
      ...extraProperties(value, ["data", "type"]),
      data: CveRuleChangedLogSerializer.serialize(value.data),
      type: value.type ?? "cve_rule_changed",
    };
  },
};

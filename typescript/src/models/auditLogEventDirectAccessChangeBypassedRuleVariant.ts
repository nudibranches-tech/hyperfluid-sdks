// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type DirectAccessChangeBypassedRuleLog,
  DirectAccessChangeBypassedRuleLogSerializer,
} from "./directAccessChangeBypassedRuleLog.js";
/** Access was granted directly, without a request, where the organization's rule requires two approvers. */
export interface AuditLogEventDirectAccessChangeBypassedRuleVariant {
  data: DirectAccessChangeBypassedRuleLog;
  type: "direct_access_change_bypassed_rule";
}

/** Converts `AuditLogEventDirectAccessChangeBypassedRuleVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const AuditLogEventDirectAccessChangeBypassedRuleVariantSerializer = {
  parse(json: any, path = "$"): AuditLogEventDirectAccessChangeBypassedRuleVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["data", "type"]),
      data: DirectAccessChangeBypassedRuleLogSerializer.parse(
        json["data"],
        decodePath(path, "data")
      ),
      type:
        json["type"] != null
          ? (decodeString(
              json["type"],
              path,
              "type"
            ) as "direct_access_change_bypassed_rule")
          : "direct_access_change_bypassed_rule",
    };
  },

  serialize(value: AuditLogEventDirectAccessChangeBypassedRuleVariant): any {
    return {
      ...extraProperties(value, ["data", "type"]),
      data: DirectAccessChangeBypassedRuleLogSerializer.serialize(value.data),
      type: value.type ?? "direct_access_change_bypassed_rule",
    };
  },
};

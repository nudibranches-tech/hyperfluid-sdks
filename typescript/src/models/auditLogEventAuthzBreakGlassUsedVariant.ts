// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type AuthzBreakGlassUsedLog,
  AuthzBreakGlassUsedLogSerializer,
} from "./authzBreakGlassUsedLog.js";
/**
 * A request was allowed via the platform break-glass bypass. Audited
 * unconditionally: this is the one path that overrides deny and guardrails.
 */
export interface AuditLogEventAuthzBreakGlassUsedVariant {
  data: AuthzBreakGlassUsedLog;
  type: "authz_break_glass_used";
}

/** Converts `AuditLogEventAuthzBreakGlassUsedVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const AuditLogEventAuthzBreakGlassUsedVariantSerializer = {
  parse(json: any, path = "$"): AuditLogEventAuthzBreakGlassUsedVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["data", "type"]),
      data: AuthzBreakGlassUsedLogSerializer.parse(
        json["data"],
        decodePath(path, "data")
      ),
      type:
        json["type"] != null
          ? (decodeString(json["type"], path, "type") as "authz_break_glass_used")
          : "authz_break_glass_used",
    };
  },

  serialize(value: AuditLogEventAuthzBreakGlassUsedVariant): any {
    return {
      ...extraProperties(value, ["data", "type"]),
      data: AuthzBreakGlassUsedLogSerializer.serialize(value.data),
      type: value.type ?? "authz_break_glass_used",
    };
  },
};

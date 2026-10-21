// this file is @generated
import { extraProperties } from "../json.js";
import { decodeMap, decodeObject, decodeString } from "../decode.js";
/**
 * Audit payload for a cockpit mutation. `actor` is the platform admin's
 * email (fallback: Keycloak sub); `action` is a stable machine key
 * (`quota_profile_assigned`, `custom_limits_updated`, `feature_override_set`,
 * `feature_override_cleared`); `details` carries the action-specific payload
 * as string key/values (new plan slug, the limits written, the flag…) —
 * stringly-typed so the event enum keeps its `Eq` derive.
 */
export interface PlatformAdminActionLog {
  action: string;
  actor: string;
  details: { [key: string]: unknown };
}

/** Converts `PlatformAdminActionLog` values from (`parse`) and to (`serialize`) their JSON form. */
export const PlatformAdminActionLogSerializer = {
  parse(json: any, path = "$"): PlatformAdminActionLog {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["action", "actor", "details"]),
      action: decodeString(json["action"], path, "action"),
      actor: decodeString(json["actor"], path, "actor"),
      details: decodeMap(json["details"], path, "details", (entry: any) => entry),
    };
  },

  serialize(value: PlatformAdminActionLog): any {
    return {
      ...extraProperties(value, ["action", "actor", "details"]),
      action: value.action,
      actor: value.actor,
      details: value.details,
    };
  },
};

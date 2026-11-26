// this file is @generated
import { extraProperties } from "../json.js";
import { decodeMap, decodeObject, decodeString } from "../decode.js";
/**
 * Audit payload for a cockpit mutation. `actor` is the platform admin's
 * validated token subject (`sub`); the email, when the token carries one, is
 * beside it in `actor_email`. Rows written before `actor_email` existed hold
 * the email (or the subject) in `actor` and no `actor_email`, and so do the rows of the
 * internal CVE policy routes until #5896; `action` is a stable machine key
 * (`quota_profile_assigned`, `custom_limits_updated`, `feature_override_set`,
 * `feature_override_cleared`); `details` carries the action-specific payload
 * as string key/values (new plan slug, the limits written, the flag…) —
 * stringly-typed so the event enum keeps its `Eq` derive.
 */
export interface PlatformAdminActionLog {
  action: string;
  actor: string;
  /**
   * The platform admin's email when the token carries one: informational,
   * the IdP lets the user change it.
   */
  actorEmail?: string | null | undefined;
  details: { [key: string]: unknown };
}

/** Converts `PlatformAdminActionLog` values from (`parse`) and to (`serialize`) their JSON form. */
export const PlatformAdminActionLogSerializer = {
  parse(json: any, path = "$"): PlatformAdminActionLog {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["action", "actor", "actor_email", "details"]),
      action: decodeString(json["action"], path, "action"),
      actor: decodeString(json["actor"], path, "actor"),
      actorEmail:
        json["actor_email"] != null
          ? decodeString(json["actor_email"], path, "actor_email")
          : json["actor_email"],
      details: decodeMap(json["details"], path, "details", (entry: any) => entry),
    };
  },

  serialize(value: PlatformAdminActionLog): any {
    return {
      ...extraProperties(value, ["action", "actor", "actorEmail", "details"]),
      action: value.action,
      actor: value.actor,
      actor_email: value.actorEmail,
      details: value.details,
    };
  },
};

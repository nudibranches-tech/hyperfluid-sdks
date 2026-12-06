// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/**
 * A member acknowledged a change of access made outside a request (ADR-0077
 * cycle 2, B15). The note the member wrote is untrusted text and stays in the
 * change's record, never here.
 */
export interface DirectAccessChangeAcknowledgedLog {
  /** `users.id` of the member who acknowledged. */
  acknowledgedBy: string;
  /**
   * `user:<id>` or `service_account:<id>` of whoever made the change; absent
   * for a change of the platform.
   */
  actor?: string | null | undefined;
  /** What changed, as `direct_access_changed` names it. */
  change: string;
  /**
   * The `direct_access_events` row that was acknowledged; the same id the
   * `direct_access_changed` event of that change carries.
   */
  changeId: string;
  organizationId: string;
}

/** Converts `DirectAccessChangeAcknowledgedLog` values from (`parse`) and to (`serialize`) their JSON form. */
export const DirectAccessChangeAcknowledgedLogSerializer = {
  parse(json: any, path = "$"): DirectAccessChangeAcknowledgedLog {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "acknowledged_by",
        "actor",
        "change",
        "change_id",
        "organization_id",
      ]),
      acknowledgedBy: decodeString(json["acknowledged_by"], path, "acknowledged_by"),
      actor:
        json["actor"] != null
          ? decodeString(json["actor"], path, "actor")
          : json["actor"],
      change: decodeString(json["change"], path, "change"),
      changeId: decodeString(json["change_id"], path, "change_id"),
      organizationId: decodeString(json["organization_id"], path, "organization_id"),
    };
  },

  serialize(value: DirectAccessChangeAcknowledgedLog): any {
    return {
      ...extraProperties(value, [
        "acknowledgedBy",
        "actor",
        "change",
        "changeId",
        "organizationId",
      ]),
      acknowledged_by: value.acknowledgedBy,
      actor: value.actor,
      change: value.change,
      change_id: value.changeId,
      organization_id: value.organizationId,
    };
  },
};

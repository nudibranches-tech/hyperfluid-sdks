// this file is @generated
import { extraProperties } from "../json.js";
import { decodeDateTime, decodeInteger, decodeObject, decodeString } from "../decode.js";
/**
 * A platform admin approved an escalated request. The platform realm has no
 * `users` row, so the decision is named by its `platform:` subject.
 */
export interface AccessRequestPlatformApprovedLog {
  /** The value approved when it is lower than the one asked (a quota). */
  approvedValue?: number | null | undefined;
  /** `platform:`. */
  decidedBy: string;
  organizationId: string;
  requestId: string;
  /** The end of a time-limited raise: the quota returns to what it was then. */
  until?: Date | null | undefined;
}

/** Converts `AccessRequestPlatformApprovedLog` values from (`parse`) and to (`serialize`) their JSON form. */
export const AccessRequestPlatformApprovedLogSerializer = {
  parse(json: any, path = "$"): AccessRequestPlatformApprovedLog {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "approved_value",
        "decided_by",
        "organization_id",
        "request_id",
        "until",
      ]),
      approvedValue:
        json["approved_value"] != null
          ? decodeInteger(json["approved_value"], path, "approved_value")
          : json["approved_value"],
      decidedBy: decodeString(json["decided_by"], path, "decided_by"),
      organizationId: decodeString(json["organization_id"], path, "organization_id"),
      requestId: decodeString(json["request_id"], path, "request_id"),
      until:
        json["until"] != null
          ? decodeDateTime(json["until"], path, "until")
          : json["until"],
    };
  },

  serialize(value: AccessRequestPlatformApprovedLog): any {
    return {
      ...extraProperties(value, [
        "approvedValue",
        "decidedBy",
        "organizationId",
        "requestId",
        "until",
      ]),
      approved_value: value.approvedValue,
      decided_by: value.decidedBy,
      organization_id: value.organizationId,
      request_id: value.requestId,
      until: value.until,
    };
  },
};

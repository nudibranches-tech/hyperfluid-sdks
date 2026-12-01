// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeDateTime, decodeObject, decodeString } from "../decode.js";
/** An approved request was applied. */
export interface AccessRequestAppliedLog {
  /** An equal permanent allow was already in place, so nothing was written. */
  alreadyHeld: boolean;
  /** When a temporary grant ends; absent for a permanent one. */
  grantExpiresAt?: Date | null | undefined;
  /** The `grants` row written; absent when `already_held`. */
  grantId?: string | null | undefined;
  organizationId: string;
  requestId: string;
}

/** Converts `AccessRequestAppliedLog` values from (`parse`) and to (`serialize`) their JSON form. */
export const AccessRequestAppliedLogSerializer = {
  parse(json: any, path = "$"): AccessRequestAppliedLog {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "already_held",
        "grant_expires_at",
        "grant_id",
        "organization_id",
        "request_id",
      ]),
      alreadyHeld: decodeBoolean(json["already_held"], path, "already_held"),
      grantExpiresAt:
        json["grant_expires_at"] != null
          ? decodeDateTime(json["grant_expires_at"], path, "grant_expires_at")
          : json["grant_expires_at"],
      grantId:
        json["grant_id"] != null
          ? decodeString(json["grant_id"], path, "grant_id")
          : json["grant_id"],
      organizationId: decodeString(json["organization_id"], path, "organization_id"),
      requestId: decodeString(json["request_id"], path, "request_id"),
    };
  },

  serialize(value: AccessRequestAppliedLog): any {
    return {
      ...extraProperties(value, [
        "alreadyHeld",
        "grantExpiresAt",
        "grantId",
        "organizationId",
        "requestId",
      ]),
      already_held: value.alreadyHeld,
      grant_expires_at: value.grantExpiresAt,
      grant_id: value.grantId,
      organization_id: value.organizationId,
      request_id: value.requestId,
    };
  },
};

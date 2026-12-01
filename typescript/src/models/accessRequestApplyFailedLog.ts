// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject, decodeString } from "../decode.js";
/** Applying an approved request failed. */
export interface AccessRequestApplyFailedLog {
  attempts: number;
  error: string;
  organizationId: string;
  requestId: string;
}

/** Converts `AccessRequestApplyFailedLog` values from (`parse`) and to (`serialize`) their JSON form. */
export const AccessRequestApplyFailedLogSerializer = {
  parse(json: any, path = "$"): AccessRequestApplyFailedLog {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["attempts", "error", "organization_id", "request_id"]),
      attempts: decodeInteger(json["attempts"], path, "attempts"),
      error: decodeString(json["error"], path, "error"),
      organizationId: decodeString(json["organization_id"], path, "organization_id"),
      requestId: decodeString(json["request_id"], path, "request_id"),
    };
  },

  serialize(value: AccessRequestApplyFailedLog): any {
    return {
      ...extraProperties(value, ["attempts", "error", "organizationId", "requestId"]),
      attempts: value.attempts,
      error: value.error,
      organization_id: value.organizationId,
      request_id: value.requestId,
    };
  },
};

// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/** An open request passed its deadline without a decision. */
export interface AccessRequestExpiredLog {
  organizationId: string;
  requestId: string;
}

/** Converts `AccessRequestExpiredLog` values from (`parse`) and to (`serialize`) their JSON form. */
export const AccessRequestExpiredLogSerializer = {
  parse(json: any, path = "$"): AccessRequestExpiredLog {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["organization_id", "request_id"]),
      organizationId: decodeString(json["organization_id"], path, "organization_id"),
      requestId: decodeString(json["request_id"], path, "request_id"),
    };
  },

  serialize(value: AccessRequestExpiredLog): any {
    return {
      ...extraProperties(value, ["organizationId", "requestId"]),
      organization_id: value.organizationId,
      request_id: value.requestId,
    };
  },
};

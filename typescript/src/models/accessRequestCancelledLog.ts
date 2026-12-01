// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/** The requester withdrew an open request. */
export interface AccessRequestCancelledLog {
  organizationId: string;
  requestId: string;
  requesterId: string;
}

/** Converts `AccessRequestCancelledLog` values from (`parse`) and to (`serialize`) their JSON form. */
export const AccessRequestCancelledLogSerializer = {
  parse(json: any, path = "$"): AccessRequestCancelledLog {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["organization_id", "request_id", "requester_id"]),
      organizationId: decodeString(json["organization_id"], path, "organization_id"),
      requestId: decodeString(json["request_id"], path, "request_id"),
      requesterId: decodeString(json["requester_id"], path, "requester_id"),
    };
  },

  serialize(value: AccessRequestCancelledLog): any {
    return {
      ...extraProperties(value, ["organizationId", "requestId", "requesterId"]),
      organization_id: value.organizationId,
      request_id: value.requestId,
      requester_id: value.requesterId,
    };
  },
};

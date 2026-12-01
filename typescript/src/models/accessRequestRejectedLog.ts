// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/** A request was rejected. */
export interface AccessRequestRejectedLog {
  /** `user:<users.id>`, `system` or `platform:`. */
  decidedBy: string;
  organizationId: string;
  requestId: string;
}

/** Converts `AccessRequestRejectedLog` values from (`parse`) and to (`serialize`) their JSON form. */
export const AccessRequestRejectedLogSerializer = {
  parse(json: any, path = "$"): AccessRequestRejectedLog {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["decided_by", "organization_id", "request_id"]),
      decidedBy: decodeString(json["decided_by"], path, "decided_by"),
      organizationId: decodeString(json["organization_id"], path, "organization_id"),
      requestId: decodeString(json["request_id"], path, "request_id"),
    };
  },

  serialize(value: AccessRequestRejectedLog): any {
    return {
      ...extraProperties(value, ["decidedBy", "organizationId", "requestId"]),
      decided_by: value.decidedBy,
      organization_id: value.organizationId,
      request_id: value.requestId,
    };
  },
};

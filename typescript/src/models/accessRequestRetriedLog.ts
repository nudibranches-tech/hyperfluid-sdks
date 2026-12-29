// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/**
 * An approver put a request that failed to apply back in the queue of the
 * apply job. The apply that follows is audited on its own.
 */
export interface AccessRequestRetriedLog {
  organizationId: string;
  requestId: string;
  /**
   * Id of the approver who retried it: a user id, or a platform administrator's identity
   * subject. Nil only when that subject is not a UUID.
   */
  retriedBy: string;
}

/** Converts `AccessRequestRetriedLog` values from (`parse`) and to (`serialize`) their JSON form. */
export const AccessRequestRetriedLogSerializer = {
  parse(json: any, path = "$"): AccessRequestRetriedLog {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["organization_id", "request_id", "retried_by"]),
      organizationId: decodeString(json["organization_id"], path, "organization_id"),
      requestId: decodeString(json["request_id"], path, "request_id"),
      retriedBy: decodeString(json["retried_by"], path, "retried_by"),
    };
  },

  serialize(value: AccessRequestRetriedLog): any {
    return {
      ...extraProperties(value, ["organizationId", "requestId", "retriedBy"]),
      organization_id: value.organizationId,
      request_id: value.requestId,
      retried_by: value.retriedBy,
    };
  },
};

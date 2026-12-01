// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/**
 * A platform admin approved an escalated request. The platform realm has no
 * `users` row, so the decision is named by its `platform:` subject.
 */
export interface AccessRequestPlatformApprovedLog {
  /** `platform:`. */
  decidedBy: string;
  organizationId: string;
  requestId: string;
}

/** Converts `AccessRequestPlatformApprovedLog` values from (`parse`) and to (`serialize`) their JSON form. */
export const AccessRequestPlatformApprovedLogSerializer = {
  parse(json: any, path = "$"): AccessRequestPlatformApprovedLog {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["decided_by", "organization_id", "request_id"]),
      decidedBy: decodeString(json["decided_by"], path, "decided_by"),
      organizationId: decodeString(json["organization_id"], path, "organization_id"),
      requestId: decodeString(json["request_id"], path, "request_id"),
    };
  },

  serialize(value: AccessRequestPlatformApprovedLog): any {
    return {
      ...extraProperties(value, ["decidedBy", "organizationId", "requestId"]),
      decided_by: value.decidedBy,
      organization_id: value.organizationId,
      request_id: value.requestId,
    };
  },
};

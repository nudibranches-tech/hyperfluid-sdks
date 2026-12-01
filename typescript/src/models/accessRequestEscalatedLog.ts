// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject, decodeString } from "../decode.js";
/**
 * An access request that a platform decision is needed for (a product, a
 * quota, a key limit above the platform ceiling) collected the organization's
 * endorsements and went to the platform team.
 */
export interface AccessRequestEscalatedLog {
  /** Organization endorsements recorded when it escalated. */
  endorsements: number;
  organizationId: string;
  requestId: string;
  /** Endorsements the rule asked for. */
  requiredApprovals: number;
}

/** Converts `AccessRequestEscalatedLog` values from (`parse`) and to (`serialize`) their JSON form. */
export const AccessRequestEscalatedLogSerializer = {
  parse(json: any, path = "$"): AccessRequestEscalatedLog {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "endorsements",
        "organization_id",
        "request_id",
        "required_approvals",
      ]),
      endorsements: decodeInteger(json["endorsements"], path, "endorsements"),
      organizationId: decodeString(json["organization_id"], path, "organization_id"),
      requestId: decodeString(json["request_id"], path, "request_id"),
      requiredApprovals: decodeInteger(
        json["required_approvals"],
        path,
        "required_approvals"
      ),
    };
  },

  serialize(value: AccessRequestEscalatedLog): any {
    return {
      ...extraProperties(value, [
        "endorsements",
        "organizationId",
        "requestId",
        "requiredApprovals",
      ]),
      endorsements: value.endorsements,
      organization_id: value.organizationId,
      request_id: value.requestId,
      required_approvals: value.requiredApprovals,
    };
  },
};

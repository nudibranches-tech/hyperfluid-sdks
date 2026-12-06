// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/**
 * A recorded approval failed the eligibility re-check (the approver lost the
 * access they were approving with, or left the organization), so it stopped
 * counting, moved to the record of invalidated approvals, and the request went
 * back to `pending`.
 */
export interface AccessRequestApprovalInvalidatedLog {
  approverId: string;
  organizationId: string;
  requestId: string;
  /** `at_decision` or `at_apply`: which re-check caught it. */
  stage: string;
}

/** Converts `AccessRequestApprovalInvalidatedLog` values from (`parse`) and to (`serialize`) their JSON form. */
export const AccessRequestApprovalInvalidatedLogSerializer = {
  parse(json: any, path = "$"): AccessRequestApprovalInvalidatedLog {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["approver_id", "organization_id", "request_id", "stage"]),
      approverId: decodeString(json["approver_id"], path, "approver_id"),
      organizationId: decodeString(json["organization_id"], path, "organization_id"),
      requestId: decodeString(json["request_id"], path, "request_id"),
      stage: decodeString(json["stage"], path, "stage"),
    };
  },

  serialize(value: AccessRequestApprovalInvalidatedLog): any {
    return {
      ...extraProperties(value, ["approverId", "organizationId", "requestId", "stage"]),
      approver_id: value.approverId,
      organization_id: value.organizationId,
      request_id: value.requestId,
      stage: value.stage,
    };
  },
};

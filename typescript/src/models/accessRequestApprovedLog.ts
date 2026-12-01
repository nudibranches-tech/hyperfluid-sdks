// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject, decodeString } from "../decode.js";
/** One approver approved a request. `approvals` of `required_approvals` are in. */
export interface AccessRequestApprovedLog {
  approvals: number;
  /** `users.id` of the approver. */
  approverId: string;
  organizationId: string;
  requestId: string;
  requiredApprovals: number;
}

/** Converts `AccessRequestApprovedLog` values from (`parse`) and to (`serialize`) their JSON form. */
export const AccessRequestApprovedLogSerializer = {
  parse(json: any, path = "$"): AccessRequestApprovedLog {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "approvals",
        "approver_id",
        "organization_id",
        "request_id",
        "required_approvals",
      ]),
      approvals: decodeInteger(json["approvals"], path, "approvals"),
      approverId: decodeString(json["approver_id"], path, "approver_id"),
      organizationId: decodeString(json["organization_id"], path, "organization_id"),
      requestId: decodeString(json["request_id"], path, "request_id"),
      requiredApprovals: decodeInteger(
        json["required_approvals"],
        path,
        "required_approvals"
      ),
    };
  },

  serialize(value: AccessRequestApprovedLog): any {
    return {
      ...extraProperties(value, [
        "approvals",
        "approverId",
        "organizationId",
        "requestId",
        "requiredApprovals",
      ]),
      approvals: value.approvals,
      approver_id: value.approverId,
      organization_id: value.organizationId,
      request_id: value.requestId,
      required_approvals: value.requiredApprovals,
    };
  },
};

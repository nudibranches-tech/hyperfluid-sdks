// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type ApprovalRuleChangeRequest,
  ApprovalRuleChangeRequestSerializer,
} from "./approvalRuleChangeRequest.js";

export interface RequestPayloadApprovalRuleChangeVariant {
  kind: "approval_rule_change";
  payload: ApprovalRuleChangeRequest;
}

/** Converts `RequestPayloadApprovalRuleChangeVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const RequestPayloadApprovalRuleChangeVariantSerializer = {
  parse(json: any, path = "$"): RequestPayloadApprovalRuleChangeVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["kind", "payload"]),
      kind:
        json["kind"] != null
          ? (decodeString(json["kind"], path, "kind") as "approval_rule_change")
          : "approval_rule_change",
      payload: ApprovalRuleChangeRequestSerializer.parse(
        json["payload"],
        decodePath(path, "payload")
      ),
    };
  },

  serialize(value: RequestPayloadApprovalRuleChangeVariant): any {
    return {
      ...extraProperties(value, ["kind", "payload"]),
      kind: value.kind ?? "approval_rule_change",
      payload: ApprovalRuleChangeRequestSerializer.serialize(value.payload),
    };
  },
};

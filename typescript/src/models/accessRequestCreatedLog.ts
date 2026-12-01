// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject, decodeString } from "../decode.js";
/** A member opened a request. */
export interface AccessRequestCreatedLog {
  /** `permission`, `approval_rule_change`, ... */
  kind: string;
  organizationId: string;
  requestId: string;
  /** `users.id` of the requester. */
  requesterId: string;
  requiredApprovals: number;
  /** The approval rule the request resolved at creation. */
  ruleKey: string;
  /** A one-line description of what is asked, built from the payload. */
  summary: string;
}

/** Converts `AccessRequestCreatedLog` values from (`parse`) and to (`serialize`) their JSON form. */
export const AccessRequestCreatedLogSerializer = {
  parse(json: any, path = "$"): AccessRequestCreatedLog {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "kind",
        "organization_id",
        "request_id",
        "requester_id",
        "required_approvals",
        "rule_key",
        "summary",
      ]),
      kind: decodeString(json["kind"], path, "kind"),
      organizationId: decodeString(json["organization_id"], path, "organization_id"),
      requestId: decodeString(json["request_id"], path, "request_id"),
      requesterId: decodeString(json["requester_id"], path, "requester_id"),
      requiredApprovals: decodeInteger(
        json["required_approvals"],
        path,
        "required_approvals"
      ),
      ruleKey: decodeString(json["rule_key"], path, "rule_key"),
      summary: decodeString(json["summary"], path, "summary"),
    };
  },

  serialize(value: AccessRequestCreatedLog): any {
    return {
      ...extraProperties(value, [
        "kind",
        "organizationId",
        "requestId",
        "requesterId",
        "requiredApprovals",
        "ruleKey",
        "summary",
      ]),
      kind: value.kind,
      organization_id: value.organizationId,
      request_id: value.requestId,
      requester_id: value.requesterId,
      required_approvals: value.requiredApprovals,
      rule_key: value.ruleKey,
      summary: value.summary,
    };
  },
};

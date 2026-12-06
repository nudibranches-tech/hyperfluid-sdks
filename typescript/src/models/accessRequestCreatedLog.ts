// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject, decodeString } from "../decode.js";
/** A member opened a request. */
export interface AccessRequestCreatedLog {
  /**
   * How it reached the API: `console`, `cli` or `link`. Absent on an event
   * written before the channel was recorded.
   */
  channel?: string | null | undefined;
  /** `permission`, `approval_rule_change`, ... */
  kind: string;
  organizationId: string;
  /** The request this one extends (a renewal); absent for a first ask. */
  parentRequestId?: string | null | undefined;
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
        "channel",
        "kind",
        "organization_id",
        "parent_request_id",
        "request_id",
        "requester_id",
        "required_approvals",
        "rule_key",
        "summary",
      ]),
      channel:
        json["channel"] != null
          ? decodeString(json["channel"], path, "channel")
          : json["channel"],
      kind: decodeString(json["kind"], path, "kind"),
      organizationId: decodeString(json["organization_id"], path, "organization_id"),
      parentRequestId:
        json["parent_request_id"] != null
          ? decodeString(json["parent_request_id"], path, "parent_request_id")
          : json["parent_request_id"],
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
        "channel",
        "kind",
        "organizationId",
        "parentRequestId",
        "requestId",
        "requesterId",
        "requiredApprovals",
        "ruleKey",
        "summary",
      ]),
      channel: value.channel,
      kind: value.kind,
      organization_id: value.organizationId,
      parent_request_id: value.parentRequestId,
      request_id: value.requestId,
      requester_id: value.requesterId,
      required_approvals: value.requiredApprovals,
      rule_key: value.ruleKey,
      summary: value.summary,
    };
  },
};

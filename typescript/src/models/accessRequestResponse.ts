// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeDateTime,
  decodeInteger,
  decodeList,
  decodeMap,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import { type ApprovalRuleKey, ApprovalRuleKeySerializer } from "./approvalRuleKey.js";
import { type ApprovalView, ApprovalViewSerializer } from "./approvalView.js";
import { type PersonView, PersonViewSerializer } from "./personView.js";
import { type RequestClosure, RequestClosureSerializer } from "./requestClosure.js";
import { type RequestKind, RequestKindSerializer } from "./requestKind.js";
import { type RequestPayload, RequestPayloadSerializer } from "./requestPayload.js";
import { type RequestState, RequestStateSerializer } from "./requestState.js";

export interface AccessRequestResponse {
  approvals: ApprovalView[];
  /** The caller opened it and it still awaits a decision. */
  canCancel: boolean;
  /** The caller may approve, reject or retry it. */
  canDecide: boolean;
  closure?: (RequestClosure | (string & {})) | null | undefined;
  createdAt: Date;
  decidedAt?: Date | null | undefined;
  /** The platform team made the decision (approved or rejected it). */
  decidedByPlatform: boolean;
  /**
   * The organization's endorsements are in and the platform team decides
   * (or decided) next; absent for a request that never went there.
   */
  escalatedAt?: Date | null | undefined;
  /** When an open request expires (14 days after it was opened). */
  expiresAt: Date;
  /** An equal request was already open: this is that one. */
  folded: boolean;
  id: string;
  justification: string;
  kind: RequestKind | (string & {});
  lastError?: string | null | undefined;
  /**
   * The platform team decides it after the organization's endorsements: a
   * product or a quota always, an API key limit when it asks for more than
   * the platform's own ceiling.
   */
  needsPlatform: boolean;
  organizationId: string;
  payload: RequestPayload;
  rejectionReason?: string | null | undefined;
  requester: PersonView;
  /**
   * Distinct approvers the request needs (the count taken at creation; a
   * decision uses the stricter of it and the rule today).
   */
  requiredApprovals: number;
  /** What applying it produced, e.g. `{"grant_id": ...}` or `{"already_held": true}`. */
  result?: { [key: string]: unknown } | null | undefined;
  ruleKey: ApprovalRuleKey | (string & {});
  state: RequestState | (string & {});
  updatedAt: Date;
}

/** Converts `AccessRequestResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const AccessRequestResponseSerializer = {
  parse(json: any, path = "$"): AccessRequestResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "approvals",
        "can_cancel",
        "can_decide",
        "closure",
        "created_at",
        "decided_at",
        "decided_by_platform",
        "escalated_at",
        "expires_at",
        "folded",
        "id",
        "justification",
        "kind",
        "last_error",
        "needs_platform",
        "organization_id",
        "payload",
        "rejection_reason",
        "requester",
        "required_approvals",
        "result",
        "rule_key",
        "state",
        "updated_at",
      ]),
      approvals: decodeList(
        json["approvals"],
        path,
        "approvals",
        (item: any, p: string, i: number) =>
          ApprovalViewSerializer.parse(item, decodePath(p, i))
      ),
      canCancel: decodeBoolean(json["can_cancel"], path, "can_cancel"),
      canDecide: decodeBoolean(json["can_decide"], path, "can_decide"),
      closure:
        json["closure"] != null
          ? RequestClosureSerializer.parse(json["closure"], decodePath(path, "closure"))
          : json["closure"],
      createdAt: decodeDateTime(json["created_at"], path, "created_at"),
      decidedAt:
        json["decided_at"] != null
          ? decodeDateTime(json["decided_at"], path, "decided_at")
          : json["decided_at"],
      decidedByPlatform: decodeBoolean(
        json["decided_by_platform"],
        path,
        "decided_by_platform"
      ),
      escalatedAt:
        json["escalated_at"] != null
          ? decodeDateTime(json["escalated_at"], path, "escalated_at")
          : json["escalated_at"],
      expiresAt: decodeDateTime(json["expires_at"], path, "expires_at"),
      folded: decodeBoolean(json["folded"], path, "folded"),
      id: decodeString(json["id"], path, "id"),
      justification: decodeString(json["justification"], path, "justification"),
      kind: RequestKindSerializer.parse(json["kind"], decodePath(path, "kind")),
      lastError:
        json["last_error"] != null
          ? decodeString(json["last_error"], path, "last_error")
          : json["last_error"],
      needsPlatform: decodeBoolean(json["needs_platform"], path, "needs_platform"),
      organizationId: decodeString(json["organization_id"], path, "organization_id"),
      payload: RequestPayloadSerializer.parse(
        json["payload"],
        decodePath(path, "payload")
      ),
      rejectionReason:
        json["rejection_reason"] != null
          ? decodeString(json["rejection_reason"], path, "rejection_reason")
          : json["rejection_reason"],
      requester: PersonViewSerializer.parse(
        json["requester"],
        decodePath(path, "requester")
      ),
      requiredApprovals: decodeInteger(
        json["required_approvals"],
        path,
        "required_approvals"
      ),
      result:
        json["result"] != null
          ? decodeMap(json["result"], path, "result", (entry: any) => entry)
          : json["result"],
      ruleKey: ApprovalRuleKeySerializer.parse(
        json["rule_key"],
        decodePath(path, "rule_key")
      ),
      state: RequestStateSerializer.parse(json["state"], decodePath(path, "state")),
      updatedAt: decodeDateTime(json["updated_at"], path, "updated_at"),
    };
  },

  serialize(value: AccessRequestResponse): any {
    return {
      ...extraProperties(value, [
        "approvals",
        "canCancel",
        "canDecide",
        "closure",
        "createdAt",
        "decidedAt",
        "decidedByPlatform",
        "escalatedAt",
        "expiresAt",
        "folded",
        "id",
        "justification",
        "kind",
        "lastError",
        "needsPlatform",
        "organizationId",
        "payload",
        "rejectionReason",
        "requester",
        "requiredApprovals",
        "result",
        "ruleKey",
        "state",
        "updatedAt",
      ]),
      approvals: value.approvals.map((item: any) =>
        ApprovalViewSerializer.serialize(item)
      ),
      can_cancel: value.canCancel,
      can_decide: value.canDecide,
      closure:
        value.closure != null
          ? RequestClosureSerializer.serialize(value.closure)
          : value.closure,
      created_at: value.createdAt,
      decided_at: value.decidedAt,
      decided_by_platform: value.decidedByPlatform,
      escalated_at: value.escalatedAt,
      expires_at: value.expiresAt,
      folded: value.folded,
      id: value.id,
      justification: value.justification,
      kind: RequestKindSerializer.serialize(value.kind),
      last_error: value.lastError,
      needs_platform: value.needsPlatform,
      organization_id: value.organizationId,
      payload: RequestPayloadSerializer.serialize(value.payload),
      rejection_reason: value.rejectionReason,
      requester: PersonViewSerializer.serialize(value.requester),
      required_approvals: value.requiredApprovals,
      result: value.result,
      rule_key: ApprovalRuleKeySerializer.serialize(value.ruleKey),
      state: RequestStateSerializer.serialize(value.state),
      updated_at: value.updatedAt,
    };
  },
};

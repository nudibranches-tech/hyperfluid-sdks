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
import { type AppliedEffect, AppliedEffectSerializer } from "./appliedEffect.js";
import { type ApprovalRuleKey, ApprovalRuleKeySerializer } from "./approvalRuleKey.js";
import { type ApprovalView, ApprovalViewSerializer } from "./approvalView.js";
import {
  type InvalidatedApprovalView,
  InvalidatedApprovalViewSerializer,
} from "./invalidatedApprovalView.js";
import {
  type PermissionRequest,
  PermissionRequestSerializer,
} from "./permissionRequest.js";
import { type PersonRef, PersonRefSerializer } from "./personRef.js";
import { type PersonView, PersonViewSerializer } from "./personView.js";
import { type RequestChannel, RequestChannelSerializer } from "./requestChannel.js";
import { type RequestClosure, RequestClosureSerializer } from "./requestClosure.js";
import { type RequestKind, RequestKindSerializer } from "./requestKind.js";
import { type RequestPayload, RequestPayloadSerializer } from "./requestPayload.js";
import { type RequestState, RequestStateSerializer } from "./requestState.js";
import { type UntrustedText, UntrustedTextSerializer } from "./untrustedText.js";

export interface AccessRequestResponse {
  /** When it was applied. */
  appliedAt?: Date | null | undefined;
  appliedEffect?: (AppliedEffect | (string & {})) | null | undefined;
  /**
   * Who approved, with their addresses. Empty when the caller is the
   * requester: they get `approvals_count`, and `approver_names` where the
   * organization lets them see names, never an address.
   */
  approvals: ApprovalView[];
  /** Approvals recorded so far, for every reader. */
  approvalsCount: number;
  /**
   * The approvers who approved, by name and without an address. Only for the
   * requester, only for ordinary access on an environment (or the whole
   * organization) they can read, and only when the organization lets
   * requesters see names.
   */
  approverNames?: PersonRef[] | null | undefined;
  askedPayload?: RequestPayload | null | undefined;
  /** The caller opened it and it still awaits a decision. */
  canCancel: boolean;
  /** The caller may approve, reject or retry it. */
  canDecide: boolean;
  /** The caller may approve it for less than was asked. */
  canNarrow: boolean;
  /**
   * The caller may give back the access this request, or a renewal chained
   * to it, wrote and that nobody extended since (`POST .../relinquish`).
   */
  canRelinquish: boolean;
  /**
   * The caller opened it, it still waits on the organization's approvers,
   * and a reminder is due: a day after it was opened, then a day after each
   * reminder. The daily cap across requests is checked when reminding.
   */
  canRemind: boolean;
  /**
   * The caller opened it, it was applied with an end, and a renewal may be
   * asked: a new request linked to this one (`POST .../renew`). The slot's
   * extension cap is checked when asking.
   */
  canRenew: boolean;
  channel: RequestChannel | (string & {});
  closure?: (RequestClosure | (string & {})) | null | undefined;
  createdAt: Date;
  decidedAt?: Date | null | undefined;
  decidedBy?: PersonRef | null | undefined;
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
  /**
   * When the grant the request wrote or lengthened ends, as stored when it
   * was applied. Absent for a grant with no end, for a request that wrote
   * no grant, and for one applied before the end was recorded.
   */
  grantExpiresAt?: Date | null | undefined;
  id: string;
  /**
   * The approvals that stopped counting (a narrowing, a loss of access, a
   * member who left), by name. Empty for the requester.
   */
  invalidatedApprovals: InvalidatedApprovalView[];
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
  /** The console path it was asked from, harbor-relative. */
  originPath?: string | null | undefined;
  /** The request this one extends (a renewal). */
  parentRequestId?: string | null | undefined;
  payload: RequestPayload;
  /**
   * The organization had fewer than two members who could approve it, so
   * the platform team counts as its second approver: the organization's
   * approvals stop one short of `required_approvals` and the platform team
   * decides next.
   */
  platformSecondApprover: boolean;
  /**
   * The caller reads it as an auditor (`request:audit`), not as a party:
   * every `can_*` is false and nothing in it can be acted on.
   */
  readOnly: boolean;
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
  /** An approval on the request was given by the requester themselves. */
  selfEndorsed: boolean;
  state: RequestState | (string & {});
  suggestion?: PermissionRequest | null | undefined;
  /**
   * The request that replaced this one: it closed `cancelled` when the
   * requester asked again with other terms.
   */
  supersededBy?: string | null | undefined;
  untrustedText: UntrustedText;
  updatedAt: Date;
}

/** Converts `AccessRequestResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const AccessRequestResponseSerializer = {
  parse(json: any, path = "$"): AccessRequestResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "applied_at",
        "applied_effect",
        "approvals",
        "approvals_count",
        "approver_names",
        "asked_payload",
        "can_cancel",
        "can_decide",
        "can_narrow",
        "can_relinquish",
        "can_remind",
        "can_renew",
        "channel",
        "closure",
        "created_at",
        "decided_at",
        "decided_by",
        "decided_by_platform",
        "escalated_at",
        "expires_at",
        "folded",
        "grant_expires_at",
        "id",
        "invalidated_approvals",
        "justification",
        "kind",
        "last_error",
        "needs_platform",
        "organization_id",
        "origin_path",
        "parent_request_id",
        "payload",
        "platform_second_approver",
        "read_only",
        "rejection_reason",
        "requester",
        "required_approvals",
        "result",
        "rule_key",
        "self_endorsed",
        "state",
        "suggestion",
        "superseded_by",
        "untrusted_text",
        "updated_at",
      ]),
      appliedAt:
        json["applied_at"] != null
          ? decodeDateTime(json["applied_at"], path, "applied_at")
          : json["applied_at"],
      appliedEffect:
        json["applied_effect"] != null
          ? AppliedEffectSerializer.parse(
              json["applied_effect"],
              decodePath(path, "applied_effect")
            )
          : json["applied_effect"],
      approvals: decodeList(
        json["approvals"],
        path,
        "approvals",
        (item: any, p: string, i: number) =>
          ApprovalViewSerializer.parse(item, decodePath(p, i))
      ),
      approvalsCount: decodeInteger(json["approvals_count"], path, "approvals_count"),
      approverNames:
        json["approver_names"] != null
          ? decodeList(
              json["approver_names"],
              path,
              "approver_names",
              (item: any, p: string, i: number) =>
                PersonRefSerializer.parse(item, decodePath(p, i))
            )
          : json["approver_names"],
      askedPayload:
        json["asked_payload"] != null
          ? RequestPayloadSerializer.parse(
              json["asked_payload"],
              decodePath(path, "asked_payload")
            )
          : json["asked_payload"],
      canCancel: decodeBoolean(json["can_cancel"], path, "can_cancel"),
      canDecide: decodeBoolean(json["can_decide"], path, "can_decide"),
      canNarrow: decodeBoolean(json["can_narrow"], path, "can_narrow"),
      canRelinquish: decodeBoolean(json["can_relinquish"], path, "can_relinquish"),
      canRemind: decodeBoolean(json["can_remind"], path, "can_remind"),
      canRenew: decodeBoolean(json["can_renew"], path, "can_renew"),
      channel: RequestChannelSerializer.parse(
        json["channel"],
        decodePath(path, "channel")
      ),
      closure:
        json["closure"] != null
          ? RequestClosureSerializer.parse(json["closure"], decodePath(path, "closure"))
          : json["closure"],
      createdAt: decodeDateTime(json["created_at"], path, "created_at"),
      decidedAt:
        json["decided_at"] != null
          ? decodeDateTime(json["decided_at"], path, "decided_at")
          : json["decided_at"],
      decidedBy:
        json["decided_by"] != null
          ? PersonRefSerializer.parse(json["decided_by"], decodePath(path, "decided_by"))
          : json["decided_by"],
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
      grantExpiresAt:
        json["grant_expires_at"] != null
          ? decodeDateTime(json["grant_expires_at"], path, "grant_expires_at")
          : json["grant_expires_at"],
      id: decodeString(json["id"], path, "id"),
      invalidatedApprovals: decodeList(
        json["invalidated_approvals"],
        path,
        "invalidated_approvals",
        (item: any, p: string, i: number) =>
          InvalidatedApprovalViewSerializer.parse(item, decodePath(p, i))
      ),
      justification: decodeString(json["justification"], path, "justification"),
      kind: RequestKindSerializer.parse(json["kind"], decodePath(path, "kind")),
      lastError:
        json["last_error"] != null
          ? decodeString(json["last_error"], path, "last_error")
          : json["last_error"],
      needsPlatform: decodeBoolean(json["needs_platform"], path, "needs_platform"),
      organizationId: decodeString(json["organization_id"], path, "organization_id"),
      originPath:
        json["origin_path"] != null
          ? decodeString(json["origin_path"], path, "origin_path")
          : json["origin_path"],
      parentRequestId:
        json["parent_request_id"] != null
          ? decodeString(json["parent_request_id"], path, "parent_request_id")
          : json["parent_request_id"],
      payload: RequestPayloadSerializer.parse(
        json["payload"],
        decodePath(path, "payload")
      ),
      platformSecondApprover: decodeBoolean(
        json["platform_second_approver"],
        path,
        "platform_second_approver"
      ),
      readOnly: decodeBoolean(json["read_only"], path, "read_only"),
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
      selfEndorsed: decodeBoolean(json["self_endorsed"], path, "self_endorsed"),
      state: RequestStateSerializer.parse(json["state"], decodePath(path, "state")),
      suggestion:
        json["suggestion"] != null
          ? PermissionRequestSerializer.parse(
              json["suggestion"],
              decodePath(path, "suggestion")
            )
          : json["suggestion"],
      supersededBy:
        json["superseded_by"] != null
          ? decodeString(json["superseded_by"], path, "superseded_by")
          : json["superseded_by"],
      untrustedText: UntrustedTextSerializer.parse(
        json["untrusted_text"],
        decodePath(path, "untrusted_text")
      ),
      updatedAt: decodeDateTime(json["updated_at"], path, "updated_at"),
    };
  },

  serialize(value: AccessRequestResponse): any {
    return {
      ...extraProperties(value, [
        "appliedAt",
        "appliedEffect",
        "approvals",
        "approvalsCount",
        "approverNames",
        "askedPayload",
        "canCancel",
        "canDecide",
        "canNarrow",
        "canRelinquish",
        "canRemind",
        "canRenew",
        "channel",
        "closure",
        "createdAt",
        "decidedAt",
        "decidedBy",
        "decidedByPlatform",
        "escalatedAt",
        "expiresAt",
        "folded",
        "grantExpiresAt",
        "id",
        "invalidatedApprovals",
        "justification",
        "kind",
        "lastError",
        "needsPlatform",
        "organizationId",
        "originPath",
        "parentRequestId",
        "payload",
        "platformSecondApprover",
        "readOnly",
        "rejectionReason",
        "requester",
        "requiredApprovals",
        "result",
        "ruleKey",
        "selfEndorsed",
        "state",
        "suggestion",
        "supersededBy",
        "untrustedText",
        "updatedAt",
      ]),
      applied_at: value.appliedAt,
      applied_effect:
        value.appliedEffect != null
          ? AppliedEffectSerializer.serialize(value.appliedEffect)
          : value.appliedEffect,
      approvals: value.approvals.map((item: any) =>
        ApprovalViewSerializer.serialize(item)
      ),
      approvals_count: value.approvalsCount,
      approver_names:
        value.approverNames != null
          ? value.approverNames.map((item: any) => PersonRefSerializer.serialize(item))
          : value.approverNames,
      asked_payload:
        value.askedPayload != null
          ? RequestPayloadSerializer.serialize(value.askedPayload)
          : value.askedPayload,
      can_cancel: value.canCancel,
      can_decide: value.canDecide,
      can_narrow: value.canNarrow,
      can_relinquish: value.canRelinquish,
      can_remind: value.canRemind,
      can_renew: value.canRenew,
      channel: RequestChannelSerializer.serialize(value.channel),
      closure:
        value.closure != null
          ? RequestClosureSerializer.serialize(value.closure)
          : value.closure,
      created_at: value.createdAt,
      decided_at: value.decidedAt,
      decided_by:
        value.decidedBy != null
          ? PersonRefSerializer.serialize(value.decidedBy)
          : value.decidedBy,
      decided_by_platform: value.decidedByPlatform,
      escalated_at: value.escalatedAt,
      expires_at: value.expiresAt,
      folded: value.folded,
      grant_expires_at: value.grantExpiresAt,
      id: value.id,
      invalidated_approvals: value.invalidatedApprovals.map((item: any) =>
        InvalidatedApprovalViewSerializer.serialize(item)
      ),
      justification: value.justification,
      kind: RequestKindSerializer.serialize(value.kind),
      last_error: value.lastError,
      needs_platform: value.needsPlatform,
      organization_id: value.organizationId,
      origin_path: value.originPath,
      parent_request_id: value.parentRequestId,
      payload: RequestPayloadSerializer.serialize(value.payload),
      platform_second_approver: value.platformSecondApprover,
      read_only: value.readOnly,
      rejection_reason: value.rejectionReason,
      requester: PersonViewSerializer.serialize(value.requester),
      required_approvals: value.requiredApprovals,
      result: value.result,
      rule_key: ApprovalRuleKeySerializer.serialize(value.ruleKey),
      self_endorsed: value.selfEndorsed,
      state: RequestStateSerializer.serialize(value.state),
      suggestion:
        value.suggestion != null
          ? PermissionRequestSerializer.serialize(value.suggestion)
          : value.suggestion,
      superseded_by: value.supersededBy,
      untrusted_text: UntrustedTextSerializer.serialize(value.untrustedText),
      updated_at: value.updatedAt,
    };
  },
};

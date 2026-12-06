// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeList, decodeObject, decodeString } from "../decode.js";
/**
 * An approver approved a request for less than was asked (ADR-0077 cycle 2,
 * D-C2-3). The value now applied is the narrower one; the approvals given for
 * the wider ask stopped counting and moved to the record of invalidated
 * approvals, and the narrowing approver's is the first for the narrower value.
 * The approver's comment is free text and is not copied here.
 */
export interface AccessRequestNarrowedLog {
  approvals: number;
  /** What was asked, in one line. */
  askedSummary: string;
  /** Ids of the approvals that stopped counting. */
  clearedApprovalIds: string[];
  /** `users.id` of the approver who narrowed it. */
  narrowedBy: string;
  /** What is applied now, in one line. */
  narrowedSummary: string;
  organizationId: string;
  requestId: string;
  requiredApprovals: number;
}

/** Converts `AccessRequestNarrowedLog` values from (`parse`) and to (`serialize`) their JSON form. */
export const AccessRequestNarrowedLogSerializer = {
  parse(json: any, path = "$"): AccessRequestNarrowedLog {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "approvals",
        "asked_summary",
        "cleared_approval_ids",
        "narrowed_by",
        "narrowed_summary",
        "organization_id",
        "request_id",
        "required_approvals",
      ]),
      approvals: decodeInteger(json["approvals"], path, "approvals"),
      askedSummary: decodeString(json["asked_summary"], path, "asked_summary"),
      clearedApprovalIds: decodeList(
        json["cleared_approval_ids"],
        path,
        "cleared_approval_ids",
        (item: any, p: string, i: number) => decodeString(item, p, i)
      ),
      narrowedBy: decodeString(json["narrowed_by"], path, "narrowed_by"),
      narrowedSummary: decodeString(json["narrowed_summary"], path, "narrowed_summary"),
      organizationId: decodeString(json["organization_id"], path, "organization_id"),
      requestId: decodeString(json["request_id"], path, "request_id"),
      requiredApprovals: decodeInteger(
        json["required_approvals"],
        path,
        "required_approvals"
      ),
    };
  },

  serialize(value: AccessRequestNarrowedLog): any {
    return {
      ...extraProperties(value, [
        "approvals",
        "askedSummary",
        "clearedApprovalIds",
        "narrowedBy",
        "narrowedSummary",
        "organizationId",
        "requestId",
        "requiredApprovals",
      ]),
      approvals: value.approvals,
      asked_summary: value.askedSummary,
      cleared_approval_ids: value.clearedApprovalIds,
      narrowed_by: value.narrowedBy,
      narrowed_summary: value.narrowedSummary,
      organization_id: value.organizationId,
      request_id: value.requestId,
      required_approvals: value.requiredApprovals,
    };
  },
};

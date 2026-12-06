// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject, decodeString } from "../decode.js";
/**
 * The requester replaced an open request with a new one (ADR-0077 cycle 2,
 * B10). The old request is closed `cancelled`; nothing approved on it carries
 * over. Reasons are free text and are not copied here.
 */
export interface AccessRequestReplacedLog {
  /** Approvals the old request had when it was closed. */
  approvalsDiscarded: number;
  /** What the new request asks, in one line. */
  newSummary: string;
  /** What the old request asked, in one line. */
  oldSummary: string;
  organizationId: string;
  /** The request that took its place. */
  replacedBy: string;
  /** The request that was closed. */
  requestId: string;
  requesterId: string;
}

/** Converts `AccessRequestReplacedLog` values from (`parse`) and to (`serialize`) their JSON form. */
export const AccessRequestReplacedLogSerializer = {
  parse(json: any, path = "$"): AccessRequestReplacedLog {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "approvals_discarded",
        "new_summary",
        "old_summary",
        "organization_id",
        "replaced_by",
        "request_id",
        "requester_id",
      ]),
      approvalsDiscarded: decodeInteger(
        json["approvals_discarded"],
        path,
        "approvals_discarded"
      ),
      newSummary: decodeString(json["new_summary"], path, "new_summary"),
      oldSummary: decodeString(json["old_summary"], path, "old_summary"),
      organizationId: decodeString(json["organization_id"], path, "organization_id"),
      replacedBy: decodeString(json["replaced_by"], path, "replaced_by"),
      requestId: decodeString(json["request_id"], path, "request_id"),
      requesterId: decodeString(json["requester_id"], path, "requester_id"),
    };
  },

  serialize(value: AccessRequestReplacedLog): any {
    return {
      ...extraProperties(value, [
        "approvalsDiscarded",
        "newSummary",
        "oldSummary",
        "organizationId",
        "replacedBy",
        "requestId",
        "requesterId",
      ]),
      approvals_discarded: value.approvalsDiscarded,
      new_summary: value.newSummary,
      old_summary: value.oldSummary,
      organization_id: value.organizationId,
      replaced_by: value.replacedBy,
      request_id: value.requestId,
      requester_id: value.requesterId,
    };
  },
};

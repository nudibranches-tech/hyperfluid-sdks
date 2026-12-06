// this file is @generated
import { extraProperties } from "../json.js";
import { decodeDateTime, decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type InvalidationReason,
  InvalidationReasonSerializer,
} from "./invalidationReason.js";
/** An approval that stopped counting, kept in the record of the request. */
export interface InvalidatedApprovalView {
  approvedAt: Date;
  /** The approver; absent once their account is gone. */
  approverId?: string | null | undefined;
  /** The name the approver had, never an address. */
  display: string;
  /** The id the approval had while it counted. */
  id: string;
  invalidatedAt: Date;
  reason: InvalidationReason | (string & {});
}

/** Converts `InvalidatedApprovalView` values from (`parse`) and to (`serialize`) their JSON form. */
export const InvalidatedApprovalViewSerializer = {
  parse(json: any, path = "$"): InvalidatedApprovalView {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "approved_at",
        "approver_id",
        "display",
        "id",
        "invalidated_at",
        "reason",
      ]),
      approvedAt: decodeDateTime(json["approved_at"], path, "approved_at"),
      approverId:
        json["approver_id"] != null
          ? decodeString(json["approver_id"], path, "approver_id")
          : json["approver_id"],
      display: decodeString(json["display"], path, "display"),
      id: decodeString(json["id"], path, "id"),
      invalidatedAt: decodeDateTime(json["invalidated_at"], path, "invalidated_at"),
      reason: InvalidationReasonSerializer.parse(
        json["reason"],
        decodePath(path, "reason")
      ),
    };
  },

  serialize(value: InvalidatedApprovalView): any {
    return {
      ...extraProperties(value, [
        "approvedAt",
        "approverId",
        "display",
        "id",
        "invalidatedAt",
        "reason",
      ]),
      approved_at: value.approvedAt,
      approver_id: value.approverId,
      display: value.display,
      id: value.id,
      invalidated_at: value.invalidatedAt,
      reason: InvalidationReasonSerializer.serialize(value.reason),
    };
  },
};

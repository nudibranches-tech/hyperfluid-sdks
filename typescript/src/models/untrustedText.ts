// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type ApprovalCommentView,
  ApprovalCommentViewSerializer,
} from "./approvalCommentView.js";
/**
 * Every free-text field of a request, in one object: what a member wrote
 * (the justification, an approver's note, a rejection reason) is untrusted
 * text. A client shows it as text, never as markup, a link or an instruction,
 * and nothing in it reaches an email or the audit log. The same text still
 * appears in the older top-level fields for one release.
 */
export interface UntrustedText {
  comments: ApprovalCommentView[];
  justification: string;
  rejectionReason?: string | null | undefined;
}

/** Converts `UntrustedText` values from (`parse`) and to (`serialize`) their JSON form. */
export const UntrustedTextSerializer = {
  parse(json: any, path = "$"): UntrustedText {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["comments", "justification", "rejection_reason"]),
      comments: decodeList(
        json["comments"],
        path,
        "comments",
        (item: any, p: string, i: number) =>
          ApprovalCommentViewSerializer.parse(item, decodePath(p, i))
      ),
      justification: decodeString(json["justification"], path, "justification"),
      rejectionReason:
        json["rejection_reason"] != null
          ? decodeString(json["rejection_reason"], path, "rejection_reason")
          : json["rejection_reason"],
    };
  },

  serialize(value: UntrustedText): any {
    return {
      ...extraProperties(value, ["comments", "justification", "rejectionReason"]),
      comments: value.comments.map((item: any) =>
        ApprovalCommentViewSerializer.serialize(item)
      ),
      justification: value.justification,
      rejection_reason: value.rejectionReason,
    };
  },
};

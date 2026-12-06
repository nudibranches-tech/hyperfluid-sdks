// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/** The note one approval carries. */
export interface ApprovalCommentView {
  approvalId: string;
  text: string;
}

/** Converts `ApprovalCommentView` values from (`parse`) and to (`serialize`) their JSON form. */
export const ApprovalCommentViewSerializer = {
  parse(json: any, path = "$"): ApprovalCommentView {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["approval_id", "text"]),
      approvalId: decodeString(json["approval_id"], path, "approval_id"),
      text: decodeString(json["text"], path, "text"),
    };
  },

  serialize(value: ApprovalCommentView): any {
    return {
      ...extraProperties(value, ["approvalId", "text"]),
      approval_id: value.approvalId,
      text: value.text,
    };
  },
};

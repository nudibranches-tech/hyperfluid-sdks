// this file is @generated
import { extraProperties } from "../json.js";
import { decodeDateTime, decodeObject, decodePath, decodeString } from "../decode.js";
import { type ApprovalKind, ApprovalKindSerializer } from "./approvalKind.js";
import { type PersonView, PersonViewSerializer } from "./personView.js";

export interface ApprovalView {
  approver: PersonView;
  comment?: string | null | undefined;
  createdAt: Date;
  kind: ApprovalKind | (string & {});
}

/** Converts `ApprovalView` values from (`parse`) and to (`serialize`) their JSON form. */
export const ApprovalViewSerializer = {
  parse(json: any, path = "$"): ApprovalView {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["approver", "comment", "created_at", "kind"]),
      approver: PersonViewSerializer.parse(
        json["approver"],
        decodePath(path, "approver")
      ),
      comment:
        json["comment"] != null
          ? decodeString(json["comment"], path, "comment")
          : json["comment"],
      createdAt: decodeDateTime(json["created_at"], path, "created_at"),
      kind: ApprovalKindSerializer.parse(json["kind"], decodePath(path, "kind")),
    };
  },

  serialize(value: ApprovalView): any {
    return {
      ...extraProperties(value, ["approver", "comment", "createdAt", "kind"]),
      approver: PersonViewSerializer.serialize(value.approver),
      comment: value.comment,
      created_at: value.createdAt,
      kind: ApprovalKindSerializer.serialize(value.kind),
    };
  },
};

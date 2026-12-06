// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeDateTime,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import {
  type AccessRequestImpact,
  AccessRequestImpactSerializer,
} from "./accessRequestImpact.js";
import { type ApprovalKind, ApprovalKindSerializer } from "./approvalKind.js";
import { type PersonView, PersonViewSerializer } from "./personView.js";

export interface ApprovalView {
  approver: PersonView;
  comment?: string | null | undefined;
  context?: AccessRequestImpact | null | undefined;
  /** A frozen context was recorded with this approval. */
  contextRecorded: boolean;
  createdAt: Date;
  id: string;
  kind: ApprovalKind | (string & {});
}

/** Converts `ApprovalView` values from (`parse`) and to (`serialize`) their JSON form. */
export const ApprovalViewSerializer = {
  parse(json: any, path = "$"): ApprovalView {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "approver",
        "comment",
        "context",
        "context_recorded",
        "created_at",
        "id",
        "kind",
      ]),
      approver: PersonViewSerializer.parse(
        json["approver"],
        decodePath(path, "approver")
      ),
      comment:
        json["comment"] != null
          ? decodeString(json["comment"], path, "comment")
          : json["comment"],
      context:
        json["context"] != null
          ? AccessRequestImpactSerializer.parse(
              json["context"],
              decodePath(path, "context")
            )
          : json["context"],
      contextRecorded: decodeBoolean(json["context_recorded"], path, "context_recorded"),
      createdAt: decodeDateTime(json["created_at"], path, "created_at"),
      id: decodeString(json["id"], path, "id"),
      kind: ApprovalKindSerializer.parse(json["kind"], decodePath(path, "kind")),
    };
  },

  serialize(value: ApprovalView): any {
    return {
      ...extraProperties(value, [
        "approver",
        "comment",
        "context",
        "contextRecorded",
        "createdAt",
        "id",
        "kind",
      ]),
      approver: PersonViewSerializer.serialize(value.approver),
      comment: value.comment,
      context:
        value.context != null
          ? AccessRequestImpactSerializer.serialize(value.context)
          : value.context,
      context_recorded: value.contextRecorded,
      created_at: value.createdAt,
      id: value.id,
      kind: ApprovalKindSerializer.serialize(value.kind),
    };
  },
};

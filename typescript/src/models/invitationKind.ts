// this file is @generated
import { decodeString } from "../decode.js";
/** What accepting an invitation does to its organization. */
export const InvitationKind = {
  Member: "member",
  Owner: "owner",
} as const;
export type InvitationKind = (typeof InvitationKind)[keyof typeof InvitationKind];

/** Converts `InvitationKind` values from (`parse`) and to (`serialize`) their JSON form. */
export const InvitationKindSerializer = {
  parse(json: any, path = "$"): InvitationKind {
    return decodeString(json, path) as InvitationKind;
  },

  serialize(value: InvitationKind | (string & {})): any {
    return value;
  },
};

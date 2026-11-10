// this file is @generated
import { decodeString } from "../decode.js";
/**
 * Which side of the boundary wrote a message. This — not a flag on the
 * request — is what the derived status transition reads.
 */
export const MessageAuthorKind = {
  OrgUser: "org_user",
  PlatformAdmin: "platform_admin",
  System: "system",
} as const;
export type MessageAuthorKind =
  (typeof MessageAuthorKind)[keyof typeof MessageAuthorKind];

/** Converts `MessageAuthorKind` values from (`parse`) and to (`serialize`) their JSON form. */
export const MessageAuthorKindSerializer = {
  parse(json: any, path = "$"): MessageAuthorKind {
    return decodeString(json, path) as MessageAuthorKind;
  },

  serialize(value: MessageAuthorKind | (string & {})): any {
    return value;
  },
};

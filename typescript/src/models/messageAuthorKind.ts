// this file is @generated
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
  | (typeof MessageAuthorKind)[keyof typeof MessageAuthorKind]
  | (string & {});

/** Converts `MessageAuthorKind` values from (`parse`) and to (`serialize`) their JSON form. */
export const MessageAuthorKindSerializer = {
  parse(json: any): MessageAuthorKind {
    return json;
  },

  serialize(value: MessageAuthorKind): any {
    return value;
  },
};

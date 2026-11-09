// this file is @generated
import { extraProperties } from "../json.js";
import { decodeDateTime, decodeObject, decodeString } from "../decode.js";
/**
 * A shareable link minted for an existing invitation. Generating it replaces
 * the invitation's token, so any link sent or copied earlier stops working.
 */
export interface InvitationLink {
  expiresAt: Date;
  inviteUrl: string;
}

/** Converts `InvitationLink` values from (`parse`) and to (`serialize`) their JSON form. */
export const InvitationLinkSerializer = {
  parse(json: any, path = "$"): InvitationLink {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["expires_at", "invite_url"]),
      expiresAt: decodeDateTime(json["expires_at"], path, "expires_at"),
      inviteUrl: decodeString(json["invite_url"], path, "invite_url"),
    };
  },

  serialize(value: InvitationLink): any {
    return {
      ...extraProperties(value, ["expiresAt", "inviteUrl"]),
      expires_at: value.expiresAt,
      invite_url: value.inviteUrl,
    };
  },
};

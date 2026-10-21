// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/**
 * An identity provider offered on the invitation page, so the invitee can
 * sign in through it instead of setting a password. Only the fields the public
 * invite page needs — never any secret.
 */
export interface InvitationIdentityProvider {
  alias: string;
  displayName: string;
}

/** Converts `InvitationIdentityProvider` values from (`parse`) and to (`serialize`) their JSON form. */
export const InvitationIdentityProviderSerializer = {
  parse(json: any, path = "$"): InvitationIdentityProvider {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["alias", "display_name"]),
      alias: decodeString(json["alias"], path, "alias"),
      displayName: decodeString(json["display_name"], path, "display_name"),
    };
  },

  serialize(value: InvitationIdentityProvider): any {
    return {
      ...extraProperties(value, ["alias", "displayName"]),
      alias: value.alias,
      display_name: value.displayName,
    };
  },
};

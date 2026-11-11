// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeObject, decodeString } from "../decode.js";
/**
 * An identity provider offered on the invitation page, so the invitee can
 * sign in through it instead of setting a password. Only the fields the public
 * invite page needs — never any secret.
 */
export interface InvitationIdentityProvider {
  alias: string;
  displayName: string;
  /**
   * The organization signs in only through this provider (a platform
   * provider in exclusive mode): the invite page offers no password form.
   */
  enforced: boolean;
}

/** Converts `InvitationIdentityProvider` values from (`parse`) and to (`serialize`) their JSON form. */
export const InvitationIdentityProviderSerializer = {
  parse(json: any, path = "$"): InvitationIdentityProvider {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["alias", "display_name", "enforced"]),
      alias: decodeString(json["alias"], path, "alias"),
      displayName: decodeString(json["display_name"], path, "display_name"),
      enforced: decodeBoolean(json["enforced"], path, "enforced"),
    };
  },

  serialize(value: InvitationIdentityProvider): any {
    return {
      ...extraProperties(value, ["alias", "displayName", "enforced"]),
      alias: value.alias,
      display_name: value.displayName,
      enforced: value.enforced,
    };
  },
};

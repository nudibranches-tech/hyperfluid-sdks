// this file is @generated
import { extraProperties } from "../json.js";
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
  parse(json: any): InvitationIdentityProvider {
    return {
      ...extraProperties(json, ["alias", "display_name"]),
      alias: json["alias"],
      displayName: json["display_name"],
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

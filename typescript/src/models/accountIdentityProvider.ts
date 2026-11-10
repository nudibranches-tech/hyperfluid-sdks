// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeObject, decodeString } from "../decode.js";

export interface AccountIdentityProvider {
  /** Alias in the organization's realm, the argument of Keycloak's `idp_link` action. */
  alias: string;
  displayName: string;
  linked: boolean;
  /** The account's username at that provider, when linked. */
  username?: string | null | undefined;
}

/** Converts `AccountIdentityProvider` values from (`parse`) and to (`serialize`) their JSON form. */
export const AccountIdentityProviderSerializer = {
  parse(json: any, path = "$"): AccountIdentityProvider {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["alias", "display_name", "linked", "username"]),
      alias: decodeString(json["alias"], path, "alias"),
      displayName: decodeString(json["display_name"], path, "display_name"),
      linked: decodeBoolean(json["linked"], path, "linked"),
      username:
        json["username"] != null
          ? decodeString(json["username"], path, "username")
          : json["username"],
    };
  },

  serialize(value: AccountIdentityProvider): any {
    return {
      ...extraProperties(value, ["alias", "displayName", "linked", "username"]),
      alias: value.alias,
      display_name: value.displayName,
      linked: value.linked,
      username: value.username,
    };
  },
};

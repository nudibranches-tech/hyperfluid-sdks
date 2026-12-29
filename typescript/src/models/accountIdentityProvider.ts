// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeObject, decodeString } from "../decode.js";

export interface AccountIdentityProvider {
  /**
   * Alias of the provider in the organization's realm, the argument of the `idp_link` account
   * action.
   */
  alias: string;
  displayName: string;
  /**
   * The organization's sign-in is enforced through this provider by the
   * platform administrator: the link cannot be removed.
   */
  enforcedByPlatform: boolean;
  linked: boolean;
  /**
   * Disabled by the platform while another provider owns the organization's
   * sign-in: it cannot be linked or used meanwhile.
   */
  suspendedByPlatform: boolean;
  /** The account's username at that provider, when linked. */
  username?: string | null | undefined;
}

/** Converts `AccountIdentityProvider` values from (`parse`) and to (`serialize`) their JSON form. */
export const AccountIdentityProviderSerializer = {
  parse(json: any, path = "$"): AccountIdentityProvider {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "alias",
        "display_name",
        "enforced_by_platform",
        "linked",
        "suspended_by_platform",
        "username",
      ]),
      alias: decodeString(json["alias"], path, "alias"),
      displayName: decodeString(json["display_name"], path, "display_name"),
      enforcedByPlatform: decodeBoolean(
        json["enforced_by_platform"],
        path,
        "enforced_by_platform"
      ),
      linked: decodeBoolean(json["linked"], path, "linked"),
      suspendedByPlatform: decodeBoolean(
        json["suspended_by_platform"],
        path,
        "suspended_by_platform"
      ),
      username:
        json["username"] != null
          ? decodeString(json["username"], path, "username")
          : json["username"],
    };
  },

  serialize(value: AccountIdentityProvider): any {
    return {
      ...extraProperties(value, [
        "alias",
        "displayName",
        "enforcedByPlatform",
        "linked",
        "suspendedByPlatform",
        "username",
      ]),
      alias: value.alias,
      display_name: value.displayName,
      enforced_by_platform: value.enforcedByPlatform,
      linked: value.linked,
      suspended_by_platform: value.suspendedByPlatform,
      username: value.username,
    };
  },
};

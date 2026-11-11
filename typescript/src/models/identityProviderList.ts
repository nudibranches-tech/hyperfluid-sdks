// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeList, decodeObject, decodePath } from "../decode.js";
import { type IdentityProvider, IdentityProviderSerializer } from "./identityProvider.js";
/** The organization's brokers, and whether it may change them. */
export interface IdentityProviderList {
  providers: IdentityProvider[];
  /**
   * A platform provider owns this organization's sign-in exclusively: its
   * own brokers cannot be created, edited or enabled until it lets go.
   */
  signInEnforcedByPlatform: boolean;
}

/** Converts `IdentityProviderList` values from (`parse`) and to (`serialize`) their JSON form. */
export const IdentityProviderListSerializer = {
  parse(json: any, path = "$"): IdentityProviderList {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["providers", "sign_in_enforced_by_platform"]),
      providers: decodeList(
        json["providers"],
        path,
        "providers",
        (item: any, p: string, i: number) =>
          IdentityProviderSerializer.parse(item, decodePath(p, i))
      ),
      signInEnforcedByPlatform: decodeBoolean(
        json["sign_in_enforced_by_platform"],
        path,
        "sign_in_enforced_by_platform"
      ),
    };
  },

  serialize(value: IdentityProviderList): any {
    return {
      ...extraProperties(value, ["providers", "signInEnforcedByPlatform"]),
      providers: value.providers.map((item: any) =>
        IdentityProviderSerializer.serialize(item)
      ),
      sign_in_enforced_by_platform: value.signInEnforcedByPlatform,
    };
  },
};

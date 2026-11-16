// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeObject } from "../decode.js";

export interface RefreshWorkstationScmCredentialRequest {
  /**
   * Mint a new Forgejo token instead of re-applying the stored one. Minted
   * credentials only; the previous token stays valid (#3603).
   */
  remint?: boolean | undefined;
}

/** Converts `RefreshWorkstationScmCredentialRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const RefreshWorkstationScmCredentialRequestSerializer = {
  parse(json: any, path = "$"): RefreshWorkstationScmCredentialRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["remint"]),
      remint:
        json["remint"] != null
          ? decodeBoolean(json["remint"], path, "remint")
          : undefined,
    };
  },

  serialize(value: RefreshWorkstationScmCredentialRequest): any {
    return {
      ...extraProperties(value, ["remint"]),
      remint: value.remint,
    };
  },
};

// this file is @generated
import { extraProperties } from "../json.js";
import { type GpgPublicKey, GpgPublicKeySerializer } from "./gpgPublicKey.js";

export interface SigningKeys {
  gpgPublicKeys: GpgPublicKey[];
}

/** Converts `SigningKeys` values from (`parse`) and to (`serialize`) their JSON form. */
export const SigningKeysSerializer = {
  parse(json: any): SigningKeys {
    return {
      ...extraProperties(json, ["gpg_public_keys"]),
      gpgPublicKeys: json["gpg_public_keys"].map((item: any) =>
        GpgPublicKeySerializer.parse(item)
      ),
    };
  },

  serialize(value: SigningKeys): any {
    return {
      ...extraProperties(value, ["gpgPublicKeys"]),
      gpg_public_keys: value.gpgPublicKeys.map((item: any) =>
        GpgPublicKeySerializer.serialize(item)
      ),
    };
  },
};

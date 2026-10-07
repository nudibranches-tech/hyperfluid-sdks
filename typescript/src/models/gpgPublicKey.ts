// this file is @generated
import { extraProperties } from "../json.js";

export interface GpgPublicKey {
  asciiArmor: string;
  keyId: string;
}

/** Converts `GpgPublicKey` values from (`parse`) and to (`serialize`) their JSON form. */
export const GpgPublicKeySerializer = {
  parse(json: any): GpgPublicKey {
    return {
      ...extraProperties(json, ["ascii_armor", "key_id"]),
      asciiArmor: json["ascii_armor"],
      keyId: json["key_id"],
    };
  },

  serialize(value: GpgPublicKey): any {
    return {
      ...extraProperties(value, ["asciiArmor", "keyId"]),
      ascii_armor: value.asciiArmor,
      key_id: value.keyId,
    };
  },
};

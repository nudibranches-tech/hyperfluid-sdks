// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/** Unknown fields are refused: a misspelt field must not be dropped silently. */
export interface SftpKeyInput {
  /** Shown in the list; the key's own comment when absent. */
  label?: string | null | undefined;
  /** One OpenSSH public key line, `ssh-ed25519` or `ecdsa-sha2-nistp256`. */
  publicKey: string;
}

/** Converts `SftpKeyInput` values from (`parse`) and to (`serialize`) their JSON form. */
export const SftpKeyInputSerializer = {
  parse(json: any, path = "$"): SftpKeyInput {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["label", "public_key"]),
      label:
        json["label"] != null
          ? decodeString(json["label"], path, "label")
          : json["label"],
      publicKey: decodeString(json["public_key"], path, "public_key"),
    };
  },

  serialize(value: SftpKeyInput): any {
    return {
      ...extraProperties(value, ["label", "publicKey"]),
      label: value.label,
      public_key: value.publicKey,
    };
  },
};

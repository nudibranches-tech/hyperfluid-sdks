// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";

export interface SignComputeDockSshKeyRequest {
  /**
   * The caller's SSH **public** key in OpenSSH authorized-keys format
   * (e.g. `ssh-ed25519 AAAA... user@host`). Never a private key.
   */
  publicKey: string;
}

/** Converts `SignComputeDockSshKeyRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const SignComputeDockSshKeyRequestSerializer = {
  parse(json: any, path = "$"): SignComputeDockSshKeyRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["public_key"]),
      publicKey: decodeString(json["public_key"], path, "public_key"),
    };
  },

  serialize(value: SignComputeDockSshKeyRequest): any {
    return {
      ...extraProperties(value, ["publicKey"]),
      public_key: value.publicKey,
    };
  },
};

// this file is @generated
import { extraProperties } from "../json.js";
import { decodeDateTime, decodeObject, decodeString } from "../decode.js";
/** One authorized public key. */
export interface SftpKeyView {
  createdAt: Date;
  /** `SHA256:…`, what `ssh-keygen -lf` prints and what s0 matches. */
  fingerprint: string;
  id: string;
  /** `ssh-ed25519` or `ecdsa-sha2-nistp256`. */
  keyType: string;
  label?: string | null | undefined;
  /** The OpenSSH public key text. */
  publicKey: string;
}

/** Converts `SftpKeyView` values from (`parse`) and to (`serialize`) their JSON form. */
export const SftpKeyViewSerializer = {
  parse(json: any, path = "$"): SftpKeyView {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "created_at",
        "fingerprint",
        "id",
        "key_type",
        "label",
        "public_key",
      ]),
      createdAt: decodeDateTime(json["created_at"], path, "created_at"),
      fingerprint: decodeString(json["fingerprint"], path, "fingerprint"),
      id: decodeString(json["id"], path, "id"),
      keyType: decodeString(json["key_type"], path, "key_type"),
      label:
        json["label"] != null
          ? decodeString(json["label"], path, "label")
          : json["label"],
      publicKey: decodeString(json["public_key"], path, "public_key"),
    };
  },

  serialize(value: SftpKeyView): any {
    return {
      ...extraProperties(value, [
        "createdAt",
        "fingerprint",
        "id",
        "keyType",
        "label",
        "publicKey",
      ]),
      created_at: value.createdAt,
      fingerprint: value.fingerprint,
      id: value.id,
      key_type: value.keyType,
      label: value.label,
      public_key: value.publicKey,
    };
  },
};

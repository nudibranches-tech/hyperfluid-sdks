// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/** An SSH public key was authorized on an SFTP account. */
export interface SftpKeyAddedLog {
  accountId: string;
  actor: string;
  /** `SHA256:<base64>` fingerprint of the key. Never the key itself. */
  fingerprint: string;
  harborId: string;
  keyType: string;
  login: string;
  organizationId: string;
}

/** Converts `SftpKeyAddedLog` values from (`parse`) and to (`serialize`) their JSON form. */
export const SftpKeyAddedLogSerializer = {
  parse(json: any, path = "$"): SftpKeyAddedLog {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "account_id",
        "actor",
        "fingerprint",
        "harbor_id",
        "key_type",
        "login",
        "organization_id",
      ]),
      accountId: decodeString(json["account_id"], path, "account_id"),
      actor: decodeString(json["actor"], path, "actor"),
      fingerprint: decodeString(json["fingerprint"], path, "fingerprint"),
      harborId: decodeString(json["harbor_id"], path, "harbor_id"),
      keyType: decodeString(json["key_type"], path, "key_type"),
      login: decodeString(json["login"], path, "login"),
      organizationId: decodeString(json["organization_id"], path, "organization_id"),
    };
  },

  serialize(value: SftpKeyAddedLog): any {
    return {
      ...extraProperties(value, [
        "accountId",
        "actor",
        "fingerprint",
        "harborId",
        "keyType",
        "login",
        "organizationId",
      ]),
      account_id: value.accountId,
      actor: value.actor,
      fingerprint: value.fingerprint,
      harbor_id: value.harborId,
      key_type: value.keyType,
      login: value.login,
      organization_id: value.organizationId,
    };
  },
};

// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type SftpAccessSetting,
  SftpAccessSettingSerializer,
} from "./sftpAccessSetting.js";
/** An SFTP account was created, with its first keys. */
export interface SftpAccountCreatedLog {
  access: SftpAccessSetting | (string & {});
  accountId: string;
  /**
   * The caller's validated Keycloak subject, the same value as the entry's
   * `oauth_id`.
   */
  actor: string;
  /** `null`: no source restriction; `[]`: no source allowed. */
  allowedSourceCidrs?: string[] | null | undefined;
  bucket: string;
  harborId: string;
  /** Fingerprints of the keys the account is created with. */
  keyFingerprints: string[];
  login: string;
  organizationId: string;
  prefix: string;
}

/** Converts `SftpAccountCreatedLog` values from (`parse`) and to (`serialize`) their JSON form. */
export const SftpAccountCreatedLogSerializer = {
  parse(json: any, path = "$"): SftpAccountCreatedLog {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "access",
        "account_id",
        "actor",
        "allowed_source_cidrs",
        "bucket",
        "harbor_id",
        "key_fingerprints",
        "login",
        "organization_id",
        "prefix",
      ]),
      access: SftpAccessSettingSerializer.parse(
        json["access"],
        decodePath(path, "access")
      ),
      accountId: decodeString(json["account_id"], path, "account_id"),
      actor: decodeString(json["actor"], path, "actor"),
      allowedSourceCidrs:
        json["allowed_source_cidrs"] != null
          ? decodeList(
              json["allowed_source_cidrs"],
              path,
              "allowed_source_cidrs",
              (item: any, p: string, i: number) => decodeString(item, p, i)
            )
          : json["allowed_source_cidrs"],
      bucket: decodeString(json["bucket"], path, "bucket"),
      harborId: decodeString(json["harbor_id"], path, "harbor_id"),
      keyFingerprints: decodeList(
        json["key_fingerprints"],
        path,
        "key_fingerprints",
        (item: any, p: string, i: number) => decodeString(item, p, i)
      ),
      login: decodeString(json["login"], path, "login"),
      organizationId: decodeString(json["organization_id"], path, "organization_id"),
      prefix: decodeString(json["prefix"], path, "prefix"),
    };
  },

  serialize(value: SftpAccountCreatedLog): any {
    return {
      ...extraProperties(value, [
        "access",
        "accountId",
        "actor",
        "allowedSourceCidrs",
        "bucket",
        "harborId",
        "keyFingerprints",
        "login",
        "organizationId",
        "prefix",
      ]),
      access: SftpAccessSettingSerializer.serialize(value.access),
      account_id: value.accountId,
      actor: value.actor,
      allowed_source_cidrs: value.allowedSourceCidrs,
      bucket: value.bucket,
      harbor_id: value.harborId,
      key_fingerprints: value.keyFingerprints,
      login: value.login,
      organization_id: value.organizationId,
      prefix: value.prefix,
    };
  },
};

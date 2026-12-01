// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import { type SftpAccessChange, SftpAccessChangeSerializer } from "./sftpAccessChange.js";
import {
  type SftpSourceCidrsChange,
  SftpSourceCidrsChangeSerializer,
} from "./sftpSourceCidrsChange.js";
import { type SftpTextChange, SftpTextChangeSerializer } from "./sftpTextChange.js";
/**
 * The access, bucket, prefix or source restriction of an SFTP account
 * changed. Only the fields the change touches are present, as
 * `{ previous, current }` pairs.
 */
export interface SftpAccountUpdatedLog {
  access?: SftpAccessChange | null | undefined;
  accountId: string;
  actor: string;
  allowedSourceCidrs?: SftpSourceCidrsChange | null | undefined;
  bucket?: SftpTextChange | null | undefined;
  harborId: string;
  login: string;
  organizationId: string;
  prefix?: SftpTextChange | null | undefined;
}

/** Converts `SftpAccountUpdatedLog` values from (`parse`) and to (`serialize`) their JSON form. */
export const SftpAccountUpdatedLogSerializer = {
  parse(json: any, path = "$"): SftpAccountUpdatedLog {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "access",
        "account_id",
        "actor",
        "allowed_source_cidrs",
        "bucket",
        "harbor_id",
        "login",
        "organization_id",
        "prefix",
      ]),
      access:
        json["access"] != null
          ? SftpAccessChangeSerializer.parse(json["access"], decodePath(path, "access"))
          : json["access"],
      accountId: decodeString(json["account_id"], path, "account_id"),
      actor: decodeString(json["actor"], path, "actor"),
      allowedSourceCidrs:
        json["allowed_source_cidrs"] != null
          ? SftpSourceCidrsChangeSerializer.parse(
              json["allowed_source_cidrs"],
              decodePath(path, "allowed_source_cidrs")
            )
          : json["allowed_source_cidrs"],
      bucket:
        json["bucket"] != null
          ? SftpTextChangeSerializer.parse(json["bucket"], decodePath(path, "bucket"))
          : json["bucket"],
      harborId: decodeString(json["harbor_id"], path, "harbor_id"),
      login: decodeString(json["login"], path, "login"),
      organizationId: decodeString(json["organization_id"], path, "organization_id"),
      prefix:
        json["prefix"] != null
          ? SftpTextChangeSerializer.parse(json["prefix"], decodePath(path, "prefix"))
          : json["prefix"],
    };
  },

  serialize(value: SftpAccountUpdatedLog): any {
    return {
      ...extraProperties(value, [
        "access",
        "accountId",
        "actor",
        "allowedSourceCidrs",
        "bucket",
        "harborId",
        "login",
        "organizationId",
        "prefix",
      ]),
      access:
        value.access != null
          ? SftpAccessChangeSerializer.serialize(value.access)
          : value.access,
      account_id: value.accountId,
      actor: value.actor,
      allowed_source_cidrs:
        value.allowedSourceCidrs != null
          ? SftpSourceCidrsChangeSerializer.serialize(value.allowedSourceCidrs)
          : value.allowedSourceCidrs,
      bucket:
        value.bucket != null
          ? SftpTextChangeSerializer.serialize(value.bucket)
          : value.bucket,
      harbor_id: value.harborId,
      login: value.login,
      organization_id: value.organizationId,
      prefix:
        value.prefix != null
          ? SftpTextChangeSerializer.serialize(value.prefix)
          : value.prefix,
    };
  },
};

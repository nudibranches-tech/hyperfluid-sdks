// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeDateTime,
  decodeList,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import { type SftpAccess, SftpAccessSerializer } from "./sftpAccess.js";
import { type SftpKeyView, SftpKeyViewSerializer } from "./sftpKeyView.js";

export interface SftpAccountView {
  access: SftpAccess | (string & {});
  /** Absent: no source restriction. An empty list: no source is allowed. */
  allowedSourceCidrs?: string[] | null | undefined;
  authorizedKeys: SftpKeyView[];
  /** The bucket's name in the environment (its `HFBucket` name). */
  bucket: string;
  createdAt: Date;
  harborId: string;
  id: string;
  /** The SSH login name. */
  login: string;
  /** Empty, or `/`-terminated: the directory the login lands in. */
  prefix: string;
  /** The console-managed service account that holds the account's grants. */
  serviceAccountId: string;
  /**
   * The account has a source restriction that the SFTP front of its bucket's
   * storage zone cannot check (client address `untrusted`, or not published
   * yet): every login of the account is refused until the site's datapath
   * preserves the client address. The restriction is kept as set, never
   * stripped, since dropping it would widen access.
   */
  sourceRestrictionUnenforceable: boolean;
  updatedAt: Date;
}

/** Converts `SftpAccountView` values from (`parse`) and to (`serialize`) their JSON form. */
export const SftpAccountViewSerializer = {
  parse(json: any, path = "$"): SftpAccountView {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "access",
        "allowed_source_cidrs",
        "authorized_keys",
        "bucket",
        "created_at",
        "harbor_id",
        "id",
        "login",
        "prefix",
        "service_account_id",
        "source_restriction_unenforceable",
        "updated_at",
      ]),
      access: SftpAccessSerializer.parse(json["access"], decodePath(path, "access")),
      allowedSourceCidrs:
        json["allowed_source_cidrs"] != null
          ? decodeList(
              json["allowed_source_cidrs"],
              path,
              "allowed_source_cidrs",
              (item: any, p: string, i: number) => decodeString(item, p, i)
            )
          : json["allowed_source_cidrs"],
      authorizedKeys: decodeList(
        json["authorized_keys"],
        path,
        "authorized_keys",
        (item: any, p: string, i: number) =>
          SftpKeyViewSerializer.parse(item, decodePath(p, i))
      ),
      bucket: decodeString(json["bucket"], path, "bucket"),
      createdAt: decodeDateTime(json["created_at"], path, "created_at"),
      harborId: decodeString(json["harbor_id"], path, "harbor_id"),
      id: decodeString(json["id"], path, "id"),
      login: decodeString(json["login"], path, "login"),
      prefix: decodeString(json["prefix"], path, "prefix"),
      serviceAccountId: decodeString(
        json["service_account_id"],
        path,
        "service_account_id"
      ),
      sourceRestrictionUnenforceable: decodeBoolean(
        json["source_restriction_unenforceable"],
        path,
        "source_restriction_unenforceable"
      ),
      updatedAt: decodeDateTime(json["updated_at"], path, "updated_at"),
    };
  },

  serialize(value: SftpAccountView): any {
    return {
      ...extraProperties(value, [
        "access",
        "allowedSourceCidrs",
        "authorizedKeys",
        "bucket",
        "createdAt",
        "harborId",
        "id",
        "login",
        "prefix",
        "serviceAccountId",
        "sourceRestrictionUnenforceable",
        "updatedAt",
      ]),
      access: SftpAccessSerializer.serialize(value.access),
      allowed_source_cidrs: value.allowedSourceCidrs,
      authorized_keys: value.authorizedKeys.map((item: any) =>
        SftpKeyViewSerializer.serialize(item)
      ),
      bucket: value.bucket,
      created_at: value.createdAt,
      harbor_id: value.harborId,
      id: value.id,
      login: value.login,
      prefix: value.prefix,
      service_account_id: value.serviceAccountId,
      source_restriction_unenforceable: value.sourceRestrictionUnenforceable,
      updated_at: value.updatedAt,
    };
  },
};

// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodePath, decodeString } from "../decode.js";
import { type SftpAccess, SftpAccessSerializer } from "./sftpAccess.js";
import { type SftpKeyInput, SftpKeyInputSerializer } from "./sftpKeyInput.js";
/**
 * Unknown fields are refused: a misspelt `allowed_source_cidrs` would
 * otherwise create an unrestricted account.
 */
export interface CreateSftpAccountRequest {
  access: SftpAccess;
  /** Absent: no restriction. `[]`: no source allowed. */
  allowedSourceCidrs?: string[] | null | undefined;
  /** At least one. */
  authorizedKeys: SftpKeyInput[];
  /** An existing bucket of this environment. */
  bucket: string;
  /** `^[a-z0-9][a-z0-9._-]{0,63}$`, unique in the organization, immutable. */
  login: string;
  /** Empty (the whole bucket), or canonical and `/`-terminated. */
  prefix?: string | undefined;
}

/** Converts `CreateSftpAccountRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const CreateSftpAccountRequestSerializer = {
  parse(json: any, path = "$"): CreateSftpAccountRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "access",
        "allowed_source_cidrs",
        "authorized_keys",
        "bucket",
        "login",
        "prefix",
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
          SftpKeyInputSerializer.parse(item, decodePath(p, i))
      ),
      bucket: decodeString(json["bucket"], path, "bucket"),
      login: decodeString(json["login"], path, "login"),
      prefix:
        json["prefix"] != null ? decodeString(json["prefix"], path, "prefix") : undefined,
    };
  },

  serialize(value: CreateSftpAccountRequest): any {
    return {
      ...extraProperties(value, [
        "access",
        "allowedSourceCidrs",
        "authorizedKeys",
        "bucket",
        "login",
        "prefix",
      ]),
      access: SftpAccessSerializer.serialize(value.access),
      allowed_source_cidrs: value.allowedSourceCidrs,
      authorized_keys: value.authorizedKeys.map((item: any) =>
        SftpKeyInputSerializer.serialize(item)
      ),
      bucket: value.bucket,
      login: value.login,
      prefix: value.prefix,
    };
  },
};

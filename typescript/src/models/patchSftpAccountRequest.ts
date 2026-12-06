// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodePath, decodeString } from "../decode.js";
import { type SftpAccess, SftpAccessSerializer } from "./sftpAccess.js";
/**
 * Unknown fields are refused, the immutable `login` included: a change the
 * account cannot take is never answered 200 as if it had been made.
 */
export interface PatchSftpAccountRequest {
  access?: SftpAccess | null | undefined;
  /**
   * Absent leaves the restriction alone; `null` lifts it; `[]` allows no
   * source.
   */
  allowedSourceCidrs?: string[] | null | undefined;
  bucket?: string | null | undefined;
  prefix?: string | null | undefined;
}

/** Converts `PatchSftpAccountRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const PatchSftpAccountRequestSerializer = {
  parse(json: any, path = "$"): PatchSftpAccountRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["access", "allowed_source_cidrs", "bucket", "prefix"]),
      access:
        json["access"] != null
          ? SftpAccessSerializer.parse(json["access"], decodePath(path, "access"))
          : json["access"],
      allowedSourceCidrs:
        json["allowed_source_cidrs"] != null
          ? decodeList(
              json["allowed_source_cidrs"],
              path,
              "allowed_source_cidrs",
              (item: any, p: string, i: number) => decodeString(item, p, i)
            )
          : json["allowed_source_cidrs"],
      bucket:
        json["bucket"] != null
          ? decodeString(json["bucket"], path, "bucket")
          : json["bucket"],
      prefix:
        json["prefix"] != null
          ? decodeString(json["prefix"], path, "prefix")
          : json["prefix"],
    };
  },

  serialize(value: PatchSftpAccountRequest): any {
    return {
      ...extraProperties(value, ["access", "allowedSourceCidrs", "bucket", "prefix"]),
      access:
        value.access != null
          ? SftpAccessSerializer.serialize(value.access)
          : value.access,
      allowed_source_cidrs: value.allowedSourceCidrs,
      bucket: value.bucket,
      prefix: value.prefix,
    };
  },
};

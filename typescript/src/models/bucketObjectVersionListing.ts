// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeList,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import {
  type BucketObjectVersion,
  BucketObjectVersionSerializer,
} from "./bucketObjectVersion.js";

export interface BucketObjectVersionListing {
  /** Folder-like prefixes returned when listing with `delimiter=/`. */
  commonPrefixes: string[];
  isTruncated: boolean;
  /** Pass both markers back to read the next page. */
  nextKeyMarker?: string | null | undefined;
  nextVersionIdMarker?: string | null | undefined;
  prefix: string;
  /** By key, newest first within a key. */
  versions: BucketObjectVersion[];
}

/** Converts `BucketObjectVersionListing` values from (`parse`) and to (`serialize`) their JSON form. */
export const BucketObjectVersionListingSerializer = {
  parse(json: any, path = "$"): BucketObjectVersionListing {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "common_prefixes",
        "is_truncated",
        "next_key_marker",
        "next_version_id_marker",
        "prefix",
        "versions",
      ]),
      commonPrefixes: decodeList(
        json["common_prefixes"],
        path,
        "common_prefixes",
        (item: any, p: string, i: number) => decodeString(item, p, i)
      ),
      isTruncated: decodeBoolean(json["is_truncated"], path, "is_truncated"),
      nextKeyMarker:
        json["next_key_marker"] != null
          ? decodeString(json["next_key_marker"], path, "next_key_marker")
          : json["next_key_marker"],
      nextVersionIdMarker:
        json["next_version_id_marker"] != null
          ? decodeString(json["next_version_id_marker"], path, "next_version_id_marker")
          : json["next_version_id_marker"],
      prefix: decodeString(json["prefix"], path, "prefix"),
      versions: decodeList(
        json["versions"],
        path,
        "versions",
        (item: any, p: string, i: number) =>
          BucketObjectVersionSerializer.parse(item, decodePath(p, i))
      ),
    };
  },

  serialize(value: BucketObjectVersionListing): any {
    return {
      ...extraProperties(value, [
        "commonPrefixes",
        "isTruncated",
        "nextKeyMarker",
        "nextVersionIdMarker",
        "prefix",
        "versions",
      ]),
      common_prefixes: value.commonPrefixes,
      is_truncated: value.isTruncated,
      next_key_marker: value.nextKeyMarker,
      next_version_id_marker: value.nextVersionIdMarker,
      prefix: value.prefix,
      versions: value.versions.map((item: any) =>
        BucketObjectVersionSerializer.serialize(item)
      ),
    };
  },
};

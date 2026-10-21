// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeList,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import { type BucketObject, BucketObjectSerializer } from "./bucketObject.js";

export interface BucketObjectListing {
  /** Folder-like prefixes returned when listing with `delimiter=/`. */
  commonPrefixes: string[];
  continuationToken?: string | null | undefined;
  isTruncated: boolean;
  objects: BucketObject[];
  prefix: string;
}

/** Converts `BucketObjectListing` values from (`parse`) and to (`serialize`) their JSON form. */
export const BucketObjectListingSerializer = {
  parse(json: any, path = "$"): BucketObjectListing {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "common_prefixes",
        "continuation_token",
        "is_truncated",
        "objects",
        "prefix",
      ]),
      commonPrefixes: decodeList(
        json["common_prefixes"],
        path,
        "common_prefixes",
        (item: any, p: string, i: number) => decodeString(item, p, i)
      ),
      continuationToken:
        json["continuation_token"] != null
          ? decodeString(json["continuation_token"], path, "continuation_token")
          : json["continuation_token"],
      isTruncated: decodeBoolean(json["is_truncated"], path, "is_truncated"),
      objects: decodeList(
        json["objects"],
        path,
        "objects",
        (item: any, p: string, i: number) =>
          BucketObjectSerializer.parse(item, decodePath(p, i))
      ),
      prefix: decodeString(json["prefix"], path, "prefix"),
    };
  },

  serialize(value: BucketObjectListing): any {
    return {
      ...extraProperties(value, [
        "commonPrefixes",
        "continuationToken",
        "isTruncated",
        "objects",
        "prefix",
      ]),
      common_prefixes: value.commonPrefixes,
      continuation_token: value.continuationToken,
      is_truncated: value.isTruncated,
      objects: value.objects.map((item: any) => BucketObjectSerializer.serialize(item)),
      prefix: value.prefix,
    };
  },
};

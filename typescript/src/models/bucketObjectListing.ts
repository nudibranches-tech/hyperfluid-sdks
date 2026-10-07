// this file is @generated
import { extraProperties } from "../json.js";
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
  parse(json: any): BucketObjectListing {
    return {
      ...extraProperties(json, [
        "common_prefixes",
        "continuation_token",
        "is_truncated",
        "objects",
        "prefix",
      ]),
      commonPrefixes: json["common_prefixes"],
      continuationToken: json["continuation_token"],
      isTruncated: json["is_truncated"],
      objects: json["objects"].map((item: any) => BucketObjectSerializer.parse(item)),
      prefix: json["prefix"],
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

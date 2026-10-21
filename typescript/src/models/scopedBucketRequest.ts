// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodeString } from "../decode.js";

export interface ScopedBucketRequest {
  bucket: string;
  /**
   * Object-key prefixes the key is confined to within `bucket`. Empty means
   * the whole bucket. One grant set is written per prefix.
   */
  prefixes?: string[] | undefined;
}

/** Converts `ScopedBucketRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const ScopedBucketRequestSerializer = {
  parse(json: any, path = "$"): ScopedBucketRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["bucket", "prefixes"]),
      bucket: decodeString(json["bucket"], path, "bucket"),
      prefixes:
        json["prefixes"] != null
          ? decodeList(
              json["prefixes"],
              path,
              "prefixes",
              (item: any, p: string, i: number) => decodeString(item, p, i)
            )
          : undefined,
    };
  },

  serialize(value: ScopedBucketRequest): any {
    return {
      ...extraProperties(value, ["bucket", "prefixes"]),
      bucket: value.bucket,
      prefixes: value.prefixes,
    };
  },
};

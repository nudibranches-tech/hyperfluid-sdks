// this file is @generated
import { extraProperties } from "../json.js";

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
  parse(json: any): ScopedBucketRequest {
    return {
      ...extraProperties(json, ["bucket", "prefixes"]),
      bucket: json["bucket"],
      prefixes: json["prefixes"],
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

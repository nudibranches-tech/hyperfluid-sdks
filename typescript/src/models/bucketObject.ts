// this file is @generated
import { extraProperties } from "../json.js";

export interface BucketObject {
  etag?: string | null | undefined;
  key: string;
  lastModified: string;
  size: number;
  storageClass?: string | null | undefined;
}

/** Converts `BucketObject` values from (`parse`) and to (`serialize`) their JSON form. */
export const BucketObjectSerializer = {
  parse(json: any): BucketObject {
    return {
      ...extraProperties(json, ["etag", "key", "last_modified", "size", "storage_class"]),
      etag: json["etag"],
      key: json["key"],
      lastModified: json["last_modified"],
      size: json["size"],
      storageClass: json["storage_class"],
    };
  },

  serialize(value: BucketObject): any {
    return {
      ...extraProperties(value, ["etag", "key", "lastModified", "size", "storageClass"]),
      etag: value.etag,
      key: value.key,
      last_modified: value.lastModified,
      size: value.size,
      storage_class: value.storageClass,
    };
  },
};

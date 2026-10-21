// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject, decodeString } from "../decode.js";

export interface BucketObject {
  etag?: string | null | undefined;
  key: string;
  lastModified: string;
  size: number;
  storageClass?: string | null | undefined;
}

/** Converts `BucketObject` values from (`parse`) and to (`serialize`) their JSON form. */
export const BucketObjectSerializer = {
  parse(json: any, path = "$"): BucketObject {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["etag", "key", "last_modified", "size", "storage_class"]),
      etag:
        json["etag"] != null ? decodeString(json["etag"], path, "etag") : json["etag"],
      key: decodeString(json["key"], path, "key"),
      lastModified: decodeString(json["last_modified"], path, "last_modified"),
      size: decodeInteger(json["size"], path, "size"),
      storageClass:
        json["storage_class"] != null
          ? decodeString(json["storage_class"], path, "storage_class")
          : json["storage_class"],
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

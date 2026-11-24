// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeInteger,
  decodeList,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import { type BucketTagInput, BucketTagInputSerializer } from "./bucketTagInput.js";
/**
 * Which objects a rule applies to. Absent, or with nothing set, the whole
 * bucket.
 */
export interface LifecycleFilterInput {
  objectSizeGreaterThan?: number | null | undefined;
  objectSizeLessThan?: number | null | undefined;
  prefix?: string | null | undefined;
  tags?: BucketTagInput[] | undefined;
}

/** Converts `LifecycleFilterInput` values from (`parse`) and to (`serialize`) their JSON form. */
export const LifecycleFilterInputSerializer = {
  parse(json: any, path = "$"): LifecycleFilterInput {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "object_size_greater_than",
        "object_size_less_than",
        "prefix",
        "tags",
      ]),
      objectSizeGreaterThan:
        json["object_size_greater_than"] != null
          ? decodeInteger(
              json["object_size_greater_than"],
              path,
              "object_size_greater_than"
            )
          : json["object_size_greater_than"],
      objectSizeLessThan:
        json["object_size_less_than"] != null
          ? decodeInteger(json["object_size_less_than"], path, "object_size_less_than")
          : json["object_size_less_than"],
      prefix:
        json["prefix"] != null
          ? decodeString(json["prefix"], path, "prefix")
          : json["prefix"],
      tags:
        json["tags"] != null
          ? decodeList(json["tags"], path, "tags", (item: any, p: string, i: number) =>
              BucketTagInputSerializer.parse(item, decodePath(p, i))
            )
          : undefined,
    };
  },

  serialize(value: LifecycleFilterInput): any {
    return {
      ...extraProperties(value, [
        "objectSizeGreaterThan",
        "objectSizeLessThan",
        "prefix",
        "tags",
      ]),
      object_size_greater_than: value.objectSizeGreaterThan,
      object_size_less_than: value.objectSizeLessThan,
      prefix: value.prefix,
      tags:
        value.tags != null
          ? value.tags.map((item: any) => BucketTagInputSerializer.serialize(item))
          : undefined,
    };
  },
};

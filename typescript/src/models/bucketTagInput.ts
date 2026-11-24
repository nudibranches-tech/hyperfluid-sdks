// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/** One bucket tag. */
export interface BucketTagInput {
  key: string;
  value: string;
}

/** Converts `BucketTagInput` values from (`parse`) and to (`serialize`) their JSON form. */
export const BucketTagInputSerializer = {
  parse(json: any, path = "$"): BucketTagInput {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["key", "value"]),
      key: decodeString(json["key"], path, "key"),
      value: decodeString(json["value"], path, "value"),
    };
  },

  serialize(value: BucketTagInput): any {
    return {
      ...extraProperties(value, ["key", "value"]),
      key: value.key,
      value: value.value,
    };
  },
};

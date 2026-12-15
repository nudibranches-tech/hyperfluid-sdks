// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import { type DeltaOp, DeltaOpSerializer } from "./deltaOp.js";

export interface TouchedItem {
  hashAfter?: string | null | undefined;
  hashBefore?: string | null | undefined;
  key: string;
  op: DeltaOp;
}

/** Converts `TouchedItem` values from (`parse`) and to (`serialize`) their JSON form. */
export const TouchedItemSerializer = {
  parse(json: any, path = "$"): TouchedItem {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["hash_after", "hash_before", "key", "op"]),
      hashAfter:
        json["hash_after"] != null
          ? decodeString(json["hash_after"], path, "hash_after")
          : json["hash_after"],
      hashBefore:
        json["hash_before"] != null
          ? decodeString(json["hash_before"], path, "hash_before")
          : json["hash_before"],
      key: decodeString(json["key"], path, "key"),
      op: DeltaOpSerializer.parse(json["op"], decodePath(path, "op")),
    };
  },

  serialize(value: TouchedItem): any {
    return {
      ...extraProperties(value, ["hashAfter", "hashBefore", "key", "op"]),
      hash_after: value.hashAfter,
      hash_before: value.hashBefore,
      key: value.key,
      op: DeltaOpSerializer.serialize(value.op),
    };
  },
};

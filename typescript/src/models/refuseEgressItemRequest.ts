// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";

export interface RefuseEgressItemRequest {
  comment: string;
}

/** Converts `RefuseEgressItemRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const RefuseEgressItemRequestSerializer = {
  parse(json: any, path = "$"): RefuseEgressItemRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["comment"]),
      comment: decodeString(json["comment"], path, "comment"),
    };
  },

  serialize(value: RefuseEgressItemRequest): any {
    return {
      ...extraProperties(value, ["comment"]),
      comment: value.comment,
    };
  },
};

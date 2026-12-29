// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";

export interface EscalateEgressItemRequest {
  comment?: string | null | undefined;
}

/** Converts `EscalateEgressItemRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const EscalateEgressItemRequestSerializer = {
  parse(json: any, path = "$"): EscalateEgressItemRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["comment"]),
      comment:
        json["comment"] != null
          ? decodeString(json["comment"], path, "comment")
          : json["comment"],
    };
  },

  serialize(value: EscalateEgressItemRequest): any {
    return {
      ...extraProperties(value, ["comment"]),
      comment: value.comment,
    };
  },
};

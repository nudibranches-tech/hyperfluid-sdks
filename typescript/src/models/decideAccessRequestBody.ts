// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";

export interface DecideAccessRequestBody {
  /** An optional note kept with the approval, at most 2000 characters. */
  comment?: string | null | undefined;
}

/** Converts `DecideAccessRequestBody` values from (`parse`) and to (`serialize`) their JSON form. */
export const DecideAccessRequestBodySerializer = {
  parse(json: any, path = "$"): DecideAccessRequestBody {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["comment"]),
      comment:
        json["comment"] != null
          ? decodeString(json["comment"], path, "comment")
          : json["comment"],
    };
  },

  serialize(value: DecideAccessRequestBody): any {
    return {
      ...extraProperties(value, ["comment"]),
      comment: value.comment,
    };
  },
};

// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";

export interface Purpose {
  text?: string | undefined;
}

/** Converts `Purpose` values from (`parse`) and to (`serialize`) their JSON form. */
export const PurposeSerializer = {
  parse(json: any, path = "$"): Purpose {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["text"]),
      text: json["text"] != null ? decodeString(json["text"], path, "text") : undefined,
    };
  },

  serialize(value: Purpose): any {
    return {
      ...extraProperties(value, ["text"]),
      text: value.text,
    };
  },
};

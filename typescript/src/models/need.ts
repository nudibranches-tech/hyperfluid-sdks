// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";

export interface Need {
  id: string;
  /** The same need as a requirement: contains SHALL or MUST. */
  shall: string;
  text: string;
}

/** Converts `Need` values from (`parse`) and to (`serialize`) their JSON form. */
export const NeedSerializer = {
  parse(json: any, path = "$"): Need {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["id", "shall", "text"]),
      id: decodeString(json["id"], path, "id"),
      shall: decodeString(json["shall"], path, "shall"),
      text: decodeString(json["text"], path, "text"),
    };
  },

  serialize(value: Need): any {
    return {
      ...extraProperties(value, ["id", "shall", "text"]),
      id: value.id,
      shall: value.shall,
      text: value.text,
    };
  },
};

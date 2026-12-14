// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject, decodeString } from "../decode.js";
/** The Change a Spec version came from, as an origin chip names it. */
export interface ChangeLine {
  id: string;
  number: number;
  title: string;
}

/** Converts `ChangeLine` values from (`parse`) and to (`serialize`) their JSON form. */
export const ChangeLineSerializer = {
  parse(json: any, path = "$"): ChangeLine {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["id", "number", "title"]),
      id: decodeString(json["id"], path, "id"),
      number: decodeInteger(json["number"], path, "number"),
      title: decodeString(json["title"], path, "title"),
    };
  },

  serialize(value: ChangeLine): any {
    return {
      ...extraProperties(value, ["id", "number", "title"]),
      id: value.id,
      number: value.number,
      title: value.title,
    };
  },
};

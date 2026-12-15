// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject, decodeString } from "../decode.js";
/** A Change named by its number. */
export interface ChangeRef {
  id: string;
  number: number;
}

/** Converts `ChangeRef` values from (`parse`) and to (`serialize`) their JSON form. */
export const ChangeRefSerializer = {
  parse(json: any, path = "$"): ChangeRef {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["id", "number"]),
      id: decodeString(json["id"], path, "id"),
      number: decodeInteger(json["number"], path, "number"),
    };
  },

  serialize(value: ChangeRef): any {
    return {
      ...extraProperties(value, ["id", "number"]),
      id: value.id,
      number: value.number,
    };
  },
};

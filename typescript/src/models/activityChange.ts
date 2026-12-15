// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject, decodeString } from "../decode.js";
/** The Change an event is about. */
export interface ActivityChange {
  id: string;
  number: number;
  title: string;
}

/** Converts `ActivityChange` values from (`parse`) and to (`serialize`) their JSON form. */
export const ActivityChangeSerializer = {
  parse(json: any, path = "$"): ActivityChange {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["id", "number", "title"]),
      id: decodeString(json["id"], path, "id"),
      number: decodeInteger(json["number"], path, "number"),
      title: decodeString(json["title"], path, "title"),
    };
  },

  serialize(value: ActivityChange): any {
    return {
      ...extraProperties(value, ["id", "number", "title"]),
      id: value.id,
      number: value.number,
      title: value.title,
    };
  },
};

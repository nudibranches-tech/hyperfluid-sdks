// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject, decodeString } from "../decode.js";
/** The Change a row is about. */
export interface InboxChange {
  id: string;
  number: number;
  title: string;
}

/** Converts `InboxChange` values from (`parse`) and to (`serialize`) their JSON form. */
export const InboxChangeSerializer = {
  parse(json: any, path = "$"): InboxChange {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["id", "number", "title"]),
      id: decodeString(json["id"], path, "id"),
      number: decodeInteger(json["number"], path, "number"),
      title: decodeString(json["title"], path, "title"),
    };
  },

  serialize(value: InboxChange): any {
    return {
      ...extraProperties(value, ["id", "number", "title"]),
      id: value.id,
      number: value.number,
      title: value.title,
    };
  },
};

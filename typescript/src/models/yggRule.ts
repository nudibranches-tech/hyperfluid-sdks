// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";

export interface YggRule {
  id: string;
  text: string;
}

/** Converts `YggRule` values from (`parse`) and to (`serialize`) their JSON form. */
export const YggRuleSerializer = {
  parse(json: any, path = "$"): YggRule {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["id", "text"]),
      id: decodeString(json["id"], path, "id"),
      text: decodeString(json["text"], path, "text"),
    };
  },

  serialize(value: YggRule): any {
    return {
      ...extraProperties(value, ["id", "text"]),
      id: value.id,
      text: value.text,
    };
  },
};

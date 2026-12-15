// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import { type DecisionStatus, DecisionStatusSerializer } from "./decisionStatus.js";
/** An architecture decision with its reasons, in prose. */
export interface Decision {
  id: string;
  status: DecisionStatus | (string & {});
  text: string;
  title: string;
}

/** Converts `Decision` values from (`parse`) and to (`serialize`) their JSON form. */
export const DecisionSerializer = {
  parse(json: any, path = "$"): Decision {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["id", "status", "text", "title"]),
      id: decodeString(json["id"], path, "id"),
      status: DecisionStatusSerializer.parse(json["status"], decodePath(path, "status")),
      text: decodeString(json["text"], path, "text"),
      title: decodeString(json["title"], path, "title"),
    };
  },

  serialize(value: Decision): any {
    return {
      ...extraProperties(value, ["id", "status", "text", "title"]),
      id: value.id,
      status: DecisionStatusSerializer.serialize(value.status),
      text: value.text,
      title: value.title,
    };
  },
};

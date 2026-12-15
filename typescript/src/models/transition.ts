// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodeString } from "../decode.js";

export interface Transition {
  from: string[];
  id: string;
  label: string;
  to: string;
}

/** Converts `Transition` values from (`parse`) and to (`serialize`) their JSON form. */
export const TransitionSerializer = {
  parse(json: any, path = "$"): Transition {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["from", "id", "label", "to"]),
      from: decodeList(json["from"], path, "from", (item: any, p: string, i: number) =>
        decodeString(item, p, i)
      ),
      id: decodeString(json["id"], path, "id"),
      label: decodeString(json["label"], path, "label"),
      to: decodeString(json["to"], path, "to"),
    };
  },

  serialize(value: Transition): any {
    return {
      ...extraProperties(value, ["from", "id", "label", "to"]),
      from: value.from,
      id: value.id,
      label: value.label,
      to: value.to,
    };
  },
};

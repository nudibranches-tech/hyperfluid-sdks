// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import { type EditOp, EditOpSerializer } from "./editOp.js";
/** An entity of a capability: a kind of record the product keeps. */
export interface DraftEventEntityVariant {
  capability: string;
  id: string;
  label: string;
  op: EditOp | (string & {});
  type: "entity";
}

/** Converts `DraftEventEntityVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const DraftEventEntityVariantSerializer = {
  parse(json: any, path = "$"): DraftEventEntityVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["capability", "id", "label", "op", "type"]),
      capability: decodeString(json["capability"], path, "capability"),
      id: decodeString(json["id"], path, "id"),
      label: decodeString(json["label"], path, "label"),
      op: EditOpSerializer.parse(json["op"], decodePath(path, "op")),
      type:
        json["type"] != null
          ? (decodeString(json["type"], path, "type") as "entity")
          : "entity",
    };
  },

  serialize(value: DraftEventEntityVariant): any {
    return {
      ...extraProperties(value, ["capability", "id", "label", "op", "type"]),
      capability: value.capability,
      id: value.id,
      label: value.label,
      op: EditOpSerializer.serialize(value.op),
      type: value.type ?? "entity",
    };
  },
};

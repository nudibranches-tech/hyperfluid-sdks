// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import { type EditOp, EditOpSerializer } from "./editOp.js";
import { type Screen, ScreenSerializer } from "./screen.js";
/** A page of a feature, with its states. `screen` is absent for a remove. */
export interface DraftEventScreenVariant {
  capability: string;
  id: string;
  op: EditOp | (string & {});
  screen?: Screen | null | undefined;
  type: "screen";
}

/** Converts `DraftEventScreenVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const DraftEventScreenVariantSerializer = {
  parse(json: any, path = "$"): DraftEventScreenVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["capability", "id", "op", "screen", "type"]),
      capability: decodeString(json["capability"], path, "capability"),
      id: decodeString(json["id"], path, "id"),
      op: EditOpSerializer.parse(json["op"], decodePath(path, "op")),
      screen:
        json["screen"] != null
          ? ScreenSerializer.parse(json["screen"], decodePath(path, "screen"))
          : json["screen"],
      type:
        json["type"] != null
          ? (decodeString(json["type"], path, "type") as "screen")
          : "screen",
    };
  },

  serialize(value: DraftEventScreenVariant): any {
    return {
      ...extraProperties(value, ["capability", "id", "op", "screen", "type"]),
      capability: value.capability,
      id: value.id,
      op: EditOpSerializer.serialize(value.op),
      screen:
        value.screen != null ? ScreenSerializer.serialize(value.screen) : value.screen,
      type: value.type ?? "screen",
    };
  },
};

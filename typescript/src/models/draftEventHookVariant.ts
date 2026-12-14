// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import { type EditOp, EditOpSerializer } from "./editOp.js";
/** Where the code enforces a rule: on create, update or a transition of an entity. */
export interface DraftEventHookVariant {
  capability: string;
  entity: string;
  id: string;
  on: string;
  op: EditOp | (string & {});
  rule: string;
  type: "hook";
}

/** Converts `DraftEventHookVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const DraftEventHookVariantSerializer = {
  parse(json: any, path = "$"): DraftEventHookVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "capability",
        "entity",
        "id",
        "on",
        "op",
        "rule",
        "type",
      ]),
      capability: decodeString(json["capability"], path, "capability"),
      entity: decodeString(json["entity"], path, "entity"),
      id: decodeString(json["id"], path, "id"),
      on: decodeString(json["on"], path, "on"),
      op: EditOpSerializer.parse(json["op"], decodePath(path, "op")),
      rule: decodeString(json["rule"], path, "rule"),
      type:
        json["type"] != null
          ? (decodeString(json["type"], path, "type") as "hook")
          : "hook",
    };
  },

  serialize(value: DraftEventHookVariant): any {
    return {
      ...extraProperties(value, [
        "capability",
        "entity",
        "id",
        "on",
        "op",
        "rule",
        "type",
      ]),
      capability: value.capability,
      entity: value.entity,
      id: value.id,
      on: value.on,
      op: EditOpSerializer.serialize(value.op),
      rule: value.rule,
      type: value.type ?? "hook",
    };
  },
};

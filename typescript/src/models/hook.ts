// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";

export interface Hook {
  entity: string;
  id: string;
  /** `create`, `update` or `transition:<id>`. */
  on: string;
  /** The rule it enforces. */
  rule: string;
}

/** Converts `Hook` values from (`parse`) and to (`serialize`) their JSON form. */
export const HookSerializer = {
  parse(json: any, path = "$"): Hook {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["entity", "id", "on", "rule"]),
      entity: decodeString(json["entity"], path, "entity"),
      id: decodeString(json["id"], path, "id"),
      on: decodeString(json["on"], path, "on"),
      rule: decodeString(json["rule"], path, "rule"),
    };
  },

  serialize(value: Hook): any {
    return {
      ...extraProperties(value, ["entity", "id", "on", "rule"]),
      entity: value.entity,
      id: value.id,
      on: value.on,
      rule: value.rule,
    };
  },
};

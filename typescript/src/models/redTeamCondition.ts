// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import { type ConditionKind, ConditionKindSerializer } from "./conditionKind.js";

export interface RedTeamCondition {
  description: string;
  kind: ConditionKind | (string & {});
}

/** Converts `RedTeamCondition` values from (`parse`) and to (`serialize`) their JSON form. */
export const RedTeamConditionSerializer = {
  parse(json: any, path = "$"): RedTeamCondition {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["description", "kind"]),
      description: decodeString(json["description"], path, "description"),
      kind: ConditionKindSerializer.parse(json["kind"], decodePath(path, "kind")),
    };
  },

  serialize(value: RedTeamCondition): any {
    return {
      ...extraProperties(value, ["description", "kind"]),
      description: value.description,
      kind: ConditionKindSerializer.serialize(value.kind),
    };
  },
};

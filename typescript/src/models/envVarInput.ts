// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";

export interface EnvVarInput {
  name: string;
  value: string;
}

/** Converts `EnvVarInput` values from (`parse`) and to (`serialize`) their JSON form. */
export const EnvVarInputSerializer = {
  parse(json: any, path = "$"): EnvVarInput {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["name", "value"]),
      name: decodeString(json["name"], path, "name"),
      value: decodeString(json["value"], path, "value"),
    };
  },

  serialize(value: EnvVarInput): any {
    return {
      ...extraProperties(value, ["name", "value"]),
      name: value.name,
      value: value.value,
    };
  },
};

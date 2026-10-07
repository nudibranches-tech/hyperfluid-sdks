// this file is @generated
import { extraProperties } from "../json.js";

export interface EnvVarInput {
  name: string;
  value: string;
}

/** Converts `EnvVarInput` values from (`parse`) and to (`serialize`) their JSON form. */
export const EnvVarInputSerializer = {
  parse(json: any): EnvVarInput {
    return {
      ...extraProperties(json, ["name", "value"]),
      name: json["name"],
      value: json["value"],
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

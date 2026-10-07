// this file is @generated
import { extraProperties } from "../json.js";

export interface EnvVarSpecResponse {
  name: string;
  value: string;
}

/** Converts `EnvVarSpecResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const EnvVarSpecResponseSerializer = {
  parse(json: any): EnvVarSpecResponse {
    return {
      ...extraProperties(json, ["name", "value"]),
      name: json["name"],
      value: json["value"],
    };
  },

  serialize(value: EnvVarSpecResponse): any {
    return {
      ...extraProperties(value, ["name", "value"]),
      name: value.name,
      value: value.value,
    };
  },
};

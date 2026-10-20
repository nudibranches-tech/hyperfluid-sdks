// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";

export interface EnvVarSpecResponse {
  name: string;
  value: string;
}

/** Converts `EnvVarSpecResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const EnvVarSpecResponseSerializer = {
  parse(json: any, path = "$"): EnvVarSpecResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["name", "value"]),
      name: decodeString(json["name"], path, "name"),
      value: decodeString(json["value"], path, "value"),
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

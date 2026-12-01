// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";

export interface CodeVariableDto {
  name: string;
  value: string;
}

/** Converts `CodeVariableDto` values from (`parse`) and to (`serialize`) their JSON form. */
export const CodeVariableDtoSerializer = {
  parse(json: any, path = "$"): CodeVariableDto {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["name", "value"]),
      name: decodeString(json["name"], path, "name"),
      value: decodeString(json["value"], path, "value"),
    };
  },

  serialize(value: CodeVariableDto): any {
    return {
      ...extraProperties(value, ["name", "value"]),
      name: value.name,
      value: value.value,
    };
  },
};

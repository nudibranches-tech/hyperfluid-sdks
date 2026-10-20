// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";

export interface OpenDataColumnResponse {
  description: string;
  name: string;
  trinoType: string;
}

/** Converts `OpenDataColumnResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const OpenDataColumnResponseSerializer = {
  parse(json: any, path = "$"): OpenDataColumnResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["description", "name", "trino_type"]),
      description: decodeString(json["description"], path, "description"),
      name: decodeString(json["name"], path, "name"),
      trinoType: decodeString(json["trino_type"], path, "trino_type"),
    };
  },

  serialize(value: OpenDataColumnResponse): any {
    return {
      ...extraProperties(value, ["description", "name", "trinoType"]),
      description: value.description,
      name: value.name,
      trino_type: value.trinoType,
    };
  },
};

// this file is @generated
import { extraProperties } from "../json.js";

export interface OpenDataColumnResponse {
  description: string;
  name: string;
  trinoType: string;
}

/** Converts `OpenDataColumnResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const OpenDataColumnResponseSerializer = {
  parse(json: any): OpenDataColumnResponse {
    return {
      ...extraProperties(json, ["description", "name", "trino_type"]),
      description: json["description"],
      name: json["name"],
      trinoType: json["trino_type"],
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

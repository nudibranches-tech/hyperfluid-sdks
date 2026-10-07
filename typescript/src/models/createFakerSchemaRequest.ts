// this file is @generated
import { extraProperties } from "../json.js";

export interface CreateFakerSchemaRequest {
  description: string;
  name: string;
}

/** Converts `CreateFakerSchemaRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const CreateFakerSchemaRequestSerializer = {
  parse(json: any): CreateFakerSchemaRequest {
    return {
      ...extraProperties(json, ["description", "name"]),
      description: json["description"],
      name: json["name"],
    };
  },

  serialize(value: CreateFakerSchemaRequest): any {
    return {
      ...extraProperties(value, ["description", "name"]),
      description: value.description,
      name: value.name,
    };
  },
};

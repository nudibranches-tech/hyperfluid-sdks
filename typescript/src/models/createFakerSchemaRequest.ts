// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";

export interface CreateFakerSchemaRequest {
  description: string;
  name: string;
}

/** Converts `CreateFakerSchemaRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const CreateFakerSchemaRequestSerializer = {
  parse(json: any, path = "$"): CreateFakerSchemaRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["description", "name"]),
      description: decodeString(json["description"], path, "description"),
      name: decodeString(json["name"], path, "name"),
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

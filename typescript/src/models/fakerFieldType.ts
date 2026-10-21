// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";

export interface FakerFieldType {
  category: string;
  description: string;
  fieldType: string;
  generator?: string | null | undefined;
  name: string;
}

/** Converts `FakerFieldType` values from (`parse`) and to (`serialize`) their JSON form. */
export const FakerFieldTypeSerializer = {
  parse(json: any, path = "$"): FakerFieldType {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "category",
        "description",
        "field_type",
        "generator",
        "name",
      ]),
      category: decodeString(json["category"], path, "category"),
      description: decodeString(json["description"], path, "description"),
      fieldType: decodeString(json["field_type"], path, "field_type"),
      generator:
        json["generator"] != null
          ? decodeString(json["generator"], path, "generator")
          : json["generator"],
      name: decodeString(json["name"], path, "name"),
    };
  },

  serialize(value: FakerFieldType): any {
    return {
      ...extraProperties(value, [
        "category",
        "description",
        "fieldType",
        "generator",
        "name",
      ]),
      category: value.category,
      description: value.description,
      field_type: value.fieldType,
      generator: value.generator,
      name: value.name,
    };
  },
};

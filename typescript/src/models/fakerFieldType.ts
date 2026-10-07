// this file is @generated
import { extraProperties } from "../json.js";

export interface FakerFieldType {
  category: string;
  description: string;
  fieldType: string;
  generator?: string | null | undefined;
  name: string;
}

/** Converts `FakerFieldType` values from (`parse`) and to (`serialize`) their JSON form. */
export const FakerFieldTypeSerializer = {
  parse(json: any): FakerFieldType {
    return {
      ...extraProperties(json, [
        "category",
        "description",
        "field_type",
        "generator",
        "name",
      ]),
      category: json["category"],
      description: json["description"],
      fieldType: json["field_type"],
      generator: json["generator"],
      name: json["name"],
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

// this file is @generated
import { extraProperties } from "../json.js";

export interface TemplateFakerField {
  fieldType: string;
  generator?: string | null | undefined;
  name: string;
  typeName: string;
}

/** Converts `TemplateFakerField` values from (`parse`) and to (`serialize`) their JSON form. */
export const TemplateFakerFieldSerializer = {
  parse(json: any): TemplateFakerField {
    return {
      ...extraProperties(json, ["field_type", "generator", "name", "type_name"]),
      fieldType: json["field_type"],
      generator: json["generator"],
      name: json["name"],
      typeName: json["type_name"],
    };
  },

  serialize(value: TemplateFakerField): any {
    return {
      ...extraProperties(value, ["fieldType", "generator", "name", "typeName"]),
      field_type: value.fieldType,
      generator: value.generator,
      name: value.name,
      type_name: value.typeName,
    };
  },
};

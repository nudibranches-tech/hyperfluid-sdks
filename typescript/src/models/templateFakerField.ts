// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";

export interface TemplateFakerField {
  fieldType: string;
  generator?: string | null | undefined;
  name: string;
  typeName: string;
}

/** Converts `TemplateFakerField` values from (`parse`) and to (`serialize`) their JSON form. */
export const TemplateFakerFieldSerializer = {
  parse(json: any, path = "$"): TemplateFakerField {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["field_type", "generator", "name", "type_name"]),
      fieldType: decodeString(json["field_type"], path, "field_type"),
      generator:
        json["generator"] != null
          ? decodeString(json["generator"], path, "generator")
          : json["generator"],
      name: decodeString(json["name"], path, "name"),
      typeName: decodeString(json["type_name"], path, "type_name"),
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

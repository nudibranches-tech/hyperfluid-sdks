// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type FakerTableFieldOptions,
  FakerTableFieldOptionsSerializer,
} from "./fakerTableFieldOptions.js";

export interface FakerTableFields {
  fieldType: string;
  generator?: string | null | undefined;
  name: string;
  options?: FakerTableFieldOptions | null | undefined;
}

/** Converts `FakerTableFields` values from (`parse`) and to (`serialize`) their JSON form. */
export const FakerTableFieldsSerializer = {
  parse(json: any, path = "$"): FakerTableFields {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["field_type", "generator", "name", "options"]),
      fieldType: decodeString(json["field_type"], path, "field_type"),
      generator:
        json["generator"] != null
          ? decodeString(json["generator"], path, "generator")
          : json["generator"],
      name: decodeString(json["name"], path, "name"),
      options:
        json["options"] != null
          ? FakerTableFieldOptionsSerializer.parse(
              json["options"],
              decodePath(path, "options")
            )
          : json["options"],
    };
  },

  serialize(value: FakerTableFields): any {
    return {
      ...extraProperties(value, ["fieldType", "generator", "name", "options"]),
      field_type: value.fieldType,
      generator: value.generator,
      name: value.name,
      options:
        value.options != null
          ? FakerTableFieldOptionsSerializer.serialize(value.options)
          : value.options,
    };
  },
};

// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type TemplateFakerField,
  TemplateFakerFieldSerializer,
} from "./templateFakerField.js";

export interface FakerTableTemplate {
  fields: TemplateFakerField[];
  name: string;
}

/** Converts `FakerTableTemplate` values from (`parse`) and to (`serialize`) their JSON form. */
export const FakerTableTemplateSerializer = {
  parse(json: any, path = "$"): FakerTableTemplate {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["fields", "name"]),
      fields: decodeList(
        json["fields"],
        path,
        "fields",
        (item: any, p: string, i: number) =>
          TemplateFakerFieldSerializer.parse(item, decodePath(p, i))
      ),
      name: decodeString(json["name"], path, "name"),
    };
  },

  serialize(value: FakerTableTemplate): any {
    return {
      ...extraProperties(value, ["fields", "name"]),
      fields: value.fields.map((item: any) =>
        TemplateFakerFieldSerializer.serialize(item)
      ),
      name: value.name,
    };
  },
};

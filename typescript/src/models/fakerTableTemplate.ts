// this file is @generated
import { extraProperties } from "../json.js";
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
  parse(json: any): FakerTableTemplate {
    return {
      ...extraProperties(json, ["fields", "name"]),
      fields: json["fields"].map((item: any) => TemplateFakerFieldSerializer.parse(item)),
      name: json["name"],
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

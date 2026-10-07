// this file is @generated
import { extraProperties } from "../json.js";
import { type FakerFieldType, FakerFieldTypeSerializer } from "./fakerFieldType.js";
import {
  type FakerTableTemplate,
  FakerTableTemplateSerializer,
} from "./fakerTableTemplate.js";

export interface GetFakerFieldTypesResponse {
  data: FakerFieldType[];
  templates: FakerTableTemplate[];
}

/** Converts `GetFakerFieldTypesResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const GetFakerFieldTypesResponseSerializer = {
  parse(json: any): GetFakerFieldTypesResponse {
    return {
      ...extraProperties(json, ["data", "templates"]),
      data: json["data"].map((item: any) => FakerFieldTypeSerializer.parse(item)),
      templates: json["templates"].map((item: any) =>
        FakerTableTemplateSerializer.parse(item)
      ),
    };
  },

  serialize(value: GetFakerFieldTypesResponse): any {
    return {
      ...extraProperties(value, ["data", "templates"]),
      data: value.data.map((item: any) => FakerFieldTypeSerializer.serialize(item)),
      templates: value.templates.map((item: any) =>
        FakerTableTemplateSerializer.serialize(item)
      ),
    };
  },
};

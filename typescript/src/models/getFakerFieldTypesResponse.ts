// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodePath } from "../decode.js";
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
  parse(json: any, path = "$"): GetFakerFieldTypesResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["data", "templates"]),
      data: decodeList(json["data"], path, "data", (item: any, p: string, i: number) =>
        FakerFieldTypeSerializer.parse(item, decodePath(p, i))
      ),
      templates: decodeList(
        json["templates"],
        path,
        "templates",
        (item: any, p: string, i: number) =>
          FakerTableTemplateSerializer.parse(item, decodePath(p, i))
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

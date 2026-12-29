// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodePath } from "../decode.js";
import {
  type AlertRuleTemplateDto,
  AlertRuleTemplateDtoSerializer,
} from "./alertRuleTemplateDto.js";

export interface AlertRuleTemplatesResponse {
  templates: AlertRuleTemplateDto[];
}

/** Converts `AlertRuleTemplatesResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const AlertRuleTemplatesResponseSerializer = {
  parse(json: any, path = "$"): AlertRuleTemplatesResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["templates"]),
      templates: decodeList(
        json["templates"],
        path,
        "templates",
        (item: any, p: string, i: number) =>
          AlertRuleTemplateDtoSerializer.parse(item, decodePath(p, i))
      ),
    };
  },

  serialize(value: AlertRuleTemplatesResponse): any {
    return {
      ...extraProperties(value, ["templates"]),
      templates: value.templates.map((item: any) =>
        AlertRuleTemplateDtoSerializer.serialize(item)
      ),
    };
  },
};

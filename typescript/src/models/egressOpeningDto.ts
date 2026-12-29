// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeList,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import {
  type EgressOpeningSourceDto,
  EgressOpeningSourceDtoSerializer,
} from "./egressOpeningSourceDto.js";
import { type EgressRuleDto, EgressRuleDtoSerializer } from "./egressRuleDto.js";
/** Destinations the platform opened for this organization. */
export interface EgressOpeningDto {
  description?: string | null | undefined;
  platformRule: string;
  required: boolean;
  rules: EgressRuleDto[];
  source: EgressOpeningSourceDto | (string & {});
}

/** Converts `EgressOpeningDto` values from (`parse`) and to (`serialize`) their JSON form. */
export const EgressOpeningDtoSerializer = {
  parse(json: any, path = "$"): EgressOpeningDto {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "description",
        "platform_rule",
        "required",
        "rules",
        "source",
      ]),
      description:
        json["description"] != null
          ? decodeString(json["description"], path, "description")
          : json["description"],
      platformRule: decodeString(json["platform_rule"], path, "platform_rule"),
      required: decodeBoolean(json["required"], path, "required"),
      rules: decodeList(json["rules"], path, "rules", (item: any, p: string, i: number) =>
        EgressRuleDtoSerializer.parse(item, decodePath(p, i))
      ),
      source: EgressOpeningSourceDtoSerializer.parse(
        json["source"],
        decodePath(path, "source")
      ),
    };
  },

  serialize(value: EgressOpeningDto): any {
    return {
      ...extraProperties(value, [
        "description",
        "platformRule",
        "required",
        "rules",
        "source",
      ]),
      description: value.description,
      platform_rule: value.platformRule,
      required: value.required,
      rules: value.rules.map((item: any) => EgressRuleDtoSerializer.serialize(item)),
      source: EgressOpeningSourceDtoSerializer.serialize(value.source),
    };
  },
};

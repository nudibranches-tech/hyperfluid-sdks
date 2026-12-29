// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeList,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import { type EgressRuleDto, EgressRuleDtoSerializer } from "./egressRuleDto.js";

export interface EgressOfferDto {
  applied: boolean;
  description?: string | null | undefined;
  platformRule: string;
  rules: EgressRuleDto[];
}

/** Converts `EgressOfferDto` values from (`parse`) and to (`serialize`) their JSON form. */
export const EgressOfferDtoSerializer = {
  parse(json: any, path = "$"): EgressOfferDto {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["applied", "description", "platform_rule", "rules"]),
      applied: decodeBoolean(json["applied"], path, "applied"),
      description:
        json["description"] != null
          ? decodeString(json["description"], path, "description")
          : json["description"],
      platformRule: decodeString(json["platform_rule"], path, "platform_rule"),
      rules: decodeList(json["rules"], path, "rules", (item: any, p: string, i: number) =>
        EgressRuleDtoSerializer.parse(item, decodePath(p, i))
      ),
    };
  },

  serialize(value: EgressOfferDto): any {
    return {
      ...extraProperties(value, ["applied", "description", "platformRule", "rules"]),
      applied: value.applied,
      description: value.description,
      platform_rule: value.platformRule,
      rules: value.rules.map((item: any) => EgressRuleDtoSerializer.serialize(item)),
    };
  },
};

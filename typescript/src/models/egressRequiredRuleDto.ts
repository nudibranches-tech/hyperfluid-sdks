// this file is @generated
import { extraProperties } from "../json.js";
import { decodeList, decodeObject, decodePath, decodeString } from "../decode.js";
import { type EgressRuleDto, EgressRuleDtoSerializer } from "./egressRuleDto.js";
/** Destinations the platform requires on every workload of the organization. */
export interface EgressRequiredRuleDto {
  description?: string | null | undefined;
  platformRule: string;
  rules: EgressRuleDto[];
}

/** Converts `EgressRequiredRuleDto` values from (`parse`) and to (`serialize`) their JSON form. */
export const EgressRequiredRuleDtoSerializer = {
  parse(json: any, path = "$"): EgressRequiredRuleDto {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["description", "platform_rule", "rules"]),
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

  serialize(value: EgressRequiredRuleDto): any {
    return {
      ...extraProperties(value, ["description", "platformRule", "rules"]),
      description: value.description,
      platform_rule: value.platformRule,
      rules: value.rules.map((item: any) => EgressRuleDtoSerializer.serialize(item)),
    };
  },
};

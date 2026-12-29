// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeObject, decodePath } from "../decode.js";
import { type EgressRuleDto, EgressRuleDtoSerializer } from "./egressRuleDto.js";

export interface HarborEgressEntryDto {
  applied?: boolean | null | undefined;
  rule: EgressRuleDto;
}

/** Converts `HarborEgressEntryDto` values from (`parse`) and to (`serialize`) their JSON form. */
export const HarborEgressEntryDtoSerializer = {
  parse(json: any, path = "$"): HarborEgressEntryDto {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["applied", "rule"]),
      applied:
        json["applied"] != null
          ? decodeBoolean(json["applied"], path, "applied")
          : json["applied"],
      rule: EgressRuleDtoSerializer.parse(json["rule"], decodePath(path, "rule")),
    };
  },

  serialize(value: HarborEgressEntryDto): any {
    return {
      ...extraProperties(value, ["applied", "rule"]),
      applied: value.applied,
      rule: EgressRuleDtoSerializer.serialize(value.rule),
    };
  },
};

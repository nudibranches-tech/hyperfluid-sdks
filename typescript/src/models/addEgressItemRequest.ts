// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeObject, decodePath } from "../decode.js";
import { type EgressRuleDto, EgressRuleDtoSerializer } from "./egressRuleDto.js";

export interface AddEgressItemRequest {
  accept?: boolean | null | undefined;
  rule: EgressRuleDto;
}

/** Converts `AddEgressItemRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const AddEgressItemRequestSerializer = {
  parse(json: any, path = "$"): AddEgressItemRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["accept", "rule"]),
      accept:
        json["accept"] != null
          ? decodeBoolean(json["accept"], path, "accept")
          : json["accept"],
      rule: EgressRuleDtoSerializer.parse(json["rule"], decodePath(path, "rule")),
    };
  },

  serialize(value: AddEgressItemRequest): any {
    return {
      ...extraProperties(value, ["accept", "rule"]),
      accept: value.accept,
      rule: EgressRuleDtoSerializer.serialize(value.rule),
    };
  },
};

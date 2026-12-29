// this file is @generated
import { decodeString } from "../decode.js";

export const EgressLevelSourceDto = {
  Platform: "platform",
  PlatformRuleReference: "platform_rule_reference",
  OrganizationEntry: "organization_entry",
  Environment: "environment",
} as const;
export type EgressLevelSourceDto =
  (typeof EgressLevelSourceDto)[keyof typeof EgressLevelSourceDto];

/** Converts `EgressLevelSourceDto` values from (`parse`) and to (`serialize`) their JSON form. */
export const EgressLevelSourceDtoSerializer = {
  parse(json: any, path = "$"): EgressLevelSourceDto {
    return decodeString(json, path) as EgressLevelSourceDto;
  },

  serialize(value: EgressLevelSourceDto | (string & {})): any {
    return value;
  },
};

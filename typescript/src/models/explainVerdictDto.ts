// this file is @generated
import { decodeString } from "../decode.js";

export const ExplainVerdictDto = {
  Allowed: "allowed",
  NotInEnvironment: "not_in_environment",
  NotAllowedByOrganization: "not_allowed_by_organization",
  NotOfferedByPlatform: "not_offered_by_platform",
} as const;
export type ExplainVerdictDto =
  (typeof ExplainVerdictDto)[keyof typeof ExplainVerdictDto];

/** Converts `ExplainVerdictDto` values from (`parse`) and to (`serialize`) their JSON form. */
export const ExplainVerdictDtoSerializer = {
  parse(json: any, path = "$"): ExplainVerdictDto {
    return decodeString(json, path) as ExplainVerdictDto;
  },

  serialize(value: ExplainVerdictDto | (string & {})): any {
    return value;
  },
};

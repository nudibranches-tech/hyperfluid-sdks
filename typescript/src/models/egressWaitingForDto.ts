// this file is @generated
import { decodeString } from "../decode.js";

export const EgressWaitingForDto = {
  OrganizationReviewers: "organization_reviewers",
  Cockpit: "cockpit",
} as const;
export type EgressWaitingForDto =
  (typeof EgressWaitingForDto)[keyof typeof EgressWaitingForDto];

/** Converts `EgressWaitingForDto` values from (`parse`) and to (`serialize`) their JSON form. */
export const EgressWaitingForDtoSerializer = {
  parse(json: any, path = "$"): EgressWaitingForDto {
    return decodeString(json, path) as EgressWaitingForDto;
  },

  serialize(value: EgressWaitingForDto | (string & {})): any {
    return value;
  },
};

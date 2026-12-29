// this file is @generated
import { decodeString } from "../decode.js";

export const ReviewStatusFilterDto = {
  Proposed: "proposed",
  Refused: "refused",
  Escalated: "escalated",
} as const;
export type ReviewStatusFilterDto =
  (typeof ReviewStatusFilterDto)[keyof typeof ReviewStatusFilterDto];

/** Converts `ReviewStatusFilterDto` values from (`parse`) and to (`serialize`) their JSON form. */
export const ReviewStatusFilterDtoSerializer = {
  parse(json: any, path = "$"): ReviewStatusFilterDto {
    return decodeString(json, path) as ReviewStatusFilterDto;
  },

  serialize(value: ReviewStatusFilterDto | (string & {})): any {
    return value;
  },
};

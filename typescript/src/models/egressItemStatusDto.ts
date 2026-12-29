// this file is @generated
import { decodeString } from "../decode.js";

export const EgressItemStatusDto = {
  Accepted: "accepted",
  Proposed: "proposed",
  Refused: "refused",
  Expired: "expired",
} as const;
export type EgressItemStatusDto =
  (typeof EgressItemStatusDto)[keyof typeof EgressItemStatusDto];

/** Converts `EgressItemStatusDto` values from (`parse`) and to (`serialize`) their JSON form. */
export const EgressItemStatusDtoSerializer = {
  parse(json: any, path = "$"): EgressItemStatusDto {
    return decodeString(json, path) as EgressItemStatusDto;
  },

  serialize(value: EgressItemStatusDto | (string & {})): any {
    return value;
  },
};

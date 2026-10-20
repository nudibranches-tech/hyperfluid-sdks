// this file is @generated
import { decodeString } from "../decode.js";

export const EgressVerdictDto = {
  Forwarded: "forwarded",
  Dropped: "dropped",
} as const;
export type EgressVerdictDto =
  | (typeof EgressVerdictDto)[keyof typeof EgressVerdictDto]
  | (string & {});

/** Converts `EgressVerdictDto` values from (`parse`) and to (`serialize`) their JSON form. */
export const EgressVerdictDtoSerializer = {
  parse(json: any, path = "$"): EgressVerdictDto {
    return decodeString(json, path);
  },

  serialize(value: EgressVerdictDto): any {
    return value;
  },
};

// this file is @generated
import { decodeString } from "../decode.js";

export const EgressModeDto = {
  Off: "Off",
  Audit: "Audit",
  Enforced: "Enforced",
} as const;
export type EgressModeDto = (typeof EgressModeDto)[keyof typeof EgressModeDto];

/** Converts `EgressModeDto` values from (`parse`) and to (`serialize`) their JSON form. */
export const EgressModeDtoSerializer = {
  parse(json: any, path = "$"): EgressModeDto {
    return decodeString(json, path) as EgressModeDto;
  },

  serialize(value: EgressModeDto | (string & {})): any {
    return value;
  },
};

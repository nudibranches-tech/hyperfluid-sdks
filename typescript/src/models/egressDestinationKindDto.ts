// this file is @generated
import { decodeString } from "../decode.js";

export const EgressDestinationKindDto = {
  Fqdn: "fqdn",
  Pod: "pod",
  Identity: "identity",
} as const;
export type EgressDestinationKindDto =
  (typeof EgressDestinationKindDto)[keyof typeof EgressDestinationKindDto];

/** Converts `EgressDestinationKindDto` values from (`parse`) and to (`serialize`) their JSON form. */
export const EgressDestinationKindDtoSerializer = {
  parse(json: any, path = "$"): EgressDestinationKindDto {
    return decodeString(json, path) as EgressDestinationKindDto;
  },

  serialize(value: EgressDestinationKindDto | (string & {})): any {
    return value;
  },
};

// this file is @generated
import { decodeString } from "../decode.js";

export const EgressDestinationKindDto = {
  Fqdn: "fqdn",
  Pod: "pod",
  Identity: "identity",
} as const;
export type EgressDestinationKindDto =
  | (typeof EgressDestinationKindDto)[keyof typeof EgressDestinationKindDto]
  | (string & {});

/** Converts `EgressDestinationKindDto` values from (`parse`) and to (`serialize`) their JSON form. */
export const EgressDestinationKindDtoSerializer = {
  parse(json: any, path = "$"): EgressDestinationKindDto {
    return decodeString(json, path);
  },

  serialize(value: EgressDestinationKindDto): any {
    return value;
  },
};

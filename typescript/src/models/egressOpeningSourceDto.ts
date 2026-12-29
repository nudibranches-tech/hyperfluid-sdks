// this file is @generated
import { decodeString } from "../decode.js";

export const EgressOpeningSourceDto = {
  StorageBackend: "storage_backend",
  Escalation: "escalation",
  Other: "other",
} as const;
export type EgressOpeningSourceDto =
  (typeof EgressOpeningSourceDto)[keyof typeof EgressOpeningSourceDto];

/** Converts `EgressOpeningSourceDto` values from (`parse`) and to (`serialize`) their JSON form. */
export const EgressOpeningSourceDtoSerializer = {
  parse(json: any, path = "$"): EgressOpeningSourceDto {
    return decodeString(json, path) as EgressOpeningSourceDto;
  },

  serialize(value: EgressOpeningSourceDto | (string & {})): any {
    return value;
  },
};

// this file is @generated
import { decodeString } from "../decode.js";

export const DomainVerificationStateDto = {
  Pending: "pending",
  Verified: "verified",
} as const;
export type DomainVerificationStateDto =
  (typeof DomainVerificationStateDto)[keyof typeof DomainVerificationStateDto];

/** Converts `DomainVerificationStateDto` values from (`parse`) and to (`serialize`) their JSON form. */
export const DomainVerificationStateDtoSerializer = {
  parse(json: any, path = "$"): DomainVerificationStateDto {
    return decodeString(json, path) as DomainVerificationStateDto;
  },

  serialize(value: DomainVerificationStateDto | (string & {})): any {
    return value;
  },
};

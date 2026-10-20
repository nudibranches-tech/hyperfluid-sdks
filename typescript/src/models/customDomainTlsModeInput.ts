// this file is @generated
import { decodeString } from "../decode.js";

export const CustomDomainTlsModeInput = {
  Acme: "acme",
  Secret: "secret",
} as const;
export type CustomDomainTlsModeInput =
  | (typeof CustomDomainTlsModeInput)[keyof typeof CustomDomainTlsModeInput]
  | (string & {});

/** Converts `CustomDomainTlsModeInput` values from (`parse`) and to (`serialize`) their JSON form. */
export const CustomDomainTlsModeInputSerializer = {
  parse(json: any, path = "$"): CustomDomainTlsModeInput {
    return decodeString(json, path);
  },

  serialize(value: CustomDomainTlsModeInput): any {
    return value;
  },
};

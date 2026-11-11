// this file is @generated
import { decodeString } from "../decode.js";

export const SamlNameIdFormat = {
  Persistent: "persistent",
  Transient: "transient",
  EmailAddress: "emailAddress",
  Unspecified: "unspecified",
} as const;
export type SamlNameIdFormat = (typeof SamlNameIdFormat)[keyof typeof SamlNameIdFormat];

/** Converts `SamlNameIdFormat` values from (`parse`) and to (`serialize`) their JSON form. */
export const SamlNameIdFormatSerializer = {
  parse(json: any, path = "$"): SamlNameIdFormat {
    return decodeString(json, path) as SamlNameIdFormat;
  },

  serialize(value: SamlNameIdFormat | (string & {})): any {
    return value;
  },
};

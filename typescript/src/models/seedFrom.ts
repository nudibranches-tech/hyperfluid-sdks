// this file is @generated
import { decodeString } from "../decode.js";
/** The Spec a new product starts from, written to its repository as the first commit. */
export const SeedFrom = {
  Empty: "empty",
  Example: "example",
} as const;
export type SeedFrom = (typeof SeedFrom)[keyof typeof SeedFrom];

/** Converts `SeedFrom` values from (`parse`) and to (`serialize`) their JSON form. */
export const SeedFromSerializer = {
  parse(json: any, path = "$"): SeedFrom {
    return decodeString(json, path) as SeedFrom;
  },

  serialize(value: SeedFrom | (string & {})): any {
    return value;
  },
};

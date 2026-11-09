// this file is @generated
import { decodeString } from "../decode.js";
/** Sensitivity level for data classification */
export const SensitivityLevel = {
  Public: "public",
  Internal: "internal",
  Confidential: "confidential",
  Restricted: "restricted",
} as const;
export type SensitivityLevel = (typeof SensitivityLevel)[keyof typeof SensitivityLevel];

/** Converts `SensitivityLevel` values from (`parse`) and to (`serialize`) their JSON form. */
export const SensitivityLevelSerializer = {
  parse(json: any, path = "$"): SensitivityLevel {
    return decodeString(json, path) as SensitivityLevel;
  },

  serialize(value: SensitivityLevel | (string & {})): any {
    return value;
  },
};

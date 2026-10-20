// this file is @generated
import { decodeString } from "../decode.js";
/** Sensitivity level for data classification */
export const SensitivityLevel = {
  Public: "public",
  Internal: "internal",
  Confidential: "confidential",
  Restricted: "restricted",
} as const;
export type SensitivityLevel =
  | (typeof SensitivityLevel)[keyof typeof SensitivityLevel]
  | (string & {});

/** Converts `SensitivityLevel` values from (`parse`) and to (`serialize`) their JSON form. */
export const SensitivityLevelSerializer = {
  parse(json: any, path = "$"): SensitivityLevel {
    return decodeString(json, path);
  },

  serialize(value: SensitivityLevel): any {
    return value;
  },
};

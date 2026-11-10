// this file is @generated
import { decodeString } from "../decode.js";
/**
 * Published as `CvePolicyPreset`: the dev-workstation agent permissions
 * already own the `PolicyPreset` schema name in the external document.
 */
export const CvePolicyPreset = {
  Observer: "observer",
  Standard: "standard",
  Strict: "strict",
  Sovereign: "sovereign",
} as const;
export type CvePolicyPreset = (typeof CvePolicyPreset)[keyof typeof CvePolicyPreset];

/** Converts `CvePolicyPreset` values from (`parse`) and to (`serialize`) their JSON form. */
export const CvePolicyPresetSerializer = {
  parse(json: any, path = "$"): CvePolicyPreset {
    return decodeString(json, path) as CvePolicyPreset;
  },

  serialize(value: CvePolicyPreset | (string & {})): any {
    return value;
  },
};

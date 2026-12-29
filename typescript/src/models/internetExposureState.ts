// this file is @generated
import { decodeString } from "../decode.js";
/**
 * Where a Data Dock's Trino stands between the exposure its spec asks for and
 * the one the platform has actually enforced.
 */
export const InternetExposureState = {
  Exposed: "exposed",
  Private: "private",
  Publishing: "publishing",
  Removing: "removing",
} as const;
export type InternetExposureState =
  (typeof InternetExposureState)[keyof typeof InternetExposureState];

/** Converts `InternetExposureState` values from (`parse`) and to (`serialize`) their JSON form. */
export const InternetExposureStateSerializer = {
  parse(json: any, path = "$"): InternetExposureState {
    return decodeString(json, path) as InternetExposureState;
  },

  serialize(value: InternetExposureState | (string & {})): any {
    return value;
  },
};

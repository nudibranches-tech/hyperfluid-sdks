// this file is @generated
import { decodeString } from "../decode.js";
/** A named rung's identity in the catalog. */
export const RunnerFlavorName = {
  S: "s",
  M: "m",
  L: "l",
  Xl: "xl",
  C2: "c2",
  C3: "c3",
  C4: "c4",
  C8: "c8",
} as const;
export type RunnerFlavorName = (typeof RunnerFlavorName)[keyof typeof RunnerFlavorName];

/** Converts `RunnerFlavorName` values from (`parse`) and to (`serialize`) their JSON form. */
export const RunnerFlavorNameSerializer = {
  parse(json: any, path = "$"): RunnerFlavorName {
    return decodeString(json, path) as RunnerFlavorName;
  },

  serialize(value: RunnerFlavorName | (string & {})): any {
    return value;
  },
};

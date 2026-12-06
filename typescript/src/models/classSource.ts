// this file is @generated
import { decodeString } from "../decode.js";
/** Whose rule gives the organization its class on a model. */
export const ClassSource = {
  Policy: "policy",
  Default: "default",
} as const;
export type ClassSource = (typeof ClassSource)[keyof typeof ClassSource];

/** Converts `ClassSource` values from (`parse`) and to (`serialize`) their JSON form. */
export const ClassSourceSerializer = {
  parse(json: any, path = "$"): ClassSource {
    return decodeString(json, path) as ClassSource;
  },

  serialize(value: ClassSource | (string & {})): any {
    return value;
  },
};

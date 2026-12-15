// this file is @generated
import { decodeString } from "../decode.js";

export const EdgeType = {
  Provides: "provides",
  Uses: "uses",
  StoresIn: "stores_in",
} as const;
export type EdgeType = (typeof EdgeType)[keyof typeof EdgeType];

/** Converts `EdgeType` values from (`parse`) and to (`serialize`) their JSON form. */
export const EdgeTypeSerializer = {
  parse(json: any, path = "$"): EdgeType {
    return decodeString(json, path) as EdgeType;
  },

  serialize(value: EdgeType | (string & {})): any {
    return value;
  },
};

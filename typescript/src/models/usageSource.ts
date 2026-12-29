// this file is @generated
import { decodeString } from "../decode.js";
/** Which store backs a consumption read. */
export const UsageSource = {
  Realtime: "realtime",
  History: "history",
} as const;
export type UsageSource = (typeof UsageSource)[keyof typeof UsageSource];

/** Converts `UsageSource` values from (`parse`) and to (`serialize`) their JSON form. */
export const UsageSourceSerializer = {
  parse(json: any, path = "$"): UsageSource {
    return decodeString(json, path) as UsageSource;
  },

  serialize(value: UsageSource | (string & {})): any {
    return value;
  },
};

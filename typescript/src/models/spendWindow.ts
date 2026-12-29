// this file is @generated
import { decodeString } from "../decode.js";
/** What a ceiling is measured over. */
export const SpendWindow = {
  Rolling4h: "rolling4h",
  Daily: "daily",
  Weekly: "weekly",
  Monthly: "monthly",
} as const;
export type SpendWindow = (typeof SpendWindow)[keyof typeof SpendWindow];

/** Converts `SpendWindow` values from (`parse`) and to (`serialize`) their JSON form. */
export const SpendWindowSerializer = {
  parse(json: any, path = "$"): SpendWindow {
    return decodeString(json, path) as SpendWindow;
  },

  serialize(value: SpendWindow | (string & {})): any {
    return value;
  },
};

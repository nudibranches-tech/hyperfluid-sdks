// this file is @generated
import { decodeString } from "../decode.js";
/** Why a file's text is not shown. */
export const CodeUnreadable = {
  Binary: "binary",
  TooLarge: "too_large",
} as const;
export type CodeUnreadable = (typeof CodeUnreadable)[keyof typeof CodeUnreadable];

/** Converts `CodeUnreadable` values from (`parse`) and to (`serialize`) their JSON form. */
export const CodeUnreadableSerializer = {
  parse(json: any, path = "$"): CodeUnreadable {
    return decodeString(json, path) as CodeUnreadable;
  },

  serialize(value: CodeUnreadable | (string & {})): any {
    return value;
  },
};

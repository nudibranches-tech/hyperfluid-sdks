// this file is @generated
import { decodeString } from "../decode.js";

export const CodeSessionScope = {
  Mine: "mine",
  Shared: "shared",
  All: "all",
} as const;
export type CodeSessionScope = (typeof CodeSessionScope)[keyof typeof CodeSessionScope];

/** Converts `CodeSessionScope` values from (`parse`) and to (`serialize`) their JSON form. */
export const CodeSessionScopeSerializer = {
  parse(json: any, path = "$"): CodeSessionScope {
    return decodeString(json, path) as CodeSessionScope;
  },

  serialize(value: CodeSessionScope | (string & {})): any {
    return value;
  },
};

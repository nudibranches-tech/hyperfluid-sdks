// this file is @generated
import { decodeString } from "../decode.js";

export const CodeSecretScopeDto = {
  Organization: "organization",
  Owner: "owner",
  Console: "console",
} as const;
export type CodeSecretScopeDto =
  (typeof CodeSecretScopeDto)[keyof typeof CodeSecretScopeDto];

/** Converts `CodeSecretScopeDto` values from (`parse`) and to (`serialize`) their JSON form. */
export const CodeSecretScopeDtoSerializer = {
  parse(json: any, path = "$"): CodeSecretScopeDto {
    return decodeString(json, path) as CodeSecretScopeDto;
  },

  serialize(value: CodeSecretScopeDto | (string & {})): any {
    return value;
  },
};

// this file is @generated
import { decodeString } from "../decode.js";

export const CodeSandboxSizeDto = {
  Small: "small",
  Medium: "medium",
  Large: "large",
} as const;
export type CodeSandboxSizeDto =
  (typeof CodeSandboxSizeDto)[keyof typeof CodeSandboxSizeDto];

/** Converts `CodeSandboxSizeDto` values from (`parse`) and to (`serialize`) their JSON form. */
export const CodeSandboxSizeDtoSerializer = {
  parse(json: any, path = "$"): CodeSandboxSizeDto {
    return decodeString(json, path) as CodeSandboxSizeDto;
  },

  serialize(value: CodeSandboxSizeDto | (string & {})): any {
    return value;
  },
};

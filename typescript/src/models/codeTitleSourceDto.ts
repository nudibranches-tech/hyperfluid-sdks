// this file is @generated
import { decodeString } from "../decode.js";
/** Where a session's title comes from. */
export const CodeTitleSourceDto = {
  Auto: "auto",
  Agent: "agent",
  User: "user",
} as const;
export type CodeTitleSourceDto =
  (typeof CodeTitleSourceDto)[keyof typeof CodeTitleSourceDto];

/** Converts `CodeTitleSourceDto` values from (`parse`) and to (`serialize`) their JSON form. */
export const CodeTitleSourceDtoSerializer = {
  parse(json: any, path = "$"): CodeTitleSourceDto {
    return decodeString(json, path) as CodeTitleSourceDto;
  },

  serialize(value: CodeTitleSourceDto | (string & {})): any {
    return value;
  },
};

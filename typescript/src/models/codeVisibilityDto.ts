// this file is @generated
import { decodeString } from "../decode.js";

export const CodeVisibilityDto = {
  Private: "private",
  TeamView: "team_view",
} as const;
export type CodeVisibilityDto =
  (typeof CodeVisibilityDto)[keyof typeof CodeVisibilityDto];

/** Converts `CodeVisibilityDto` values from (`parse`) and to (`serialize`) their JSON form. */
export const CodeVisibilityDtoSerializer = {
  parse(json: any, path = "$"): CodeVisibilityDto {
    return decodeString(json, path) as CodeVisibilityDto;
  },

  serialize(value: CodeVisibilityDto | (string & {})): any {
    return value;
  },
};

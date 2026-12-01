// this file is @generated
import { decodeString } from "../decode.js";
/** What the agent does without asking the owner. */
export const CodePermissionModeDto = {
  Auto: "auto",
  Ask: "ask",
} as const;
export type CodePermissionModeDto =
  (typeof CodePermissionModeDto)[keyof typeof CodePermissionModeDto];

/** Converts `CodePermissionModeDto` values from (`parse`) and to (`serialize`) their JSON form. */
export const CodePermissionModeDtoSerializer = {
  parse(json: any, path = "$"): CodePermissionModeDto {
    return decodeString(json, path) as CodePermissionModeDto;
  },

  serialize(value: CodePermissionModeDto | (string & {})): any {
    return value;
  },
};

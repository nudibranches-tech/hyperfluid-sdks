// this file is @generated
import { decodeString } from "../decode.js";

export const CodeSetupStateDto = {
  Pending: "pending",
  Running: "running",
  Succeeded: "succeeded",
  Failed: "failed",
} as const;
export type CodeSetupStateDto =
  (typeof CodeSetupStateDto)[keyof typeof CodeSetupStateDto];

/** Converts `CodeSetupStateDto` values from (`parse`) and to (`serialize`) their JSON form. */
export const CodeSetupStateDtoSerializer = {
  parse(json: any, path = "$"): CodeSetupStateDto {
    return decodeString(json, path) as CodeSetupStateDto;
  },

  serialize(value: CodeSetupStateDto | (string & {})): any {
    return value;
  },
};

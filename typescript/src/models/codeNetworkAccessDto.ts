// this file is @generated
import { decodeString } from "../decode.js";

export const CodeNetworkAccessDto = {
  None: "none",
  Limited: "limited",
} as const;
export type CodeNetworkAccessDto =
  (typeof CodeNetworkAccessDto)[keyof typeof CodeNetworkAccessDto];

/** Converts `CodeNetworkAccessDto` values from (`parse`) and to (`serialize`) their JSON form. */
export const CodeNetworkAccessDtoSerializer = {
  parse(json: any, path = "$"): CodeNetworkAccessDto {
    return decodeString(json, path) as CodeNetworkAccessDto;
  },

  serialize(value: CodeNetworkAccessDto | (string & {})): any {
    return value;
  },
};

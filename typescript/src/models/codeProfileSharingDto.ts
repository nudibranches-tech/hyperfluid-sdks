// this file is @generated
import { decodeString } from "../decode.js";

export const CodeProfileSharingDto = {
  Team: "team",
  Personal: "personal",
} as const;
export type CodeProfileSharingDto =
  (typeof CodeProfileSharingDto)[keyof typeof CodeProfileSharingDto];

/** Converts `CodeProfileSharingDto` values from (`parse`) and to (`serialize`) their JSON form. */
export const CodeProfileSharingDtoSerializer = {
  parse(json: any, path = "$"): CodeProfileSharingDto {
    return decodeString(json, path) as CodeProfileSharingDto;
  },

  serialize(value: CodeProfileSharingDto | (string & {})): any {
    return value;
  },
};

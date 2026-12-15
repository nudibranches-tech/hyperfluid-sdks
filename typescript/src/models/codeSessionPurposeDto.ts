// this file is @generated
import { decodeString } from "../decode.js";

export const CodeSessionPurposeDto = {
  General: "general",
  SecurityReview: "security_review",
  Automated: "automated",
} as const;
export type CodeSessionPurposeDto =
  (typeof CodeSessionPurposeDto)[keyof typeof CodeSessionPurposeDto];

/** Converts `CodeSessionPurposeDto` values from (`parse`) and to (`serialize`) their JSON form. */
export const CodeSessionPurposeDtoSerializer = {
  parse(json: any, path = "$"): CodeSessionPurposeDto {
    return decodeString(json, path) as CodeSessionPurposeDto;
  },

  serialize(value: CodeSessionPurposeDto | (string & {})): any {
    return value;
  },
};

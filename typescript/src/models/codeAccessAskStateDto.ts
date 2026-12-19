// this file is @generated
import { decodeString } from "../decode.js";

export const CodeAccessAskStateDto = {
  Pending: "pending",
  Granted: "granted",
  Denied: "denied",
  Cancelled: "cancelled",
  Revoked: "revoked",
} as const;
export type CodeAccessAskStateDto =
  (typeof CodeAccessAskStateDto)[keyof typeof CodeAccessAskStateDto];

/** Converts `CodeAccessAskStateDto` values from (`parse`) and to (`serialize`) their JSON form. */
export const CodeAccessAskStateDtoSerializer = {
  parse(json: any, path = "$"): CodeAccessAskStateDto {
    return decodeString(json, path) as CodeAccessAskStateDto;
  },

  serialize(value: CodeAccessAskStateDto | (string & {})): any {
    return value;
  },
};

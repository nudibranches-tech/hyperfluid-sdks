// this file is @generated
import { decodeString } from "../decode.js";
/** Who a session or a personal profile belongs to. */
export const CodePrincipalKindDto = {
  User: "user",
  ServiceAccount: "service_account",
} as const;
export type CodePrincipalKindDto =
  (typeof CodePrincipalKindDto)[keyof typeof CodePrincipalKindDto];

/** Converts `CodePrincipalKindDto` values from (`parse`) and to (`serialize`) their JSON form. */
export const CodePrincipalKindDtoSerializer = {
  parse(json: any, path = "$"): CodePrincipalKindDto {
    return decodeString(json, path) as CodePrincipalKindDto;
  },

  serialize(value: CodePrincipalKindDto | (string & {})): any {
    return value;
  },
};

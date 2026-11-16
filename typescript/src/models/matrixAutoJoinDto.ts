// this file is @generated
import { decodeString } from "../decode.js";
/** Which invitations the bot accepts. */
export const MatrixAutoJoinDto = {
  Allowlisted: "allowlisted",
  Invited: "invited",
  Never: "never",
} as const;
export type MatrixAutoJoinDto =
  (typeof MatrixAutoJoinDto)[keyof typeof MatrixAutoJoinDto];

/** Converts `MatrixAutoJoinDto` values from (`parse`) and to (`serialize`) their JSON form. */
export const MatrixAutoJoinDtoSerializer = {
  parse(json: any, path = "$"): MatrixAutoJoinDto {
    return decodeString(json, path) as MatrixAutoJoinDto;
  },

  serialize(value: MatrixAutoJoinDto | (string & {})): any {
    return value;
  },
};

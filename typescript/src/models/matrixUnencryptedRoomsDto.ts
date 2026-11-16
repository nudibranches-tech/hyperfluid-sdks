// this file is @generated
import { decodeString } from "../decode.js";
/** Whether the bot answers in unencrypted rooms. */
export const MatrixUnencryptedRoomsDto = {
  Never: "never",
  Allowlisted: "allowlisted",
  Any: "any",
} as const;
export type MatrixUnencryptedRoomsDto =
  (typeof MatrixUnencryptedRoomsDto)[keyof typeof MatrixUnencryptedRoomsDto];

/** Converts `MatrixUnencryptedRoomsDto` values from (`parse`) and to (`serialize`) their JSON form. */
export const MatrixUnencryptedRoomsDtoSerializer = {
  parse(json: any, path = "$"): MatrixUnencryptedRoomsDto {
    return decodeString(json, path) as MatrixUnencryptedRoomsDto;
  },

  serialize(value: MatrixUnencryptedRoomsDto | (string & {})): any {
    return value;
  },
};

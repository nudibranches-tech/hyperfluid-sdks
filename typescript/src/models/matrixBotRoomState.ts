// this file is @generated
import { decodeString } from "../decode.js";
/** Where the bot stands in one of its rooms. */
export const MatrixBotRoomState = {
  Joined: "joined",
  Invited: "invited",
  Missing: "missing",
  CannotPost: "cannot_post",
  Unknown: "unknown",
} as const;
export type MatrixBotRoomState =
  (typeof MatrixBotRoomState)[keyof typeof MatrixBotRoomState];

/** Converts `MatrixBotRoomState` values from (`parse`) and to (`serialize`) their JSON form. */
export const MatrixBotRoomStateSerializer = {
  parse(json: any, path = "$"): MatrixBotRoomState {
    return decodeString(json, path) as MatrixBotRoomState;
  },

  serialize(value: MatrixBotRoomState | (string & {})): any {
    return value;
  },
};

// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodePath, decodeString } from "../decode.js";
import {
  type MatrixBotRoomState,
  MatrixBotRoomStateSerializer,
} from "./matrixBotRoomState.js";

export interface MatrixBotRoomDto {
  roomId: string;
  state: MatrixBotRoomState | (string & {});
}

/** Converts `MatrixBotRoomDto` values from (`parse`) and to (`serialize`) their JSON form. */
export const MatrixBotRoomDtoSerializer = {
  parse(json: any, path = "$"): MatrixBotRoomDto {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["room_id", "state"]),
      roomId: decodeString(json["room_id"], path, "room_id"),
      state: MatrixBotRoomStateSerializer.parse(json["state"], decodePath(path, "state")),
    };
  },

  serialize(value: MatrixBotRoomDto): any {
    return {
      ...extraProperties(value, ["roomId", "state"]),
      room_id: value.roomId,
      state: MatrixBotRoomStateSerializer.serialize(value.state),
    };
  },
};

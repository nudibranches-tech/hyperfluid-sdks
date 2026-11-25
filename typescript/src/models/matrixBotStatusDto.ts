// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeDateTime,
  decodeList,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import { type MatrixBotPhase, MatrixBotPhaseSerializer } from "./matrixBotPhase.js";
import { type MatrixBotRoomDto, MatrixBotRoomDtoSerializer } from "./matrixBotRoomDto.js";
/** What the operator reports about the bot's notifier, read live from its custom resource. */
export interface MatrixBotStatusDto {
  /** The Matrix device the bot lives on, once its first login completed. */
  deviceId?: string | null | undefined;
  lastEventAt?: Date | null | undefined;
  /** What the phase is about; names the action when a re-login is needed. */
  message?: string | null | undefined;
  phase: MatrixBotPhase | (string & {});
  /** A re-login request is being served. */
  reloginPending: boolean;
  /** The session ended: `POST …/relogin` makes the bot log in again. */
  reloginRequired: boolean;
  /** The rooms the bot's channels name, and where the bot stands in each. */
  rooms: MatrixBotRoomDto[];
}

/** Converts `MatrixBotStatusDto` values from (`parse`) and to (`serialize`) their JSON form. */
export const MatrixBotStatusDtoSerializer = {
  parse(json: any, path = "$"): MatrixBotStatusDto {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "device_id",
        "last_event_at",
        "message",
        "phase",
        "relogin_pending",
        "relogin_required",
        "rooms",
      ]),
      deviceId:
        json["device_id"] != null
          ? decodeString(json["device_id"], path, "device_id")
          : json["device_id"],
      lastEventAt:
        json["last_event_at"] != null
          ? decodeDateTime(json["last_event_at"], path, "last_event_at")
          : json["last_event_at"],
      message:
        json["message"] != null
          ? decodeString(json["message"], path, "message")
          : json["message"],
      phase: MatrixBotPhaseSerializer.parse(json["phase"], decodePath(path, "phase")),
      reloginPending: decodeBoolean(json["relogin_pending"], path, "relogin_pending"),
      reloginRequired: decodeBoolean(json["relogin_required"], path, "relogin_required"),
      rooms: decodeList(json["rooms"], path, "rooms", (item: any, p: string, i: number) =>
        MatrixBotRoomDtoSerializer.parse(item, decodePath(p, i))
      ),
    };
  },

  serialize(value: MatrixBotStatusDto): any {
    return {
      ...extraProperties(value, [
        "deviceId",
        "lastEventAt",
        "message",
        "phase",
        "reloginPending",
        "reloginRequired",
        "rooms",
      ]),
      device_id: value.deviceId,
      last_event_at: value.lastEventAt,
      message: value.message,
      phase: MatrixBotPhaseSerializer.serialize(value.phase),
      relogin_pending: value.reloginPending,
      relogin_required: value.reloginRequired,
      rooms: value.rooms.map((item: any) => MatrixBotRoomDtoSerializer.serialize(item)),
    };
  },
};

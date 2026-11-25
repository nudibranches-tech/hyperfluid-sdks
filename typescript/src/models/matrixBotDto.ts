// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeDateTime,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import { type MatrixBotPreset, MatrixBotPresetSerializer } from "./matrixBotPreset.js";
import {
  type MatrixBotStatusDto,
  MatrixBotStatusDtoSerializer,
} from "./matrixBotStatusDto.js";

export interface MatrixBotDto {
  allowUnencryptedRooms: boolean;
  createdAt: Date;
  /** Generic preset only. */
  homeserverUrl?: string | null | undefined;
  id: string;
  name: string;
  passwordSecretId: string;
  preset: MatrixBotPreset | (string & {});
  recoveryKeySecretId: string;
  status: MatrixBotStatusDto;
  updatedAt: Date;
  /** The bot's MXID. */
  userId: string;
}

/** Converts `MatrixBotDto` values from (`parse`) and to (`serialize`) their JSON form. */
export const MatrixBotDtoSerializer = {
  parse(json: any, path = "$"): MatrixBotDto {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "allow_unencrypted_rooms",
        "created_at",
        "homeserver_url",
        "id",
        "name",
        "password_secret_id",
        "preset",
        "recovery_key_secret_id",
        "status",
        "updated_at",
        "user_id",
      ]),
      allowUnencryptedRooms: decodeBoolean(
        json["allow_unencrypted_rooms"],
        path,
        "allow_unencrypted_rooms"
      ),
      createdAt: decodeDateTime(json["created_at"], path, "created_at"),
      homeserverUrl:
        json["homeserver_url"] != null
          ? decodeString(json["homeserver_url"], path, "homeserver_url")
          : json["homeserver_url"],
      id: decodeString(json["id"], path, "id"),
      name: decodeString(json["name"], path, "name"),
      passwordSecretId: decodeString(
        json["password_secret_id"],
        path,
        "password_secret_id"
      ),
      preset: MatrixBotPresetSerializer.parse(json["preset"], decodePath(path, "preset")),
      recoveryKeySecretId: decodeString(
        json["recovery_key_secret_id"],
        path,
        "recovery_key_secret_id"
      ),
      status: MatrixBotStatusDtoSerializer.parse(
        json["status"],
        decodePath(path, "status")
      ),
      updatedAt: decodeDateTime(json["updated_at"], path, "updated_at"),
      userId: decodeString(json["user_id"], path, "user_id"),
    };
  },

  serialize(value: MatrixBotDto): any {
    return {
      ...extraProperties(value, [
        "allowUnencryptedRooms",
        "createdAt",
        "homeserverUrl",
        "id",
        "name",
        "passwordSecretId",
        "preset",
        "recoveryKeySecretId",
        "status",
        "updatedAt",
        "userId",
      ]),
      allow_unencrypted_rooms: value.allowUnencryptedRooms,
      created_at: value.createdAt,
      homeserver_url: value.homeserverUrl,
      id: value.id,
      name: value.name,
      password_secret_id: value.passwordSecretId,
      preset: MatrixBotPresetSerializer.serialize(value.preset),
      recovery_key_secret_id: value.recoveryKeySecretId,
      status: MatrixBotStatusDtoSerializer.serialize(value.status),
      updated_at: value.updatedAt,
      user_id: value.userId,
    };
  },
};

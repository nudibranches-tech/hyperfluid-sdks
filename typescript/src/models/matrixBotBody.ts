// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeObject, decodePath, decodeString } from "../decode.js";
import { type MatrixBotPreset, MatrixBotPresetSerializer } from "./matrixBotPreset.js";

export interface MatrixBotBody {
  /** Whether the bot may post into a room that is not end-to-end encrypted. Off unless set. */
  allowUnencryptedRooms?: boolean | undefined;
  /**
   * Generic preset only (`https://…`); refused with Tchap, whose homeserver follows from
   * the MXID.
   */
  homeserverUrl?: string | null | undefined;
  name: string;
  /** Plaintext secret holding the bot account's password. */
  passwordSecretId: string;
  preset: MatrixBotPreset;
  /** Plaintext secret holding the recovery key the account showed at setup. */
  recoveryKeySecretId: string;
  /** The bot's MXID, e.g. `@bot-alerts:agent.example.tchap.gouv.fr`. */
  userId: string;
}

/** Converts `MatrixBotBody` values from (`parse`) and to (`serialize`) their JSON form. */
export const MatrixBotBodySerializer = {
  parse(json: any, path = "$"): MatrixBotBody {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "allow_unencrypted_rooms",
        "homeserver_url",
        "name",
        "password_secret_id",
        "preset",
        "recovery_key_secret_id",
        "user_id",
      ]),
      allowUnencryptedRooms:
        json["allow_unencrypted_rooms"] != null
          ? decodeBoolean(
              json["allow_unencrypted_rooms"],
              path,
              "allow_unencrypted_rooms"
            )
          : undefined,
      homeserverUrl:
        json["homeserver_url"] != null
          ? decodeString(json["homeserver_url"], path, "homeserver_url")
          : json["homeserver_url"],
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
      userId: decodeString(json["user_id"], path, "user_id"),
    };
  },

  serialize(value: MatrixBotBody): any {
    return {
      ...extraProperties(value, [
        "allowUnencryptedRooms",
        "homeserverUrl",
        "name",
        "passwordSecretId",
        "preset",
        "recoveryKeySecretId",
        "userId",
      ]),
      allow_unencrypted_rooms: value.allowUnencryptedRooms,
      homeserver_url: value.homeserverUrl,
      name: value.name,
      password_secret_id: value.passwordSecretId,
      preset: MatrixBotPresetSerializer.serialize(value.preset),
      recovery_key_secret_id: value.recoveryKeySecretId,
      user_id: value.userId,
    };
  },
};

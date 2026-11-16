// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeList,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import {
  type MatrixAutoJoinDto,
  MatrixAutoJoinDtoSerializer,
} from "./matrixAutoJoinDto.js";
import { type MatrixPresetDto, MatrixPresetDtoSerializer } from "./matrixPresetDto.js";
import {
  type MatrixUnencryptedRoomsDto,
  MatrixUnencryptedRoomsDtoSerializer,
} from "./matrixUnencryptedRoomsDto.js";
/**
 * The Matrix / Tchap channel. The same document is sent to set the channel and
 * returned when it is read, so a client can round-trip it. An unset option is the
 * gateway's default and is never stored; an empty list does not restrict.
 */
export interface AiAgentMatrixChannelConfig {
  /** Lets a Tchap bot hand decrypted messages to a model outside the cluster. */
  allowExternalInference?: boolean | null | undefined;
  /** Room ids (`!opaque:server.name`) the bot answers in. */
  allowedRooms?: string[] | undefined;
  /** MXID globs (`*`, `?`) of the people the bot answers. */
  allowedUsers?: string[] | undefined;
  autoJoin?: MatrixAutoJoinDto | null | undefined;
  /**
   * Answer direct messages; needs a non-empty `allowed_users`. Absent: `true`
   * with an `allowed_users`, else off.
   */
  directMessages?: boolean | null | undefined;
  /** Extra MAS hosts, for the gateway's `.well-known` check. */
  extraAuthHosts?: string[] | undefined;
  /**
   * Client-server API base URL, `https://`. Required with `generic`; refused with
   * `tchap`, whose homeserver is `https://matrix.<server name>` of the MXID, a
   * server under `tchap.gouv.fr`.
   */
  homeserverUrl?: string | null | undefined;
  /**
   * Id of a `plaintext` Passe Partout secret of this organization holding the
   * bot's password. Required. Used only while the bot has no device.
   */
  passwordSecretId?: string | null | undefined;
  preset?: MatrixPresetDto | null | undefined;
  /**
   * Id of a `plaintext` secret holding the recovery key Tchap web showed at
   * account setup. Required. Used only while the bot has no device.
   */
  recoveryKeySecretId?: string | null | undefined;
  unencryptedRooms?: MatrixUnencryptedRoomsDto | null | undefined;
  /** The bot's MXID (`@localpart:server.name`). Required. */
  userId?: string | null | undefined;
}

/** Converts `AiAgentMatrixChannelConfig` values from (`parse`) and to (`serialize`) their JSON form. */
export const AiAgentMatrixChannelConfigSerializer = {
  parse(json: any, path = "$"): AiAgentMatrixChannelConfig {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "allow_external_inference",
        "allowed_rooms",
        "allowed_users",
        "auto_join",
        "direct_messages",
        "extra_auth_hosts",
        "homeserver_url",
        "password_secret_id",
        "preset",
        "recovery_key_secret_id",
        "unencrypted_rooms",
        "user_id",
      ]),
      allowExternalInference:
        json["allow_external_inference"] != null
          ? decodeBoolean(
              json["allow_external_inference"],
              path,
              "allow_external_inference"
            )
          : json["allow_external_inference"],
      allowedRooms:
        json["allowed_rooms"] != null
          ? decodeList(
              json["allowed_rooms"],
              path,
              "allowed_rooms",
              (item: any, p: string, i: number) => decodeString(item, p, i)
            )
          : undefined,
      allowedUsers:
        json["allowed_users"] != null
          ? decodeList(
              json["allowed_users"],
              path,
              "allowed_users",
              (item: any, p: string, i: number) => decodeString(item, p, i)
            )
          : undefined,
      autoJoin:
        json["auto_join"] != null
          ? MatrixAutoJoinDtoSerializer.parse(
              json["auto_join"],
              decodePath(path, "auto_join")
            )
          : json["auto_join"],
      directMessages:
        json["direct_messages"] != null
          ? decodeBoolean(json["direct_messages"], path, "direct_messages")
          : json["direct_messages"],
      extraAuthHosts:
        json["extra_auth_hosts"] != null
          ? decodeList(
              json["extra_auth_hosts"],
              path,
              "extra_auth_hosts",
              (item: any, p: string, i: number) => decodeString(item, p, i)
            )
          : undefined,
      homeserverUrl:
        json["homeserver_url"] != null
          ? decodeString(json["homeserver_url"], path, "homeserver_url")
          : json["homeserver_url"],
      passwordSecretId:
        json["password_secret_id"] != null
          ? decodeString(json["password_secret_id"], path, "password_secret_id")
          : json["password_secret_id"],
      preset:
        json["preset"] != null
          ? MatrixPresetDtoSerializer.parse(json["preset"], decodePath(path, "preset"))
          : json["preset"],
      recoveryKeySecretId:
        json["recovery_key_secret_id"] != null
          ? decodeString(json["recovery_key_secret_id"], path, "recovery_key_secret_id")
          : json["recovery_key_secret_id"],
      unencryptedRooms:
        json["unencrypted_rooms"] != null
          ? MatrixUnencryptedRoomsDtoSerializer.parse(
              json["unencrypted_rooms"],
              decodePath(path, "unencrypted_rooms")
            )
          : json["unencrypted_rooms"],
      userId:
        json["user_id"] != null
          ? decodeString(json["user_id"], path, "user_id")
          : json["user_id"],
    };
  },

  serialize(value: AiAgentMatrixChannelConfig): any {
    return {
      ...extraProperties(value, [
        "allowExternalInference",
        "allowedRooms",
        "allowedUsers",
        "autoJoin",
        "directMessages",
        "extraAuthHosts",
        "homeserverUrl",
        "passwordSecretId",
        "preset",
        "recoveryKeySecretId",
        "unencryptedRooms",
        "userId",
      ]),
      allow_external_inference: value.allowExternalInference,
      allowed_rooms: value.allowedRooms,
      allowed_users: value.allowedUsers,
      auto_join:
        value.autoJoin != null
          ? MatrixAutoJoinDtoSerializer.serialize(value.autoJoin)
          : value.autoJoin,
      direct_messages: value.directMessages,
      extra_auth_hosts: value.extraAuthHosts,
      homeserver_url: value.homeserverUrl,
      password_secret_id: value.passwordSecretId,
      preset:
        value.preset != null
          ? MatrixPresetDtoSerializer.serialize(value.preset)
          : value.preset,
      recovery_key_secret_id: value.recoveryKeySecretId,
      unencrypted_rooms:
        value.unencryptedRooms != null
          ? MatrixUnencryptedRoomsDtoSerializer.serialize(value.unencryptedRooms)
          : value.unencryptedRooms,
      user_id: value.userId,
    };
  },
};

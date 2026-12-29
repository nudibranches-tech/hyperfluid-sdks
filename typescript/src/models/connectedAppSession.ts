// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeDateTime,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import {
  type SessionSharedWith,
  SessionSharedWithSerializer,
} from "./sessionSharedWith.js";
/** One of the caller's sessions an app is signed in through. */
export interface ConnectedAppSession {
  /** The session the request was made from. */
  current: boolean;
  id: string;
  ipAddress?: string | null | undefined;
  lastAccessAt: Date;
  sharedWith?: (SessionSharedWith | (string & {})) | null | undefined;
  startedAt: Date;
}

/** Converts `ConnectedAppSession` values from (`parse`) and to (`serialize`) their JSON form. */
export const ConnectedAppSessionSerializer = {
  parse(json: any, path = "$"): ConnectedAppSession {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "current",
        "id",
        "ip_address",
        "last_access_at",
        "shared_with",
        "started_at",
      ]),
      current: decodeBoolean(json["current"], path, "current"),
      id: decodeString(json["id"], path, "id"),
      ipAddress:
        json["ip_address"] != null
          ? decodeString(json["ip_address"], path, "ip_address")
          : json["ip_address"],
      lastAccessAt: decodeDateTime(json["last_access_at"], path, "last_access_at"),
      sharedWith:
        json["shared_with"] != null
          ? SessionSharedWithSerializer.parse(
              json["shared_with"],
              decodePath(path, "shared_with")
            )
          : json["shared_with"],
      startedAt: decodeDateTime(json["started_at"], path, "started_at"),
    };
  },

  serialize(value: ConnectedAppSession): any {
    return {
      ...extraProperties(value, [
        "current",
        "id",
        "ipAddress",
        "lastAccessAt",
        "sharedWith",
        "startedAt",
      ]),
      current: value.current,
      id: value.id,
      ip_address: value.ipAddress,
      last_access_at: value.lastAccessAt,
      shared_with:
        value.sharedWith != null
          ? SessionSharedWithSerializer.serialize(value.sharedWith)
          : value.sharedWith,
      started_at: value.startedAt,
    };
  },
};

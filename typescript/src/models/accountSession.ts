// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeDateTime,
  decodeList,
  decodeObject,
  decodeString,
} from "../decode.js";
/** A signed-in session of the caller. */
export interface AccountSession {
  /** Client ids the session holds tokens for. */
  clients: string[];
  /** The session the request was made from. */
  current: boolean;
  id: string;
  ipAddress?: string | null | undefined;
  lastAccessAt: Date;
  startedAt: Date;
}

/** Converts `AccountSession` values from (`parse`) and to (`serialize`) their JSON form. */
export const AccountSessionSerializer = {
  parse(json: any, path = "$"): AccountSession {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "clients",
        "current",
        "id",
        "ip_address",
        "last_access_at",
        "started_at",
      ]),
      clients: decodeList(
        json["clients"],
        path,
        "clients",
        (item: any, p: string, i: number) => decodeString(item, p, i)
      ),
      current: decodeBoolean(json["current"], path, "current"),
      id: decodeString(json["id"], path, "id"),
      ipAddress:
        json["ip_address"] != null
          ? decodeString(json["ip_address"], path, "ip_address")
          : json["ip_address"],
      lastAccessAt: decodeDateTime(json["last_access_at"], path, "last_access_at"),
      startedAt: decodeDateTime(json["started_at"], path, "started_at"),
    };
  },

  serialize(value: AccountSession): any {
    return {
      ...extraProperties(value, [
        "clients",
        "current",
        "id",
        "ipAddress",
        "lastAccessAt",
        "startedAt",
      ]),
      clients: value.clients,
      current: value.current,
      id: value.id,
      ip_address: value.ipAddress,
      last_access_at: value.lastAccessAt,
      started_at: value.startedAt,
    };
  },
};

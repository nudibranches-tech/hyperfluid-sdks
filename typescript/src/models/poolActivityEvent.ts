// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject, decodeString } from "../decode.js";

export interface PoolActivityEvent {
  clientId?: string | null | undefined;
  error?: string | null | undefined;
  kind: string;
  /** Milliseconds since the epoch. */
  time: number;
  userId?: string | null | undefined;
}

/** Converts `PoolActivityEvent` values from (`parse`) and to (`serialize`) their JSON form. */
export const PoolActivityEventSerializer = {
  parse(json: any, path = "$"): PoolActivityEvent {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["client_id", "error", "kind", "time", "user_id"]),
      clientId:
        json["client_id"] != null
          ? decodeString(json["client_id"], path, "client_id")
          : json["client_id"],
      error:
        json["error"] != null
          ? decodeString(json["error"], path, "error")
          : json["error"],
      kind: decodeString(json["kind"], path, "kind"),
      time: decodeInteger(json["time"], path, "time"),
      userId:
        json["user_id"] != null
          ? decodeString(json["user_id"], path, "user_id")
          : json["user_id"],
    };
  },

  serialize(value: PoolActivityEvent): any {
    return {
      ...extraProperties(value, ["clientId", "error", "kind", "time", "userId"]),
      client_id: value.clientId,
      error: value.error,
      kind: value.kind,
      time: value.time,
      user_id: value.userId,
    };
  },
};

// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeInteger,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import { type WakeWait, WakeWaitSerializer } from "./wakeWait.js";
/** One attempt to wake an app: whether it serves, and if not, what the attempt met. */
export interface AppWake {
  /** The app answered with something other than a 5xx: open it now. */
  awake: boolean;
  /** The status of the answer, absent when none came. */
  status?: number | null | undefined;
  /** The address that was knocked on. */
  url?: string | null | undefined;
  waiting?: (WakeWait | (string & {})) | null | undefined;
}

/** Converts `AppWake` values from (`parse`) and to (`serialize`) their JSON form. */
export const AppWakeSerializer = {
  parse(json: any, path = "$"): AppWake {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["awake", "status", "url", "waiting"]),
      awake: decodeBoolean(json["awake"], path, "awake"),
      status:
        json["status"] != null
          ? decodeInteger(json["status"], path, "status")
          : json["status"],
      url: json["url"] != null ? decodeString(json["url"], path, "url") : json["url"],
      waiting:
        json["waiting"] != null
          ? WakeWaitSerializer.parse(json["waiting"], decodePath(path, "waiting"))
          : json["waiting"],
    };
  },

  serialize(value: AppWake): any {
    return {
      ...extraProperties(value, ["awake", "status", "url", "waiting"]),
      awake: value.awake,
      status: value.status,
      url: value.url,
      waiting:
        value.waiting != null
          ? WakeWaitSerializer.serialize(value.waiting)
          : value.waiting,
    };
  },
};

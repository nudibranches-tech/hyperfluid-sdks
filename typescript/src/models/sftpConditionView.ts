// this file is @generated
import { extraProperties } from "../json.js";
import { decodeDateTime, decodeObject, decodeString } from "../decode.js";
/** One of the SFTP conditions the operator sets (`SftpReady`, `SftpExposed`). */
export interface SftpConditionView {
  lastTransitionTime?: Date | null | undefined;
  message?: string | null | undefined;
  reason?: string | null | undefined;
  /** "True" | "False" | "Unknown". */
  status: string;
  type: string;
}

/** Converts `SftpConditionView` values from (`parse`) and to (`serialize`) their JSON form. */
export const SftpConditionViewSerializer = {
  parse(json: any, path = "$"): SftpConditionView {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "last_transition_time",
        "message",
        "reason",
        "status",
        "type",
      ]),
      lastTransitionTime:
        json["last_transition_time"] != null
          ? decodeDateTime(json["last_transition_time"], path, "last_transition_time")
          : json["last_transition_time"],
      message:
        json["message"] != null
          ? decodeString(json["message"], path, "message")
          : json["message"],
      reason:
        json["reason"] != null
          ? decodeString(json["reason"], path, "reason")
          : json["reason"],
      status: decodeString(json["status"], path, "status"),
      type: decodeString(json["type"], path, "type"),
    };
  },

  serialize(value: SftpConditionView): any {
    return {
      ...extraProperties(value, [
        "lastTransitionTime",
        "message",
        "reason",
        "status",
        "type",
      ]),
      last_transition_time: value.lastTransitionTime,
      message: value.message,
      reason: value.reason,
      status: value.status,
      type: value.type,
    };
  },
};

// this file is @generated
import { extraProperties } from "../json.js";
import { decodeDateTime, decodeObject, decodeString } from "../decode.js";
/**
 * One of the SFTP conditions the operator sets (`SftpReady`, `SftpExposed`).
 * The console turns `reason` into its own words. The operator's message is
 * left out: it names the platform's Helm keys, Gateway and port range, which
 * are the platform operator's business, not the organization's (ADR-0067 D9).
 */
export interface SftpConditionView {
  lastTransitionTime?: Date | null | undefined;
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
      ...extraProperties(json, ["last_transition_time", "reason", "status", "type"]),
      lastTransitionTime:
        json["last_transition_time"] != null
          ? decodeDateTime(json["last_transition_time"], path, "last_transition_time")
          : json["last_transition_time"],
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
      ...extraProperties(value, ["lastTransitionTime", "reason", "status", "type"]),
      last_transition_time: value.lastTransitionTime,
      reason: value.reason,
      status: value.status,
      type: value.type,
    };
  },
};

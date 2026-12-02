// this file is @generated
import { extraProperties } from "../json.js";
import { decodeDateTime, decodeObject, decodeString } from "../decode.js";

export interface ArgocdPauseInfo {
  at: Date;
  byName: string;
  byUserId: string;
  reason: string;
}

/** Converts `ArgocdPauseInfo` values from (`parse`) and to (`serialize`) their JSON form. */
export const ArgocdPauseInfoSerializer = {
  parse(json: any, path = "$"): ArgocdPauseInfo {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["at", "by_name", "by_user_id", "reason"]),
      at: decodeDateTime(json["at"], path, "at"),
      byName: decodeString(json["by_name"], path, "by_name"),
      byUserId: decodeString(json["by_user_id"], path, "by_user_id"),
      reason: decodeString(json["reason"], path, "reason"),
    };
  },

  serialize(value: ArgocdPauseInfo): any {
    return {
      ...extraProperties(value, ["at", "byName", "byUserId", "reason"]),
      at: value.at,
      by_name: value.byName,
      by_user_id: value.byUserId,
      reason: value.reason,
    };
  },
};

// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";

export interface ArgocdPauseRequest {
  /**
   * Why auto-sync is being paused, 1 to 200 characters; shown to everyone
   * who looks at the application.
   */
  reason: string;
}

/** Converts `ArgocdPauseRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const ArgocdPauseRequestSerializer = {
  parse(json: any, path = "$"): ArgocdPauseRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["reason"]),
      reason: decodeString(json["reason"], path, "reason"),
    };
  },

  serialize(value: ArgocdPauseRequest): any {
    return {
      ...extraProperties(value, ["reason"]),
      reason: value.reason,
    };
  },
};

// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";

export interface LiftAgentVerdictBody {
  /** Why the restriction is no longer needed; kept on the verdict. */
  reason: string;
}

/** Converts `LiftAgentVerdictBody` values from (`parse`) and to (`serialize`) their JSON form. */
export const LiftAgentVerdictBodySerializer = {
  parse(json: any, path = "$"): LiftAgentVerdictBody {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["reason"]),
      reason: decodeString(json["reason"], path, "reason"),
    };
  },

  serialize(value: LiftAgentVerdictBody): any {
    return {
      ...extraProperties(value, ["reason"]),
      reason: value.reason,
    };
  },
};

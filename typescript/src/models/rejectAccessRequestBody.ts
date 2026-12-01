// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";

export interface RejectAccessRequestBody {
  /** Why it is rejected, 1 to 2000 characters. Shown to the requester. */
  reason: string;
}

/** Converts `RejectAccessRequestBody` values from (`parse`) and to (`serialize`) their JSON form. */
export const RejectAccessRequestBodySerializer = {
  parse(json: any, path = "$"): RejectAccessRequestBody {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["reason"]),
      reason: decodeString(json["reason"], path, "reason"),
    };
  },

  serialize(value: RejectAccessRequestBody): any {
    return {
      ...extraProperties(value, ["reason"]),
      reason: value.reason,
    };
  },
};

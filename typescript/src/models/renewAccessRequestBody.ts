// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject, decodeString } from "../decode.js";

export interface RenewAccessRequestBody {
  /** Hours the access lasts from the moment the renewal is applied, 1 to 720. */
  durationHours: number;
  /**
   * Why the access is still needed, 1 to 2000 characters. Shown to the
   * approvers in the console; never copied into an email or the audit log.
   */
  justification: string;
}

/** Converts `RenewAccessRequestBody` values from (`parse`) and to (`serialize`) their JSON form. */
export const RenewAccessRequestBodySerializer = {
  parse(json: any, path = "$"): RenewAccessRequestBody {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["duration_hours", "justification"]),
      durationHours: decodeInteger(json["duration_hours"], path, "duration_hours"),
      justification: decodeString(json["justification"], path, "justification"),
    };
  },

  serialize(value: RenewAccessRequestBody): any {
    return {
      ...extraProperties(value, ["durationHours", "justification"]),
      duration_hours: value.durationHours,
      justification: value.justification,
    };
  },
};

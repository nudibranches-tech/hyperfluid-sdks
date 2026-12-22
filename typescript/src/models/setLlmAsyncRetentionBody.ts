// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject } from "../decode.js";
/** The organization's new retention. */
export interface SetLlmAsyncRetentionBody {
  /** Whole hours, within the rule's bounds (1 to 720). */
  hours: number;
}

/** Converts `SetLlmAsyncRetentionBody` values from (`parse`) and to (`serialize`) their JSON form. */
export const SetLlmAsyncRetentionBodySerializer = {
  parse(json: any, path = "$"): SetLlmAsyncRetentionBody {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["hours"]),
      hours: decodeInteger(json["hours"], path, "hours"),
    };
  },

  serialize(value: SetLlmAsyncRetentionBody): any {
    return {
      ...extraProperties(value, ["hours"]),
      hours: value.hours,
    };
  },
};

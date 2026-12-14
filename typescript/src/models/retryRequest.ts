// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";
/** "Try again", or "Try again with a note". */
export interface RetryRequest {
  note?: string | null | undefined;
}

/** Converts `RetryRequest` values from (`parse`) and to (`serialize`) their JSON form. */
export const RetryRequestSerializer = {
  parse(json: any, path = "$"): RetryRequest {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["note"]),
      note:
        json["note"] != null ? decodeString(json["note"], path, "note") : json["note"],
    };
  },

  serialize(value: RetryRequest): any {
    return {
      ...extraProperties(value, ["note"]),
      note: value.note,
    };
  },
};

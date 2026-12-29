// this file is @generated
import { extraProperties } from "../json.js";
import { decodeObject, decodeString } from "../decode.js";

export interface CheckImageSourceResponse {
  /**
   * Identifies the check request, compared with `lastObservedCheckRequestedAt` to know that it
   * was handled.
   */
  requestedAt: string;
}

/** Converts `CheckImageSourceResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const CheckImageSourceResponseSerializer = {
  parse(json: any, path = "$"): CheckImageSourceResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["requested_at"]),
      requestedAt: decodeString(json["requested_at"], path, "requested_at"),
    };
  },

  serialize(value: CheckImageSourceResponse): any {
    return {
      ...extraProperties(value, ["requestedAt"]),
      requested_at: value.requestedAt,
    };
  },
};

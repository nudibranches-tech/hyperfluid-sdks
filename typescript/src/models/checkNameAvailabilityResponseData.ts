// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeObject } from "../decode.js";

export interface CheckNameAvailabilityResponseData {
  available: boolean;
}

/** Converts `CheckNameAvailabilityResponseData` values from (`parse`) and to (`serialize`) their JSON form. */
export const CheckNameAvailabilityResponseDataSerializer = {
  parse(json: any, path = "$"): CheckNameAvailabilityResponseData {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["available"]),
      available: decodeBoolean(json["available"], path, "available"),
    };
  },

  serialize(value: CheckNameAvailabilityResponseData): any {
    return {
      ...extraProperties(value, ["available"]),
      available: value.available,
    };
  },
};

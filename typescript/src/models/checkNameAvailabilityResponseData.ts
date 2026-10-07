// this file is @generated
import { extraProperties } from "../json.js";

export interface CheckNameAvailabilityResponseData {
  available: boolean;
}

/** Converts `CheckNameAvailabilityResponseData` values from (`parse`) and to (`serialize`) their JSON form. */
export const CheckNameAvailabilityResponseDataSerializer = {
  parse(json: any): CheckNameAvailabilityResponseData {
    return {
      ...extraProperties(json, ["available"]),
      available: json["available"],
    };
  },

  serialize(value: CheckNameAvailabilityResponseData): any {
    return {
      ...extraProperties(value, ["available"]),
      available: value.available,
    };
  },
};

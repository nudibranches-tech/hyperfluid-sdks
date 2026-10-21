// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeObject } from "../decode.js";

export interface CheckOrganizationNameAvailabilityResponseData {
  available: boolean;
}

/** Converts `CheckOrganizationNameAvailabilityResponseData` values from (`parse`) and to (`serialize`) their JSON form. */
export const CheckOrganizationNameAvailabilityResponseDataSerializer = {
  parse(json: any, path = "$"): CheckOrganizationNameAvailabilityResponseData {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["available"]),
      available: decodeBoolean(json["available"], path, "available"),
    };
  },

  serialize(value: CheckOrganizationNameAvailabilityResponseData): any {
    return {
      ...extraProperties(value, ["available"]),
      available: value.available,
    };
  },
};

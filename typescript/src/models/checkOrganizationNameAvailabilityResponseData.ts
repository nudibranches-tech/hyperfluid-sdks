// this file is @generated
import { extraProperties } from "../json.js";

export interface CheckOrganizationNameAvailabilityResponseData {
  available: boolean;
}

/** Converts `CheckOrganizationNameAvailabilityResponseData` values from (`parse`) and to (`serialize`) their JSON form. */
export const CheckOrganizationNameAvailabilityResponseDataSerializer = {
  parse(json: any): CheckOrganizationNameAvailabilityResponseData {
    return {
      ...extraProperties(json, ["available"]),
      available: json["available"],
    };
  },

  serialize(value: CheckOrganizationNameAvailabilityResponseData): any {
    return {
      ...extraProperties(value, ["available"]),
      available: value.available,
    };
  },
};

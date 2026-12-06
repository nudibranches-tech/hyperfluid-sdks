// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject } from "../decode.js";

export interface PurgeLogInvestigationsResponse {
  deleted: number;
}

/** Converts `PurgeLogInvestigationsResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const PurgeLogInvestigationsResponseSerializer = {
  parse(json: any, path = "$"): PurgeLogInvestigationsResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["deleted"]),
      deleted: decodeInteger(json["deleted"], path, "deleted"),
    };
  },

  serialize(value: PurgeLogInvestigationsResponse): any {
    return {
      ...extraProperties(value, ["deleted"]),
      deleted: value.deleted,
    };
  },
};

// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject } from "../decode.js";

export interface RescanResponse {
  queued: number;
}

/** Converts `RescanResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const RescanResponseSerializer = {
  parse(json: any, path = "$"): RescanResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["queued"]),
      queued: decodeInteger(json["queued"], path, "queued"),
    };
  },

  serialize(value: RescanResponse): any {
    return {
      ...extraProperties(value, ["queued"]),
      queued: value.queued,
    };
  },
};

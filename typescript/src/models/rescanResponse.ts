// this file is @generated
import { extraProperties } from "../json.js";

export interface RescanResponse {
  queued: number;
}

/** Converts `RescanResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const RescanResponseSerializer = {
  parse(json: any): RescanResponse {
    return {
      ...extraProperties(json, ["queued"]),
      queued: json["queued"],
    };
  },

  serialize(value: RescanResponse): any {
    return {
      ...extraProperties(value, ["queued"]),
      queued: value.queued,
    };
  },
};

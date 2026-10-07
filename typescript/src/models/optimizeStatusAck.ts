// this file is @generated
import { extraProperties } from "../json.js";
/** Whether a report actually moved a row. */
export interface OptimizeStatusAck {
  updated: boolean;
}

/** Converts `OptimizeStatusAck` values from (`parse`) and to (`serialize`) their JSON form. */
export const OptimizeStatusAckSerializer = {
  parse(json: any): OptimizeStatusAck {
    return {
      ...extraProperties(json, ["updated"]),
      updated: json["updated"],
    };
  },

  serialize(value: OptimizeStatusAck): any {
    return {
      ...extraProperties(value, ["updated"]),
      updated: value.updated,
    };
  },
};

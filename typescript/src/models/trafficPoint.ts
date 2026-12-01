// this file is @generated
import { extraProperties } from "../json.js";
import { decodeDateTime, decodeNumber, decodeObject } from "../decode.js";
/** One point of a series. `value: null` is a gap: no sample, which is not zero. */
export interface TrafficPoint {
  at: Date;
  value?: number | null | undefined;
}

/** Converts `TrafficPoint` values from (`parse`) and to (`serialize`) their JSON form. */
export const TrafficPointSerializer = {
  parse(json: any, path = "$"): TrafficPoint {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["at", "value"]),
      at: decodeDateTime(json["at"], path, "at"),
      value:
        json["value"] != null
          ? decodeNumber(json["value"], path, "value")
          : json["value"],
    };
  },

  serialize(value: TrafficPoint): any {
    return {
      ...extraProperties(value, ["at", "value"]),
      at: value.at,
      value: value.value,
    };
  },
};

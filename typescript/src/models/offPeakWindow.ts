// this file is @generated
import { extraProperties } from "../json.js";
import { decodeDateTime, decodeObject } from "../decode.js";
/** One off-peak window. */
export interface OffPeakWindow {
  /** Absent for a window that lasts beyond the look-ahead. */
  end?: Date | null | undefined;
  start: Date;
}

/** Converts `OffPeakWindow` values from (`parse`) and to (`serialize`) their JSON form. */
export const OffPeakWindowSerializer = {
  parse(json: any, path = "$"): OffPeakWindow {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["end", "start"]),
      end: json["end"] != null ? decodeDateTime(json["end"], path, "end") : json["end"],
      start: decodeDateTime(json["start"], path, "start"),
    };
  },

  serialize(value: OffPeakWindow): any {
    return {
      ...extraProperties(value, ["end", "start"]),
      end: value.end,
      start: value.start,
    };
  },
};

// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeNumber, decodeObject } from "../decode.js";
/** Typical load of a model for one hour of the week, in platform local time. */
export interface LoadCell {
  /** 90th percentile of the same ratio: how busy the busy days get. */
  busyLoad: number;
  /** 0..=23. */
  hour: number;
  /** Hourly samples behind the cell. */
  samples: number;
  /** Median of in-flight / capacity over the window, 0 = idle, 1 = full. */
  typicalLoad: number;
  /** 0 = Monday ... 6 = Sunday. */
  weekday: number;
}

/** Converts `LoadCell` values from (`parse`) and to (`serialize`) their JSON form. */
export const LoadCellSerializer = {
  parse(json: any, path = "$"): LoadCell {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "busy_load",
        "hour",
        "samples",
        "typical_load",
        "weekday",
      ]),
      busyLoad: decodeNumber(json["busy_load"], path, "busy_load"),
      hour: decodeInteger(json["hour"], path, "hour"),
      samples: decodeInteger(json["samples"], path, "samples"),
      typicalLoad: decodeNumber(json["typical_load"], path, "typical_load"),
      weekday: decodeInteger(json["weekday"], path, "weekday"),
    };
  },

  serialize(value: LoadCell): any {
    return {
      ...extraProperties(value, [
        "busyLoad",
        "hour",
        "samples",
        "typicalLoad",
        "weekday",
      ]),
      busy_load: value.busyLoad,
      hour: value.hour,
      samples: value.samples,
      typical_load: value.typicalLoad,
      weekday: value.weekday,
    };
  },
};

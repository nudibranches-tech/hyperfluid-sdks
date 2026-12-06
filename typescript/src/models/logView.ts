// this file is @generated
import { extraProperties } from "../json.js";
import { decodeDateTime, decodeObject } from "../decode.js";
/** The window the user was looking at. */
export interface LogView {
  end: Date;
  start: Date;
}

/** Converts `LogView` values from (`parse`) and to (`serialize`) their JSON form. */
export const LogViewSerializer = {
  parse(json: any, path = "$"): LogView {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["end", "start"]),
      end: decodeDateTime(json["end"], path, "end"),
      start: decodeDateTime(json["start"], path, "start"),
    };
  },

  serialize(value: LogView): any {
    return {
      ...extraProperties(value, ["end", "start"]),
      end: value.end,
      start: value.start,
    };
  },
};

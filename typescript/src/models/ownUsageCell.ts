// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeNumber, decodeObject } from "../decode.js";
/** The organization's own typical use of a model for one hour of the week. */
export interface OwnUsageCell {
  /** Average tokens per week-hour over the window. */
  averageTokens: number;
  hour: number;
  weekday: number;
}

/** Converts `OwnUsageCell` values from (`parse`) and to (`serialize`) their JSON form. */
export const OwnUsageCellSerializer = {
  parse(json: any, path = "$"): OwnUsageCell {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["average_tokens", "hour", "weekday"]),
      averageTokens: decodeNumber(json["average_tokens"], path, "average_tokens"),
      hour: decodeInteger(json["hour"], path, "hour"),
      weekday: decodeInteger(json["weekday"], path, "weekday"),
    };
  },

  serialize(value: OwnUsageCell): any {
    return {
      ...extraProperties(value, ["averageTokens", "hour", "weekday"]),
      average_tokens: value.averageTokens,
      hour: value.hour,
      weekday: value.weekday,
    };
  },
};

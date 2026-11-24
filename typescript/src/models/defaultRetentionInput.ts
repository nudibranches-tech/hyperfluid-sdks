// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject, decodePath } from "../decode.js";
import {
  type ObjectLockModeInput,
  ObjectLockModeInputSerializer,
} from "./objectLockModeInput.js";
/**
 * A bucket's default retention: a mode and exactly one of `days` (1 to
 * 3650) or `years` (1 to 10).
 */
export interface DefaultRetentionInput {
  days?: number | null | undefined;
  mode: ObjectLockModeInput;
  years?: number | null | undefined;
}

/** Converts `DefaultRetentionInput` values from (`parse`) and to (`serialize`) their JSON form. */
export const DefaultRetentionInputSerializer = {
  parse(json: any, path = "$"): DefaultRetentionInput {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["days", "mode", "years"]),
      days:
        json["days"] != null ? decodeInteger(json["days"], path, "days") : json["days"],
      mode: ObjectLockModeInputSerializer.parse(json["mode"], decodePath(path, "mode")),
      years:
        json["years"] != null
          ? decodeInteger(json["years"], path, "years")
          : json["years"],
    };
  },

  serialize(value: DefaultRetentionInput): any {
    return {
      ...extraProperties(value, ["days", "mode", "years"]),
      days: value.days,
      mode: ObjectLockModeInputSerializer.serialize(value.mode),
      years: value.years,
    };
  },
};

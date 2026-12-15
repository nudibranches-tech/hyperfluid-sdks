// this file is @generated
import { extraProperties } from "../json.js";
import { decodeDateTime, decodeInteger, decodeObject } from "../decode.js";
/**
 * The limits a working run is judged on, as they stand now (a catalog's settings, else the
 * platform's defaults).
 */
export interface RunLimitsView {
  /**
   * When the ceiling ends the run: its Builder stage began, plus the ceiling. Absent before the
   * assistant writes code (a workstation still starting is judged on its own start time).
   */
  ceilingAt?: Date | null | undefined;
  /** The run fails at this age whatever it does. */
  ceilingMinutes: number;
  /** The run fails when nothing happens in its session tree for this long. */
  idleMinutes: number;
}

/** Converts `RunLimitsView` values from (`parse`) and to (`serialize`) their JSON form. */
export const RunLimitsViewSerializer = {
  parse(json: any, path = "$"): RunLimitsView {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["ceiling_at", "ceiling_minutes", "idle_minutes"]),
      ceilingAt:
        json["ceiling_at"] != null
          ? decodeDateTime(json["ceiling_at"], path, "ceiling_at")
          : json["ceiling_at"],
      ceilingMinutes: decodeInteger(json["ceiling_minutes"], path, "ceiling_minutes"),
      idleMinutes: decodeInteger(json["idle_minutes"], path, "idle_minutes"),
    };
  },

  serialize(value: RunLimitsView): any {
    return {
      ...extraProperties(value, ["ceilingAt", "ceilingMinutes", "idleMinutes"]),
      ceiling_at: value.ceilingAt,
      ceiling_minutes: value.ceilingMinutes,
      idle_minutes: value.idleMinutes,
    };
  },
};

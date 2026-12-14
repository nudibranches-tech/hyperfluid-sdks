// this file is @generated
import { extraProperties } from "../json.js";
import { decodeInteger, decodeObject } from "../decode.js";
/**
 * How long a Builder run may go on, in minutes. A field left absent takes its default when the
 * run is judged, never at save: what the platform owns must be able to change.
 */
export interface RunLimits {
  /** A run fails after this long whatever it does: the hard stop of a run that never ends. */
  ceilingMinutes?: number | null | undefined;
  /**
   * A run that did nothing for this long fails: no message, tool call or token in its session
   * or in any subagent session it started.
   */
  idleMinutes?: number | null | undefined;
}

/** Converts `RunLimits` values from (`parse`) and to (`serialize`) their JSON form. */
export const RunLimitsSerializer = {
  parse(json: any, path = "$"): RunLimits {
    decodeObject(json, path);
    return {
      ...extraProperties(json, ["ceiling_minutes", "idle_minutes"]),
      ceilingMinutes:
        json["ceiling_minutes"] != null
          ? decodeInteger(json["ceiling_minutes"], path, "ceiling_minutes")
          : json["ceiling_minutes"],
      idleMinutes:
        json["idle_minutes"] != null
          ? decodeInteger(json["idle_minutes"], path, "idle_minutes")
          : json["idle_minutes"],
    };
  },

  serialize(value: RunLimits): any {
    return {
      ...extraProperties(value, ["ceilingMinutes", "idleMinutes"]),
      ceiling_minutes: value.ceilingMinutes,
      idle_minutes: value.idleMinutes,
    };
  },
};

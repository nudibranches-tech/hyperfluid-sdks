// this file is @generated
import { extraProperties } from "../json.js";
import { decodeBoolean, decodeDateTime, decodeInteger, decodeObject } from "../decode.js";
/** The off-peak calendar as the organization sees it right now. */
export interface OffPeakState {
  /** Calls that start now are off-peak. */
  activeNow: boolean;
  /**
   * When the current off-peak window ends. Absent when not off-peak or when
   * it lasts beyond the look-ahead.
   */
  currentWindowEnd?: Date | null | undefined;
  /**
   * The platform-wide discount on counted tokens, percent. A model can
   * override it (see the availability answer).
   */
  discountPercent: number;
  /** A schedule exists and is switched on. */
  enabled: boolean;
  /** The next window to start after now. */
  nextWindowStart?: Date | null | undefined;
}

/** Converts `OffPeakState` values from (`parse`) and to (`serialize`) their JSON form. */
export const OffPeakStateSerializer = {
  parse(json: any, path = "$"): OffPeakState {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "active_now",
        "current_window_end",
        "discount_percent",
        "enabled",
        "next_window_start",
      ]),
      activeNow: decodeBoolean(json["active_now"], path, "active_now"),
      currentWindowEnd:
        json["current_window_end"] != null
          ? decodeDateTime(json["current_window_end"], path, "current_window_end")
          : json["current_window_end"],
      discountPercent: decodeInteger(json["discount_percent"], path, "discount_percent"),
      enabled: decodeBoolean(json["enabled"], path, "enabled"),
      nextWindowStart:
        json["next_window_start"] != null
          ? decodeDateTime(json["next_window_start"], path, "next_window_start")
          : json["next_window_start"],
    };
  },

  serialize(value: OffPeakState): any {
    return {
      ...extraProperties(value, [
        "activeNow",
        "currentWindowEnd",
        "discountPercent",
        "enabled",
        "nextWindowStart",
      ]),
      active_now: value.activeNow,
      current_window_end: value.currentWindowEnd,
      discount_percent: value.discountPercent,
      enabled: value.enabled,
      next_window_start: value.nextWindowStart,
    };
  },
};

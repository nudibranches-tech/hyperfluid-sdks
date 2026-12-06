// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeInteger,
  decodeList,
  decodeObject,
  decodePath,
  decodeString,
} from "../decode.js";
import {
  type AvailabilityState,
  AvailabilityStateSerializer,
} from "./availabilityState.js";
import { type LoadCell, LoadCellSerializer } from "./loadCell.js";
import { type OffPeakWindow, OffPeakWindowSerializer } from "./offPeakWindow.js";
import { type OwnUsageCell, OwnUsageCellSerializer } from "./ownUsageCell.js";
/** `GET .../sapience/availability` answer. */
export interface Availability {
  /** 7 x 24 cells at most; empty on `no_capacity_data`. */
  load: LoadCell[];
  model: string;
  /**
   * The discount a call to this model earns off-peak, percent (the model's
   * own, or the platform's). Zero when the model is switched off.
   */
  offPeakDiscountPercent: number;
  /** Off-peak windows of the next 7 days. Empty when the schedule is off. */
  offPeakWindows: OffPeakWindow[];
  ownUsage: OwnUsageCell[];
  state: AvailabilityState | (string & {});
  timeZone: string;
  windowDays: number;
}

/** Converts `Availability` values from (`parse`) and to (`serialize`) their JSON form. */
export const AvailabilitySerializer = {
  parse(json: any, path = "$"): Availability {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "load",
        "model",
        "off_peak_discount_percent",
        "off_peak_windows",
        "own_usage",
        "state",
        "time_zone",
        "window_days",
      ]),
      load: decodeList(json["load"], path, "load", (item: any, p: string, i: number) =>
        LoadCellSerializer.parse(item, decodePath(p, i))
      ),
      model: decodeString(json["model"], path, "model"),
      offPeakDiscountPercent: decodeInteger(
        json["off_peak_discount_percent"],
        path,
        "off_peak_discount_percent"
      ),
      offPeakWindows: decodeList(
        json["off_peak_windows"],
        path,
        "off_peak_windows",
        (item: any, p: string, i: number) =>
          OffPeakWindowSerializer.parse(item, decodePath(p, i))
      ),
      ownUsage: decodeList(
        json["own_usage"],
        path,
        "own_usage",
        (item: any, p: string, i: number) =>
          OwnUsageCellSerializer.parse(item, decodePath(p, i))
      ),
      state: AvailabilityStateSerializer.parse(json["state"], decodePath(path, "state")),
      timeZone: decodeString(json["time_zone"], path, "time_zone"),
      windowDays: decodeInteger(json["window_days"], path, "window_days"),
    };
  },

  serialize(value: Availability): any {
    return {
      ...extraProperties(value, [
        "load",
        "model",
        "offPeakDiscountPercent",
        "offPeakWindows",
        "ownUsage",
        "state",
        "timeZone",
        "windowDays",
      ]),
      load: value.load.map((item: any) => LoadCellSerializer.serialize(item)),
      model: value.model,
      off_peak_discount_percent: value.offPeakDiscountPercent,
      off_peak_windows: value.offPeakWindows.map((item: any) =>
        OffPeakWindowSerializer.serialize(item)
      ),
      own_usage: value.ownUsage.map((item: any) =>
        OwnUsageCellSerializer.serialize(item)
      ),
      state: AvailabilityStateSerializer.serialize(value.state),
      time_zone: value.timeZone,
      window_days: value.windowDays,
    };
  },
};

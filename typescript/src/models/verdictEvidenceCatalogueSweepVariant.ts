// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeDateTime,
  decodeInteger,
  decodeNumber,
  decodeObject,
  decodeString,
} from "../decode.js";

export interface VerdictEvidenceCatalogueSweepVariant {
  /**
   * Mean distinct tables per ten-minute window over the previous seven
   * days (0 when the account has no history).
   */
  baseline: number;
  /** Distinct tables touched inside the window. */
  distinctTables: number;
  rule: "catalogue_sweep";
  /** `max(sweep_floor, ceil(sweep_factor × baseline))`. */
  threshold: number;
  windowEnd: Date;
  windowStart: Date;
}

/** Converts `VerdictEvidenceCatalogueSweepVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const VerdictEvidenceCatalogueSweepVariantSerializer = {
  parse(json: any, path = "$"): VerdictEvidenceCatalogueSweepVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "baseline",
        "distinct_tables",
        "rule",
        "threshold",
        "window_end",
        "window_start",
      ]),
      baseline: decodeNumber(json["baseline"], path, "baseline"),
      distinctTables: decodeInteger(json["distinct_tables"], path, "distinct_tables"),
      rule:
        json["rule"] != null
          ? (decodeString(json["rule"], path, "rule") as "catalogue_sweep")
          : "catalogue_sweep",
      threshold: decodeInteger(json["threshold"], path, "threshold"),
      windowEnd: decodeDateTime(json["window_end"], path, "window_end"),
      windowStart: decodeDateTime(json["window_start"], path, "window_start"),
    };
  },

  serialize(value: VerdictEvidenceCatalogueSweepVariant): any {
    return {
      ...extraProperties(value, [
        "baseline",
        "distinctTables",
        "rule",
        "threshold",
        "windowEnd",
        "windowStart",
      ]),
      baseline: value.baseline,
      distinct_tables: value.distinctTables,
      rule: value.rule ?? "catalogue_sweep",
      threshold: value.threshold,
      window_end: value.windowEnd,
      window_start: value.windowStart,
    };
  },
};

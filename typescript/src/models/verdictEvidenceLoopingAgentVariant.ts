// this file is @generated
import { extraProperties } from "../json.js";
import { decodeDateTime, decodeInteger, decodeObject, decodeString } from "../decode.js";

export interface VerdictEvidenceLoopingAgentVariant {
  /** How many times it ran inside the window. */
  count: number;
  /** `sql_fingerprint_hash` of the repeated query. */
  fingerprint: string;
  rule: "looping_agent";
  /** The `loop_per_minute` threshold in force. */
  threshold: number;
  windowEnd: Date;
  windowStart: Date;
}

/** Converts `VerdictEvidenceLoopingAgentVariant` values from (`parse`) and to (`serialize`) their JSON form. */
export const VerdictEvidenceLoopingAgentVariantSerializer = {
  parse(json: any, path = "$"): VerdictEvidenceLoopingAgentVariant {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "count",
        "fingerprint",
        "rule",
        "threshold",
        "window_end",
        "window_start",
      ]),
      count: decodeInteger(json["count"], path, "count"),
      fingerprint: decodeString(json["fingerprint"], path, "fingerprint"),
      rule:
        json["rule"] != null
          ? (decodeString(json["rule"], path, "rule") as "looping_agent")
          : "looping_agent",
      threshold: decodeInteger(json["threshold"], path, "threshold"),
      windowEnd: decodeDateTime(json["window_end"], path, "window_end"),
      windowStart: decodeDateTime(json["window_start"], path, "window_start"),
    };
  },

  serialize(value: VerdictEvidenceLoopingAgentVariant): any {
    return {
      ...extraProperties(value, [
        "count",
        "fingerprint",
        "rule",
        "threshold",
        "windowEnd",
        "windowStart",
      ]),
      count: value.count,
      fingerprint: value.fingerprint,
      rule: value.rule ?? "looping_agent",
      threshold: value.threshold,
      window_end: value.windowEnd,
      window_start: value.windowStart,
    };
  },
};

// this file is @generated
import { extraProperties } from "../json.js";
import {
  decodeBoolean,
  decodeDateTime,
  decodeInteger,
  decodeList,
  decodeObject,
  decodePath,
} from "../decode.js";
import { type DropReasonCount, DropReasonCountSerializer } from "./dropReasonCount.js";
import { type TrafficPoint, TrafficPointSerializer } from "./trafficPoint.js";
import { type TrafficScope, TrafficScopeSerializer } from "./trafficScope.js";
/** The traffic of one edge over a window. */
export interface EdgeTrafficResponse {
  /**
   * `false` when the metrics store could not answer in time: nothing is
   * known, which is not the same as no traffic.
   */
  available: boolean;
  dropReasons: DropReasonCount[];
  /**
   * Whether the store says why flows were dropped (it does for a pair, not
   * for the flows to the world).
   */
  dropReasonsAvailable: boolean;
  droppedPerSec: TrafficPoint[];
  droppedTotal?: number | null | undefined;
  /** Forwarded flows a second, each point a rate over `max(step, 120 s)`. */
  forwardedPerSec: TrafficPoint[];
  /** Forwarded flows over the whole window. */
  forwardedTotal?: number | null | undefined;
  from: Date;
  /**
   * At least one series matched the selectors. `false` with `available`: the
   * workload mapping missed, or nothing flowed.
   */
  matched: boolean;
  scope: TrafficScope | (string & {});
  stepSecs: number;
  to: Date;
}

/** Converts `EdgeTrafficResponse` values from (`parse`) and to (`serialize`) their JSON form. */
export const EdgeTrafficResponseSerializer = {
  parse(json: any, path = "$"): EdgeTrafficResponse {
    decodeObject(json, path);
    return {
      ...extraProperties(json, [
        "available",
        "drop_reasons",
        "drop_reasons_available",
        "dropped_per_sec",
        "dropped_total",
        "forwarded_per_sec",
        "forwarded_total",
        "from",
        "matched",
        "scope",
        "step_secs",
        "to",
      ]),
      available: decodeBoolean(json["available"], path, "available"),
      dropReasons: decodeList(
        json["drop_reasons"],
        path,
        "drop_reasons",
        (item: any, p: string, i: number) =>
          DropReasonCountSerializer.parse(item, decodePath(p, i))
      ),
      dropReasonsAvailable: decodeBoolean(
        json["drop_reasons_available"],
        path,
        "drop_reasons_available"
      ),
      droppedPerSec: decodeList(
        json["dropped_per_sec"],
        path,
        "dropped_per_sec",
        (item: any, p: string, i: number) =>
          TrafficPointSerializer.parse(item, decodePath(p, i))
      ),
      droppedTotal:
        json["dropped_total"] != null
          ? decodeInteger(json["dropped_total"], path, "dropped_total")
          : json["dropped_total"],
      forwardedPerSec: decodeList(
        json["forwarded_per_sec"],
        path,
        "forwarded_per_sec",
        (item: any, p: string, i: number) =>
          TrafficPointSerializer.parse(item, decodePath(p, i))
      ),
      forwardedTotal:
        json["forwarded_total"] != null
          ? decodeInteger(json["forwarded_total"], path, "forwarded_total")
          : json["forwarded_total"],
      from: decodeDateTime(json["from"], path, "from"),
      matched: decodeBoolean(json["matched"], path, "matched"),
      scope: TrafficScopeSerializer.parse(json["scope"], decodePath(path, "scope")),
      stepSecs: decodeInteger(json["step_secs"], path, "step_secs"),
      to: decodeDateTime(json["to"], path, "to"),
    };
  },

  serialize(value: EdgeTrafficResponse): any {
    return {
      ...extraProperties(value, [
        "available",
        "dropReasons",
        "dropReasonsAvailable",
        "droppedPerSec",
        "droppedTotal",
        "forwardedPerSec",
        "forwardedTotal",
        "from",
        "matched",
        "scope",
        "stepSecs",
        "to",
      ]),
      available: value.available,
      drop_reasons: value.dropReasons.map((item: any) =>
        DropReasonCountSerializer.serialize(item)
      ),
      drop_reasons_available: value.dropReasonsAvailable,
      dropped_per_sec: value.droppedPerSec.map((item: any) =>
        TrafficPointSerializer.serialize(item)
      ),
      dropped_total: value.droppedTotal,
      forwarded_per_sec: value.forwardedPerSec.map((item: any) =>
        TrafficPointSerializer.serialize(item)
      ),
      forwarded_total: value.forwardedTotal,
      from: value.from,
      matched: value.matched,
      scope: TrafficScopeSerializer.serialize(value.scope),
      step_secs: value.stepSecs,
      to: value.to,
    };
  },
};
